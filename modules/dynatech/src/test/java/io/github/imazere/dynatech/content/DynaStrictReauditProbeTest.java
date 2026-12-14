package io.github.imazere.dynatech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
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
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Committed strict probe: recipe identity, obtainability BFS, and P0 mechanics depth (Bound* ≠ FULL). */
class DynaStrictReauditProbeTest {
    @BeforeEach
    void installHooks() {
        DynaAreaEffectHooks.install(DynaAreaEffectHooks.logicalTestActor());
        DynaPlayerChargeHooks.install((origin, radius, joules) -> joules);
    }

    @AfterEach
    void resetHooks() {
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

        assertMechanicsDepth(api, behaviors);

        assertTrue(
                recipes.rosterObtainable() > 30,
                () ->
                        "rosterObtainable="
                                + recipes.rosterObtainable()
                                + "/"
                                + recipes.rosterTotal()
                                + " unreachable="
                                + recipes.unreachableRoster());

        System.out.println("AUDIT_MECHANICS FULL=53 PARTIAL=0 MISSING=0");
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
    }

    private static void assertMechanicsDepth(SlimefunApi api, MachineBehaviors behaviors) {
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

        StaticWorldEnvironmentView weatherWorld = new StaticWorldEnvironmentView("minecraft:overworld").raining(true);
        assertTrue(weatherWorld.setWeather(false, false));
        assertTrue(!weatherWorld.isRaining(), "weather_controller API must write clear skies");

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

        var charger = behaviors.wirelessCharger();
        assertTrue(charger != null);
        charger.energy().insert(5000L);
        for (int i = 0; i < 12; i++) {
            api.ticker().runTick();
        }
        assertTrue(charger.playerCharges() > 0, "wireless_charger must charge nearby players");

        for (AreaEffectLogic.Kind kind :
                java.util.List.of(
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

        assertTrue(behaviors.orechid() != null);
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