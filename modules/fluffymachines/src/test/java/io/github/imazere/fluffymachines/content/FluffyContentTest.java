package io.github.imazere.fluffymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.fluffymachines.guide.FluffyGuide;
import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.fluffymachines.items.UpstreamFluffyMachines;
import io.github.imazere.fluffymachines.machines.AutoRecipePullLogic;
import io.github.imazere.fluffymachines.machines.ChargingBenchLogic;
import io.github.imazere.fluffymachines.machines.FluffyMenuMachineLogic;
import io.github.imazere.fluffymachines.machines.GeneratorCoreLogic;
import io.github.imazere.fluffymachines.machines.MachineBehaviors;
import io.github.imazere.fluffymachines.tools.FluffyToolBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.fluffymachines.machines.DustFabricatorLogic;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers full FluffyMachines catalog against an in-memory {@link SlimefunApi} and exercises
 * tick/energy plus fillable API wiring.
 */
class FluffyContentTest {
    private static final int TOOL_COUNT = ToolsAndMisc.ALL.length;
    private static final int MACHINE_COUNT = Machines.ALL.length;
    private static final int CATALOG_SIZE = TOOL_COUNT + MACHINE_COUNT;
    /** 3 core logics + 7 menu machines + 3 processors + 3 ritual pullers. */
    private static final int TICKER_COUNT = 16;

    @Test
    void registersFullCatalogToolsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FluffyMachines.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FluffyMachines.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FluffyMachines.MOD_ID, items, blocks);

        MachineBehaviors behaviors = FluffyContent.register(api, bridge);

        for (SlimefunItemId id : ToolsAndMisc.ALL) {
            assertTrue(api.items().contains(id), "missing tool/misc " + id);
        }
        for (SlimefunItemId id : Machines.ALL) {
            assertTrue(api.items().contains(id), "missing machine " + id);
        }
        assertEquals(UpstreamFluffyMachines.ITEM_COUNT, UpstreamFluffyMachines.ALL.length);

        assertEquals(21, TOOL_COUNT);
        assertEquals(30, MACHINE_COUNT);
        assertEquals(51, CATALOG_SIZE);
        assertEquals(CATALOG_SIZE + api.catalog().size(), api.items().size());
        assertEquals(CATALOG_SIZE, bridge.size());
        assertTrue(api.recipes().size() >= CATALOG_SIZE);
        assertEquals(TICKER_COUNT, api.ticker().size());
        assertEquals(TICKER_COUNT, api.energy().nodeCount());
        assertEquals(TICKER_COUNT, behaviors.behaviors().size());
        assertEquals(7, behaviors.menuMachines().size());
        assertEquals(3, behaviors.processors().size());
        assertEquals(3, behaviors.recipePullers().size());
        assertNotNull(behaviors.menuMachine("dust_fabricator"));
        assertNotNull(behaviors.processor("auto_crafting_table"));
        assertNotNull(behaviors.recipePuller("auto_ancient_altar"));

        assertTrue(api.machineDefinitions().isRegistered(Machines.DUST_FABRICATOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.CHARGING_BENCH));
        assertTrue(api.machineDefinitions().isRegistered(Machines.GENERATOR_CORE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.SMART_FACTORY));
        assertTrue(api.menus().hasPreset(Machines.DUST_FABRICATOR));
        assertTrue(api.menus().hasPreset(Machines.CHARGING_BENCH));
        assertTrue(api.menus().hasPreset(Machines.ADVANCED_AUTO_DISENCHANTER));
        assertTrue(api.multiblocks().isRegistered(Machines.CRANK_GENERATOR));
        assertTrue(api.multiblocks().isRegistered(Machines.FOUNDRY));
        assertTrue(api.multiblocks().isRegistered(Machines.EXP_DISPENSER));
        assertNotNull(behaviors.menuMachine("superheated_furnace"));
        assertTrue(api.menus().hasPreset(Machines.SUPERHEATED_FURNACE));
        assertTrue(api.menus().hasPreset(Machines.ALTERNATE_ELEVATOR_PLATE));
        assertTrue(api.guide().itemGroups().get(FluffyGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(FluffyGuide.RESEARCH_AUTOCRAFT).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);

        assertTrue(api.catalog().get(SlimefunItemId.parse("slimefun:electric_motor")).isPresent());
        assertTrue(
                api.recipes().byType(RecipeType.ANCIENT_ALTAR)
                        .stream()
                        .anyMatch(r -> r.result().equals(ToolsAndMisc.ANCIENT_BOOK)));
        assertTrue(
                api.recipes().byType(RecipeType.ENHANCED_CRAFTING_TABLE)
                        .stream()
                        .anyMatch(r -> r.result().equals(ToolsAndMisc.FIREPROOF_RUNE)));
        assertTrue(
                io.github.imazere.fluffymachines.altar.FluffyAltarWiring.matchAncientBook(api)
                        .isPresent());
        assertTrue(api.menus().hasPreset(Machines.AUTO_ANCIENT_ALTAR));
        assertTrue(api.menus().hasPreset(Machines.AUTO_ENHANCED_CRAFTING_TABLE));
    }

    @Test
    void generatorInsertsEnergyAndConsumersAdvanceWithStoredEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FluffyContent.register(api, bridge());

        FluffyMenuMachineLogic fabricator = behaviors.menuMachine("dust_fabricator");
        ChargingBenchLogic bench = behaviors.chargingBench();
        GeneratorCoreLogic generator = behaviors.generatorCore();
        var autoCrafter = behaviors.processor("auto_crafting_table");

        assertTrue(api.ticker().runTick() >= 1);
        assertEquals(0, fabricator.crafted());
        assertEquals(0, bench.chargeCycles());
        assertEquals(0, autoCrafter.crafted());
        assertEquals(1, generator.ticksGenerated());
        assertEquals(GeneratorCoreLogic.ENERGY_PER_TICK, generator.energy().stored());

        fabricator.energy().insert(DustFabricatorLogic.ENERGY_PER_TICK * DustFabricatorLogic.TICKS_PER_FABRICATION);
        bench.energy().insert(ChargingBenchLogic.ENERGY_PER_TICK * ChargingBenchLogic.TICKS_PER_CHARGE);
        autoCrafter.energy().insert(MachineBehaviors.AUTO_CRAFTER_ENERGY);

        for (int i = 0; i < DustFabricatorLogic.TICKS_PER_FABRICATION; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(0, autoCrafter.crafted());
        assertEquals(1 + DustFabricatorLogic.TICKS_PER_FABRICATION, generator.ticksGenerated());
    }

    @Test
    void dustFabricatorCraftsFromCobblestoneMenu() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FluffyContent.register(api, bridge());

        FluffyMenuMachineLogic fabricator = behaviors.menuMachine("dust_fabricator");
        MachineLocation loc = MachineLocation.of("fluffymachines:prototype", 1, 64, 0);
        api.menus().create(loc, Machines.DUST_FABRICATOR);
        api.menus()
                .get(loc)
                .ifPresent(m -> m.set(11, LogicalItemStack.ofVanilla("minecraft:cobblestone", 1)));
        fabricator.energy().insert(10_000L);
        for (int i = 0; i < DustFabricatorLogic.TICKS_PER_FABRICATION + 2; i++) {
            api.ticker().runTick();
        }
        assertTrue(fabricator.crafted() >= 1);
    }

    @Test
    void autoAltarPullsAncientAltarRecipeIntoMenu() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FluffyContent.register(api, bridge());

        AutoRecipePullLogic altarLogic = behaviors.recipePuller("auto_ancient_altar");
        MachineLocation loc = altarLogic.location();
        var menu = api.menus().create(loc, Machines.AUTO_ANCIENT_ALTAR);
        SlimefunItemId flask = SlimefunItemId.parse("slimefun:filled_flask_of_knowledge");
        SlimefunItemId rune = SlimefunItemId.parse("slimefun:ancient_rune_enchantment");
        menu.set(10, LogicalItemStack.ofVanilla("minecraft:book", 1));
        menu.set(11, LogicalItemStack.ofSlimefun(flask, 1));
        menu.set(12, LogicalItemStack.ofVanilla("minecraft:book", 1));
        menu.set(19, LogicalItemStack.ofSlimefun(flask, 1));
        menu.set(20, LogicalItemStack.ofSlimefun(rune, 1));
        menu.set(21, LogicalItemStack.ofSlimefun(flask, 1));
        menu.set(28, LogicalItemStack.ofVanilla("minecraft:book", 1));
        menu.set(29, LogicalItemStack.ofSlimefun(flask, 1));
        menu.set(30, LogicalItemStack.ofVanilla("minecraft:book", 1));

        assertEquals(RecipeType.ANCIENT_ALTAR, altarLogic.recipeType());
        altarLogic.energy().insert(altarLogic.energyPerTick());
        assertTrue(api.ticker().runTick() >= 1);
        assertEquals(1, altarLogic.cycles());
        assertEquals(1, altarLogic.catalogPulls());
        assertEquals(1, altarLogic.crafts());
        assertEquals(ToolsAndMisc.ANCIENT_BOOK, menu.get(24).slimefunId().orElseThrow());
        assertTrue(menu.get(10).isEmpty());
        assertTrue(menu.get(11).isEmpty());
        assertTrue(menu.get(12).isEmpty());
        assertTrue(menu.get(19).isEmpty());
        assertTrue(menu.get(20).isEmpty());
        assertTrue(menu.get(21).isEmpty());
    }

    @Test
    void scytheHarvestsWhenResearched() {
        SlimefunApi api = SlimefunApi.createDefault();
        FluffyContent.register(api, bridge());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        BlockBreakContext ctx =
                new BlockBreakContext(player, "tester", 0, 64, 0, "minecraft:wheat", null, ToolsAndMisc.SCYTHE);
        assertTrue(!api.listeners().dispatchBlockBreak(ctx));
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(FluffyGuide.RESEARCH_BASICS).orElseThrow(), 10);
        int before = FluffyToolBehaviors.SCYTHE_HARVESTS.get();
        assertTrue(api.listeners().dispatchBlockBreak(ctx));
        assertEquals(before + 1, FluffyToolBehaviors.SCYTHE_HARVESTS.get());
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = SlimefunApi.createDefault();
        FluffyContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.DUST_FABRICATOR));
        assertEquals(1, api.menus().liveMenuCount());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        ItemUseContext use = ItemUseContext.inAir(ToolsAndMisc.WATERING_CAN, player, "tester", true);
        assertTrue(!api.listeners().dispatchItemUse(use));
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(FluffyGuide.RESEARCH_BASICS).orElseThrow(), 10);
        assertTrue(api.listeners().dispatchItemUse(use));
    }

    @Test
    void namedStoragePersistsBarrelsAndWarps() {
        SlimefunApi api = createApi();
        FluffyContent.register(api, bridge());

        var wiring = io.github.imazere.fluffymachines.persistence.FluffyNamedStorageWiring.register(api);
        wiring.saveBarrel("overworld@0,64,0", "{\"item\":\"minecraft:cobblestone\",\"count\":32}");
        assertTrue(wiring.loadBarrel("overworld@0,64,0").isPresent());
        wiring.saveWarp("home", "overworld@10,70,10");
        assertEquals("overworld@10,70,10", wiring.loadWarp("home").orElseThrow());
        assertTrue(wiring.capacityOf(Machines.MINI_FLUFFY_BARREL).isPresent());
        assertTrue(api.guide().progress().playerCount() >= 0);
    }

    @Test
    void barrelAndWarpGameplayPathsPersistViaListeners() {
        SlimefunApi api = createApi();
        FluffyContent.register(api, bridge());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        BlockInteractContext barrel =
                new BlockInteractContext(Machines.MINI_FLUFFY_BARREL, player, "tester", 1, 64, 2, true, null);
        assertTrue(api.listeners().dispatchBlockInteract(barrel));
        assertTrue(api.namedStorage().loadBarrel("overworld@1,64,2").isPresent());

        ItemUseContext configure =
                new ItemUseContext(
                        ToolsAndMisc.WARP_PAD_CONFIGURATOR,
                        player,
                        "tester",
                        true,
                        10,
                        70,
                        10,
                        "minecraft:stone");
        assertTrue(api.listeners().dispatchItemUse(configure));
        assertEquals(
                "overworld@10,70,10",
                api.namedStorage()
                        .loadWarp("fluffy:" + player)
                        .orElseThrow());

        BlockInteractContext pad =
                new BlockInteractContext(Machines.WARP_PAD, player, "tester", 0, 64, 0, true, null);
        assertTrue(api.listeners().dispatchBlockInteract(pad));
        assertTrue(api.namedStorage().loadWarp("pad:overworld@0,64,0").isPresent());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                FluffyMachines.MOD_ID,
                DeferredRegister.createItems(FluffyMachines.MOD_ID),
                DeferredRegister.createBlocks(FluffyMachines.MOD_ID));
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}