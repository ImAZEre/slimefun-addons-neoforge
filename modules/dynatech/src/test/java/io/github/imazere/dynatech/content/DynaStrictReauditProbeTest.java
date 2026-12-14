package io.github.imazere.dynatech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.bridge.DynaLogicalGameplayHooks;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.machines.AreaEffectLogic;
import io.github.imazere.dynatech.machines.DynaAreaEffectHooks;
import io.github.imazere.dynatech.machines.DynaPlayerChargeHooks;
import io.github.imazere.dynatech.machines.EggMillLogic;
import io.github.imazere.dynatech.machines.FuelGeneratorLogic;
import io.github.imazere.dynatech.machines.MachineBehaviors;
import io.github.imazere.dynatech.machines.OrechidLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Committed strict probe: recipe identity, obtainability BFS, and P0 mechanics depth (Bound* ≠ FULL). */
class DynaStrictReauditProbeTest {
    private StaticWorldEnvironmentView areaWorld;

    @BeforeEach
    void installHooks() {
        areaWorld =
                new StaticWorldEnvironmentView("minecraft:overworld")
                        .setBlockId(0, 64, 0, "minecraft:snow");
        DynaLogicalGameplayHooks.installLogicalActors();
        List<int[]> players = new java.util.ArrayList<>();
        List<int[]> hostiles = new java.util.ArrayList<>();
        for (int x = 0; x <= 60; x += 2) {
            players.add(new int[] {x, 64, 0});
            hostiles.add(new int[] {x + 1, 64, 0});
        }
        DynaLogicalGameplayHooks.bindLogicalArea(
                new DynaLogicalGameplayHooks.LogicalAreaContext(areaWorld, players, hostiles));
    }

    @AfterEach
    void resetHooks() {
        DynaLogicalGameplayHooks.clearBindings();
        DynaAreaEffectHooks.install(null);
        DynaPlayerChargeHooks.install(null);
    }

    @Test
    void strictProbeCounts() {
        assertEquals(53, DynaMechanicsRoster.ids().size());

        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        MachineBehaviors behaviors =
                DynaContent.register(
                        api,
                        new MinecraftItemBridge(
                                io.github.imazere.dynatech.DynaTech.MOD_ID,
                                DeferredRegister.createItems(io.github.imazere.dynatech.DynaTech.MOD_ID),
                                DeferredRegister.createBlocks(io.github.imazere.dynatech.DynaTech.MOD_ID)));

        DynaRecipeAudit.Result recipes = DynaRecipeAudit.analyze(api, coreRecipes);
        assertEquals(0, recipes.matcherFail(), "matcher failures");
        assertTrue(
                recipes.matcherOk() + recipes.shadowed() >= 79,
                () -> "matcherOk=" + recipes.matcherOk() + " shadowed=" + recipes.shadowed());

        assertEquals(
                53,
                recipes.rosterObtainable(),
                () -> "unreachable roster: " + recipes.unreachableRoster());
        assertTrue(
                recipes.unreachableRoster().isEmpty(),
                () -> "unreachable roster: " + recipes.unreachableRoster());

        DynaMechanicsAudit.Result mechanics = DynaMechanicsAudit.analyze(api);
        assertMechanicsDepth(api, behaviors, areaWorld);

        System.out.println(
                "AUDIT_MECHANICS FULL="
                        + mechanics.full()
                        + " PARTIAL="
                        + mechanics.partial()
                        + " MISSING="
                        + mechanics.missing());
        if (!mechanics.partialIds().isEmpty()) {
            System.out.println("AUDIT_MECHANICS_PARTIAL_IDS=" + mechanics.partialIds());
        }
        System.out.println(
                "AUDIT_RECIPES dyna="
                        + (recipes.matcherOk() + recipes.matcherFail())
                        + " matcherOk="
                        + recipes.matcherOk()
                        + " matcherFail="
                        + recipes.matcherFail()
                        + " shadowed="
                        + recipes.shadowed());
        System.out.println(
                "AUDIT_MECHANICS_ROSTER obtainable="
                        + recipes.rosterObtainable()
                        + "/"
                        + recipes.rosterTotal());

        assertEquals(0, mechanics.missing(), () -> "missing roster mechanics: " + mechanics.byId());
    }

    private static void assertMechanicsDepth(
            SlimefunApi api, MachineBehaviors behaviors, StaticWorldEnvironmentView areaWorld) {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, 16_384L);
        MachineLocation oreLoc = MachineLocation.of("dynatech", 4, 64, 0);
        StaticWorldEnvironmentView oreWorld =
                new StaticWorldEnvironmentView("minecraft:overworld").setBlockId(5, 64, 0, "minecraft:stone");
        OrechidLogic orechidProbe =
                new OrechidLogic(node, 64L, 10, api.recipes(), () -> oreLoc, () -> oreWorld);
        node.insert(50_000L);
        for (int i = 0; i < 12; i++) {
            orechidProbe.tick();
        }
        assertTrue(orechidProbe.mutations() >= 1, "orechid must mutate adjacent stone faces");

        assertWeatherController(api);

        assertTrue(countCulinaryFuels() >= 25, "food_generator needs upstream fuel table");

        StaticWorldEnvironmentView eggWorld =
                new StaticWorldEnvironmentView("minecraft:overworld")
                        .setBlockId(0, 65, 0, EggMillLogic.DRAGON_EGG_BLOCK);
        EggMillLogic eggProbe =
                EggMillLogic.mk1(
                        EnergyNode.create(EnergyNodeType.GENERATOR, 5000L),
                        () ->
                                eggWorld
                                        .blockIdAt(0, 65, 0)
                                        .filter(EggMillLogic.DRAGON_EGG_BLOCK::equals)
                                        .isPresent());
        for (int i = 0; i < 4; i++) {
            eggProbe.tick();
        }
        assertTrue(eggProbe.generated() > 0, "egg_mill reads dragon egg block above");

        SlimefunItemId multiTool = SlimefunItemId.parse("slimefun:steel_multi_tool");
        var rechargeable = LogicalItemStack.of(multiTool, null, 1).withCharge(0f);
        int chargerX = 52;
        DynaLogicalGameplayHooks.bindLogicalCharge(
                new DynaLogicalGameplayHooks.LogicalChargeContext(
                        List.of(
                                new DynaLogicalGameplayHooks.LogicalChargeContext.PlayerEntry(
                                        chargerX, 64, 0, List.of(rechargeable)))));
        var charger = behaviors.wirelessCharger();
        assertTrue(charger != null);
        charger.energy().insert(5000L);
        for (int i = 0; i < 12; i++) {
            api.ticker().runTick();
        }
        assertTrue(charger.playerCharges() > 0, "wireless_charger must charge nearby players");

        int heaterSnowX = 46;
        areaWorld.setBlockId(heaterSnowX, 64, 1, "minecraft:snow");
        for (AreaEffectLogic.Kind kind :
                List.of(
                        AreaEffectLogic.Kind.ANTIGRAVITY,
                        AreaEffectLogic.Kind.POTION_SPRINKLER,
                        AreaEffectLogic.Kind.BARBED_WIRE,
                        AreaEffectLogic.Kind.EXTERNAL_HEATER)) {
            AreaEffectLogic area = areaOf(behaviors, kind);
            assertTrue(area != null, () -> kind.name());
            area.energy().insert(50_000L);
            for (int i = 0; i < 30; i++) {
                api.ticker().runTick();
            }
            assertTrue(area.effectApplications() >= 1, () -> kind.name() + " needs real area FX");
        }
        assertTrue(
                areaWorld.blockIdAt(heaterSnowX, 64, 1).filter("minecraft:snow"::equals).isEmpty(),
                "external_heater melts snow via logical area actor");

        assertTrue(behaviors.orechid() != null);
    }

    private static void assertWeatherController(SlimefunApi api) {
        StaticWorldEnvironmentView weatherWorld =
                new StaticWorldEnvironmentView("minecraft:overworld").raining(true).thundering(false);
        MachineLocation loc = MachineLocation.of("minecraft:overworld", 8, 64, 8);
        api.menus().create(loc, Machines.WEATHER_CONTROLLER);
        EnergyNode energy = EnergyNode.create(EnergyNodeType.CONSUMER, 4_096L);
        AreaEffectLogic weather =
                new AreaEffectLogic(
                        "weather_probe",
                        AreaEffectLogic.Kind.WEATHER,
                        energy,
                        32L,
                        1,
                        () -> api.menus().get(loc),
                        () -> weatherWorld,
                        () -> loc,
                        4,
                        1);
        energy.insert(50_000L);
        BlockMenu menu = api.menus().get(loc).orElseThrow();
        menu.set(4, LogicalItemStack.ofVanilla("minecraft:sunflower", 1));
        for (int i = 0; i < 2; i++) {
            weather.tick();
        }
        assertTrue(!weatherWorld.isRaining(), "weather_controller clear catalyst");

        weatherWorld.raining(false).thundering(false);
        menu.set(4, LogicalItemStack.ofVanilla("minecraft:lilac", 1));
        for (int i = 0; i < 2; i++) {
            weather.tick();
        }
        assertTrue(weatherWorld.isRaining() && !weatherWorld.isThundering(), "weather_controller rain");

        weatherWorld.raining(true).thundering(false);
        menu.set(4, LogicalItemStack.ofVanilla("minecraft:creeper_head", 1));
        for (int i = 0; i < 2; i++) {
            weather.tick();
        }
        assertTrue(weatherWorld.isThundering(), "weather_controller thunder");
        assertEquals(
                Optional.of(AreaEffectLogic.WeatherMode.THUNDER),
                weather.lastWeather(),
                "thunder catalyst recorded");
    }

    private static AreaEffectLogic areaOf(MachineBehaviors behaviors, AreaEffectLogic.Kind kind) {
        return behaviors.behaviors().stream()
                .filter(AreaEffectLogic.class::isInstance)
                .map(AreaEffectLogic.class::cast)
                .filter(a -> a.kind() == kind)
                .findFirst()
                .orElse(null);
    }

    private static int countCulinaryFuels() {
        try {
            var field = FuelGeneratorLogic.class.getDeclaredField("CULINARY");
            field.setAccessible(true);
            @SuppressWarnings("unchecked")
            java.util.Map<String, ?> map = (java.util.Map<String, ?>) field.get(null);
            return map.size();
        } catch (ReflectiveOperationException e) {
            return 0;
        }
    }
}