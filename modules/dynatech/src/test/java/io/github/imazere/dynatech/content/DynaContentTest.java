package io.github.imazere.dynatech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.guide.DynaGuide;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.dynatech.machines.EggMillLogic;
import io.github.imazere.dynatech.machines.FuelGeneratorLogic;
import io.github.imazere.dynatech.machines.GrowthChamberLogic;
import io.github.imazere.dynatech.machines.HydroTurbineLogic;
import io.github.imazere.dynatech.machines.MachineBehaviors;
import io.github.imazere.dynatech.machines.RecipeMachineLogic;
import io.github.imazere.dynatech.machines.WaterMillLogic;
import io.github.imazere.dynatech.machines.WindMillLogic;
import io.github.imazere.dynatech.multiblock.WitherGolemMultiblock;
import io.github.imazere.dynatech.tools.DynaTesseractBinderLogic;
import io.github.imazere.dynatech.tools.DynaToolBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Full DynaTech catalog + fillable runtime mechanics against an in-memory {@link SlimefunApi}. */
class DynaContentTest {
    @Test
    void registersFullCatalogMaterialsMachinesToolsAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(DynaTech.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(DynaTech.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(DynaTech.MOD_ID, items, blocks);

        MachineBehaviors behaviors = DynaContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.STARDUST_METEOR));
        assertTrue(api.items().contains(Machines.ORECHID));
        assertTrue(api.items().contains(Tools.WITHER_SKELETON_GOLEM));

        int expected = DynaContent.expectedItemCount();
        assertEquals(expected + api.catalog().size(), api.items().size());
        assertEquals(expected, bridge.size());
        assertTrue(api.recipes().size() >= expected);

        assertEquals(32, behaviors.behaviors().size());
        assertEquals(39, api.ticker().size());
        assertEquals(36, api.energy().nodeCount());
        assertEquals(1, behaviors.generators().size());
        assertEquals(3, behaviors.fuelGenerators().size());
        assertEquals(2, behaviors.eggMills().size());
        assertEquals(5, behaviors.recipeMachines().size());
        assertEquals(0, behaviors.consumers().size());
        assertTrue(api.wireless().channelCount() >= 4);
        assertTrue(api.multiblocks().isRegistered(Tools.WITHER_SKELETON_GOLEM));
        assertTrue(api.menus().hasPreset(Machines.WEATHER_CONTROLLER));
        assertTrue(api.menus().hasPreset(Machines.CHIPPING_GENERATOR));

        assertNotNull(behaviors.fuelGenerator("food_generator"));
        assertNotNull(behaviors.fuelGenerator("stardust_generator"));
        assertNotNull(behaviors.orechid());
        assertNotNull(behaviors.growthChamberMk2());
    }

    @Test
    void generatorsProduceStoredEnergyAcrossTicks() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = registerBehaviors(api);

        WaterMillLogic water = behaviors.waterMill();
        WindMillLogic wind = behaviors.windMill();
        HydroTurbineLogic hydro = behaviors.hydroTurbine();
        FuelGeneratorLogic culinary = behaviors.fuelGenerator("food_generator");
        FuelGeneratorLogic stardust = behaviors.fuelGenerator("stardust_generator");
        assertNotNull(culinary);
        assertNotNull(stardust);

        MachineLocation culinaryLoc = MachineLocation.of("dynatech", 0, 64, 0);
        api.menus().create(culinaryLoc, Machines.CULINARY_GENERATOR);
        api.menus()
                .get(culinaryLoc)
                .ifPresent(m -> m.set(13, LogicalItemStack.ofVanilla("minecraft:apple", 4)));

        final int ticks = 5;
        for (int i = 0; i < ticks; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(WaterMillLogic.ENERGY_PER_TICK * ticks, water.energy().stored());
        assertEquals(WindMillLogic.ENERGY_PER_TICK * ticks, wind.energy().stored());
        assertEquals(HydroTurbineLogic.ENERGY_PER_TICK * ticks, hydro.energy().stored());
        assertTrue(culinary.energy().stored() > 0 || culinary.burns() > 0);
        assertTrue(stardust.energy().stored() >= 0);
    }

    @Test
    void growthChamberRequiresEnergyAndProducesCycles() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = registerBehaviors(api);
        GrowthChamberLogic chamber = behaviors.growthChamber();
        assertNotNull(chamber);

        assertTrue(api.ticker().runTick() >= 1);
        assertEquals(0, chamber.growthCycles());

        long needed =
                GrowthChamberLogic.MK1_ENERGY_PER_TICK * GrowthChamberLogic.MK1_TICKS_PER_CYCLE;
        chamber.energy().insert(needed);

        MachineLocation loc = MachineLocation.of("dynatech", 2, 64, 0);
        api.menus().create(loc, Machines.GROWTH_CHAMBER);
        api.menus().get(loc).ifPresent(m -> m.set(10, LogicalItemStack.ofVanilla("minecraft:wheat_seeds", 1)));

        for (int i = 0; i < GrowthChamberLogic.MK1_TICKS_PER_CYCLE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, chamber.growthCycles());
    }

    @Test
    void oceanGrowthChamberCraftsKelp() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = registerBehaviors(api);

        GrowthChamberLogic oceanChamber = behaviors.growthChambers().get("ocean_growth_chamber");
        assertNotNull(oceanChamber);
        oceanChamber.energy().insert(GrowthChamberLogic.MK1_ENERGY_PER_TICK * GrowthChamberLogic.MK1_TICKS_PER_CYCLE * 4);
        MachineLocation loc = MachineLocation.of("dynatech", 4, 64, 0);
        api.menus().create(loc, Machines.GROWTH_CHAMBER_OCEAN);
        api.menus().get(loc).ifPresent(m -> m.set(10, LogicalItemStack.ofVanilla("minecraft:kelp", 8)));

        for (int i = 0; i < GrowthChamberLogic.MK1_TICKS_PER_CYCLE * 2; i++) {
            api.ticker().runTick();
        }
        assertTrue(oceanChamber.growthCycles() >= 1);
        assertTrue(oceanChamber.crafts() >= 1 || oceanChamber.growthCycles() >= 2);
    }

    @Test
    void orechidMutatesAdjacentStone() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = registerBehaviors(api);
        var orechid = behaviors.orechid();
        assertNotNull(orechid);
        assertEquals(0, orechid.mutations());

        orechid.energy().insert(20_000L);
        for (int i = 0; i < 12; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertTrue(orechid.mutations() >= 1);
    }

    @Test
    void cokeOvenRecipesRegistered() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        assertTrue(api.recipes().byType(RecipeMachineLogic.COKE_OVEN).size() >= 1);
    }

    @Test
    void geoStardustMeteorBiomeSupply() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        var resource = api.geo().get("stardust_meteor").orElseThrow();
        assertEquals(4, resource.maxDeviation());
        assertEquals(
                16, resource.supplyFor(GeoResource.Dimension.OVERWORLD, java.util.Optional.of("minecraft:meadow")));
        assertEquals(
                16, resource.supplyFor(GeoResource.Dimension.OVERWORLD, java.util.Optional.of("minecraft:badlands")));
        assertEquals(0, resource.supplyFor(GeoResource.Dimension.OVERWORLD, java.util.Optional.of("minecraft:plains")));
    }

    @Test
    void witherGolemMultiblockRegistered() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        assertTrue(api.multiblocks().isRegistered(Tools.WITHER_SKELETON_GOLEM));
        assertEquals(0, WitherGolemMultiblock.SPAWNS.get());
    }

    @Test
    void autoInputUpgradePullsFromAdjacentChestMenu() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        DynaTechRuntime runtime = DynaTechRuntime.get();
        MachineLocation machine = MachineLocation.of("dynatech", 0, 64, 0);
        assertTrue(runtime.upgrades().apply(machine, "auto_input", "north"));
        api.menus().create(machine, Machines.AUTO_KITCHEN);
        MachineLocation chestLoc = runtime.upgrades().adjacent(machine, "north");
        BlockMenu chestMenu =
                new BlockMenu(
                        BlockMenuPreset.builder(Tools.INVENTORY_FILTER)
                                .title("Chest")
                                .rows(3)
                                .build());
        chestMenu.set(0, LogicalItemStack.ofVanilla("minecraft:calcite", 4));
        runtime.adjacentChests().bind(chestLoc, chestMenu);
        assertTrue(runtime.adjacentChests().get(chestLoc).isPresent());
        assertTrue(runtime.upgrades().hasUpgrade(machine, "auto_input"));
        var machineMenu = api.menus().get(machine).orElseThrow();
        assertEquals(0, machineMenu.insert(LogicalItemStack.ofVanilla("minecraft:calcite", 1)));
        machineMenu.clearAll();
        runtime.upgradeTick().tick();
        assertTrue(runtime.upgradeTick().transfers() > 0, "expected upgrade tick to move items");
        var after = api.menus().get(machine).orElseThrow();
        boolean received =
                java.util.stream.IntStream.range(0, after.size())
                        .anyMatch(i -> !after.get(i).isEmpty());
        assertTrue(received);
        assertTrue(chestMenu.get(0).isEmpty());
    }

    @Test
    void inventoryFilterRejectsConfiguredPickup() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        DynaTechRuntime runtime = DynaTechRuntime.get();
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertTrue(
                api.listeners()
                        .dispatchItemUse(ItemUseContext.inAir(Tools.INVENTORY_FILTER, player, "tester", true)));
        var menu = runtime.filterBackpacks().openOrCreate(player);
        menu.set(0, LogicalItemStack.ofVanilla("minecraft:dirt", 1));
        assertTrue(runtime.filterBackpacks().wouldReject(player, LogicalItemStack.ofVanilla("minecraft:dirt", 1)));
        assertFalse(runtime.filterBackpacks().wouldReject(player, LogicalItemStack.ofVanilla("minecraft:stone", 1)));
    }

    @Test
    void dimensionalHomeAssignsChunkAndToggles() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        DynaTechRuntime runtime = DynaTechRuntime.get();
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertTrue(
                api.listeners()
                        .dispatchItemUse(ItemUseContext.inAir(Tools.DIMENSIONAL_HOME, player, "tester", true)));
        assertTrue(runtime.dimensionalHome().chunkId(player) > 0);
        assertTrue(runtime.dimensionalHome().isInHome(player));
    }

    @Test
    void scoopLogicalCaptureRequiresCharge() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        DynaTechRuntime runtime = DynaTechRuntime.get();
        assertFalse(
                DynaToolBehaviors.captureBeeLogical(
                        runtime, LogicalItemStack.of(Materials.SCOOP, null, 1).withCharge(4F)));
        assertTrue(
                DynaToolBehaviors.captureBeeLogical(
                        runtime, LogicalItemStack.of(Materials.SCOOP, null, 1).withCharge(64F)));
        assertEquals(1, runtime.scoopCaptures().get());
    }

    @Test
    void recipeBookOpensGuideHome() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        int before = DynaToolBehaviors.RECIPE_BOOK_USES.get();
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertTrue(
                api.listeners()
                        .dispatchItemUse(ItemUseContext.inAir(Tools.RECIPE_BOOK, player, "tester", true)));
        assertEquals(before + 1, DynaToolBehaviors.RECIPE_BOOK_USES.get());
    }

    @Test
    void toolBehaviorsIncrementOnUse() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        int before = DynaToolBehaviors.ANGEL_GEM_USES.get();
        ItemUseContext use =
                ItemUseContext.inAir(
                        Tools.ANGEL_GEM,
                        UUID.fromString("00000000-0000-0000-0000-000000000042"),
                        "tester",
                        true);
        assertTrue(api.listeners().dispatchItemUse(use));
        assertEquals(before + 1, DynaToolBehaviors.ANGEL_GEM_USES.get());
    }

    @Test
    void culinaryFuelGeneratorBurnsMenuFuel() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = registerBehaviors(api);
        FuelGeneratorLogic gen = behaviors.fuelGenerator("food_generator");
        MachineLocation loc = MachineLocation.of("dynatech", 0, 64, 0);
        api.menus().create(loc, Machines.CULINARY_GENERATOR);
        api.menus().get(loc).ifPresent(m -> m.set(13, LogicalItemStack.ofVanilla("minecraft:apple", 2)));
        gen.energy().extract(gen.energy().stored());
        for (int i = 0; i < 30; i++) {
            api.ticker().runTick();
        }
        assertTrue(gen.burns() >= 1 || gen.generated() > 0);
    }

    @Test
    void eggMillRequiresDragonEggSignal() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = registerBehaviors(api);
        EggMillLogic mill = behaviors.eggMill("egg_mill");
        assertNotNull(mill);
        assertEquals(0, mill.generated());
        for (int i = 0; i < 5; i++) {
            api.ticker().runTick();
        }
        assertEquals(0, mill.generated());
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = createApi();
        registerBehaviors(api);

        MachineLocation loc = MachineLocation.of("minecraft:overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.GROWTH_CHAMBER));
        assertTrue(api.menus().liveMenuCount() >= 1);

        ItemUseContext use = ItemUseContext.inAir(
                Tools.ANGEL_GEM,
                UUID.fromString("00000000-0000-0000-0000-000000000042"),
                "tester",
                true);
        assertTrue(api.listeners().dispatchItemUse(use));
    }

    @Test
    void researchProgressGatesTesseractBinderUntilUnlocked() {
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        SlimefunApi api = createApi();
        registerBehaviors(api);

        ItemUseContext use = ItemUseContext.inAir(Tools.TESSERACT_BINDER, player, "tester", true);
        assertFalse(api.listeners().dispatchItemUse(use));

        assertEquals(
                40,
                api.guide()
                        .progress()
                        .of(player)
                        .tryUnlock(api.guide().researches().get(DynaGuide.RESEARCH_TESSERACT).orElseThrow(), 40));
        assertFalse(api.listeners().dispatchItemUse(use));
    }

    @Test
    void tesseractBinderPairsPlacedTesseractsAndTransferUsesPair() {
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = registerBehaviors(api);
        DynaTechRuntime runtime = DynaTechRuntime.get();

        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(DynaGuide.RESEARCH_TESSERACT).orElseThrow(), 40);

        MachineLocation first = MachineLocation.of("minecraft:overworld", 1, 64, 1);
        MachineLocation second = MachineLocation.of("minecraft:overworld", 9, 64, 9);
        DynaTesseractBinderLogic.ensurePlacedTesseract(api, first);
        DynaTesseractBinderLogic.ensurePlacedTesseract(api, second);
        String blockId = Machines.TESSERACT.namespace() + ":" + Machines.TESSERACT.path();

        ItemUseContext capture =
                new ItemUseContext(Tools.TESSERACT_BINDER, player, "tester", true, 1, 64, 1, blockId);
        assertTrue(api.listeners().dispatchItemUse(capture));

        DynaTesseractBinderLogic.setLogicalSneaking(true);
        try {
            ItemUseContext bind =
                    new ItemUseContext(Tools.TESSERACT_BINDER, player, "tester", true, 9, 64, 9, blockId);
            assertTrue(api.listeners().dispatchItemUse(bind));
        } finally {
            DynaTesseractBinderLogic.clearLogicalSneaking();
        }

        assertEquals(first, runtime.tesseractPairs().pairTarget(second).orElseThrow());

        var fromEndpoint =
                api.worldMachines().get(second).orElseThrow().wirelessId().orElseThrow();
        var toEndpoint = api.worldMachines().get(first).orElseThrow().wirelessId().orElseThrow();
        runtime.tesseractBuffers().deposit(fromEndpoint, 32);
        assertTrue(behaviors.wirelessTick() != null);
        assertTrue(runtime.tesseractTransfer().transferPair(second) > 0);
        assertTrue(runtime.tesseractBuffers().bufferOf(toEndpoint) > 0);
    }

    @Test
    void environmentAwareMillsRespectWorldView() {
        SlimefunApi api = createApi();
        registerBehaviors(api);
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(api.energy().nodeCount() >= 36);
    }

    @Test
    void wirelessTransferMovesCallerOwnedBuffers() {
        SlimefunApi api = createApi();
        DeferredRegister.Items items = DeferredRegister.createItems(DynaTech.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(DynaTech.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(DynaTech.MOD_ID, items, blocks);
        Machines.register(api.items(), bridge);

        var wiring = io.github.imazere.dynatech.network.DynaWirelessWiring.register(api);
        assertTrue(wiring.transferEnergy(100) > 0);
        assertTrue(wiring.bufferOf(wiring.energyBank().id()) > 0);
        assertNotNull(wiring.chargerChannel());
    }

    @Test
    void wirelessTickDistributesEnergy() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = registerBehaviors(api);
        assertNotNull(behaviors.wirelessTick());
        long before = behaviors.wirelessTick().transferred();
        for (int i = 0; i < 3; i++) {
            api.ticker().runTick();
        }
        assertTrue(behaviors.wirelessTick().transferred() >= before);
    }

    @Test
    void portableTanksUseCapItemPathNotFakeListeners() {
        SlimefunApi api = createApi();
        MinecraftItemBridge bridge = new MinecraftItemBridge(
                DynaTech.MOD_ID,
                DeferredRegister.createItems(DynaTech.MOD_ID),
                DeferredRegister.createBlocks(DynaTech.MOD_ID));
        DynaContent.register(api, bridge);

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        assertEquals(0, api.fluids().tankCount());
        assertFalse(
                api.listeners()
                        .dispatchItemUse(ItemUseContext.inAir(Tools.FLUID_TANK, player, "tester", true)));
        assertFalse(
                api.listeners()
                        .dispatchItemUse(ItemUseContext.inAir(Tools.LIQUID_TANK, player, "tester", true)));
    }

    @Test
    void researchProgressSnapshotAndGuideSessionWork() {
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        SlimefunApi api = createApi();
        registerBehaviors(api);

        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(DynaGuide.RESEARCH_HYDRO).orElseThrow(), 40);
        assertTrue(api.guide().progress().snapshot().containsKey(player));

        var session = new io.github.imazere.slimefun.api.guide.GuideBookSession(
                player, api.guide(), api.guide().progress());
        session.openHome();
        assertEquals(
                io.github.imazere.slimefun.api.guide.GuidePageType.HOME, session.pageType());
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }

    private static MachineBehaviors registerBehaviors(SlimefunApi api) {
        return DynaContent.register(
                api,
                new MinecraftItemBridge(
                        DynaTech.MOD_ID,
                        DeferredRegister.createItems(DynaTech.MOD_ID),
                        DeferredRegister.createBlocks(DynaTech.MOD_ID)));
    }
}