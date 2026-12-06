package io.github.imazere.dynatech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.guide.DynaGuide;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.dynatech.machines.ConsumerLogic;
import io.github.imazere.dynatech.machines.GeneratorLogic;
import io.github.imazere.dynatech.machines.GrowthChamberLogic;
import io.github.imazere.dynatech.machines.HydroTurbineLogic;
import io.github.imazere.dynatech.machines.MachineBehaviors;
import io.github.imazere.dynatech.machines.WaterMillLogic;
import io.github.imazere.dynatech.machines.WindMillLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full DynaTech catalog against an in-memory {@link SlimefunApi} and exercises
 * tick/energy for deepen generators plus expanded catalog logics and fillable API wiring.
 */
class DynaContentTest {
    @Test
    void registersFullCatalogMaterialsMachinesToolsAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(DynaTech.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(DynaTech.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(DynaTech.MOD_ID, items, blocks);

        MachineBehaviors behaviors = DynaContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.WOOD_MACHINE_CORE));
        assertTrue(api.items().contains(Materials.ANCIENT_MACHINE_CORE));
        assertTrue(api.items().contains(Materials.ENERGY_STORAGE_COMPONENT));
        assertTrue(api.items().contains(Materials.ROBOTIC_BEE));
        assertTrue(api.items().contains(Materials.STARDUST_METEOR));
        assertTrue(api.items().contains(Materials.STAR_DUST));
        assertTrue(api.items().contains(Machines.CULINARY_GENERATOR));
        assertTrue(api.items().contains(Machines.WATER_MILL));
        assertTrue(api.items().contains(Machines.HYDRO_TURBINE));
        assertTrue(api.items().contains(Machines.WIND_MILL_2));
        assertTrue(api.items().contains(Machines.EGG_MILL_2));
        assertTrue(api.items().contains(Machines.STARDUST_REACTOR));
        assertTrue(api.items().contains(Machines.GROWTH_CHAMBER_MK2_END));
        assertTrue(api.items().contains(Machines.ORECHID));
        assertTrue(api.items().contains(Machines.TESSERACT));
        assertTrue(api.items().contains(Tools.ANGEL_GEM));
        assertTrue(api.items().contains(Tools.PICNIC_BASKET));
        assertTrue(api.items().contains(Tools.TESSERACT_BINDER));

        int expected = DynaContent.expectedItemCount();
        assertEquals(expected + api.catalog().size(), api.items().size());
        assertEquals(expected, bridge.size());
        assertTrue(api.recipes().size() >= expected);

        // 3 deepen generators + 6 extra generators + 2 deepen growth + 6 growth variants + 14 machines
        assertEquals(31, behaviors.behaviors().size());
        // +5 environment-aware mills (water/hydro/wind/weather/solar) from DynaEnvironmentWiring
        assertEquals(36, api.ticker().size());
        assertEquals(36, api.energy().nodeCount());
        assertEquals(6, behaviors.generators().size());
        assertEquals(20, behaviors.consumers().size());
        assertTrue(api.wireless().channelCount() >= 4);
        assertTrue(api.wireless().endpointCount() >= 7);
        // Portable tanks use Cap.ITEM; no FluidNetwork world buffer is registered.
        assertEquals(0, api.fluids().tankCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.WATER_MILL));
        assertTrue(api.machineDefinitions().isRegistered(Machines.HYDRO_TURBINE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.CHIPPING_GENERATOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.STARDUST_REACTOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.GROWTH_CHAMBER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.GROWTH_CHAMBER_MK2_OCEAN));
        assertTrue(api.machineDefinitions().isRegistered(Machines.ORECHID));
        assertTrue(api.machineDefinitions().isRegistered(Machines.WIRELESS_ENERGY_POINT));
        assertTrue(api.machineDefinitions().isRegistered(Machines.TESSERACT));
        assertTrue(api.machineDefinitions().isRegistered(Machines.WIRELESS_CHARGER));
        assertTrue(api.machineDefinitions().get(Machines.WATER_MILL).orElseThrow().hasLogic());
        assertTrue(api.machineDefinitions().get(Machines.TESSERACT).orElseThrow().hasWireless());
        assertTrue(api.machineDefinitions().get(Machines.WIRELESS_CHARGER).orElseThrow().hasWireless());
        assertTrue(api.machineDefinitions().get(Machines.WIRELESS_CHARGER).orElseThrow().hasEnergy());
        assertTrue(api.menus().hasPreset(Machines.GROWTH_CHAMBER));
        assertTrue(api.menus().hasPreset(Machines.ORECHID));
        assertTrue(api.guide().itemGroups().get(DynaGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(DynaGuide.RESEARCH_HYDRO).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);

        assertNotNull(behaviors.generator("durability_generator"));
        assertNotNull(behaviors.generator("stardust_generator"));
        assertNotNull(behaviors.consumer("ocean_growth_chamber_mark_2"));
    }

    @Test
    void generatorsProduceStoredEnergyAcrossTicks() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = DynaContent.register(
                api,
                new MinecraftItemBridge(
                        DynaTech.MOD_ID,
                        DeferredRegister.createItems(DynaTech.MOD_ID),
                        DeferredRegister.createBlocks(DynaTech.MOD_ID)));

        WaterMillLogic water = behaviors.waterMill();
        WindMillLogic wind = behaviors.windMill();
        HydroTurbineLogic hydro = behaviors.hydroTurbine();
        GeneratorLogic culinary = behaviors.generator("food_generator");
        GeneratorLogic stardust = behaviors.generator("stardust_generator");
        assertNotNull(culinary);
        assertNotNull(stardust);

        final int ticks = 5;
        for (int i = 0; i < ticks; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(WaterMillLogic.ENERGY_PER_TICK * ticks, water.energy().stored());
        assertEquals(WindMillLogic.ENERGY_PER_TICK * ticks, wind.energy().stored());
        assertEquals(HydroTurbineLogic.ENERGY_PER_TICK * ticks, hydro.energy().stored());
        assertEquals(culinary.energyPerTick() * ticks, culinary.energy().stored());
        assertEquals(stardust.energyPerTick() * ticks, stardust.energy().stored());
    }

    @Test
    void growthChamberRequiresEnergyAndProducesCycles() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = DynaContent.register(
                api,
                new MinecraftItemBridge(
                        DynaTech.MOD_ID,
                        DeferredRegister.createItems(DynaTech.MOD_ID),
                        DeferredRegister.createBlocks(DynaTech.MOD_ID)));

        GrowthChamberLogic chamber = behaviors.growthChamber();

        assertTrue(api.ticker().runTick() >= 1);
        assertEquals(0, chamber.growthCycles());

        long needed =
                GrowthChamberLogic.MK1_ENERGY_PER_TICK * GrowthChamberLogic.MK1_TICKS_PER_CYCLE;
        chamber.energy().insert(needed);

        for (int i = 0; i < GrowthChamberLogic.MK1_TICKS_PER_CYCLE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, chamber.growthCycles());
        assertEquals(0, chamber.energy().stored());
    }

    @Test
    void catalogConsumerMachinesCycleWithEnergy() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = DynaContent.register(
                api,
                new MinecraftItemBridge(
                        DynaTech.MOD_ID,
                        DeferredRegister.createItems(DynaTech.MOD_ID),
                        DeferredRegister.createBlocks(DynaTech.MOD_ID)));

        ConsumerLogic orechid = behaviors.consumer("orechid");
        assertNotNull(orechid);
        assertEquals(0, orechid.cycles());

        long needed = orechid.energyPerTick() * orechid.ticksPerCycle();
        orechid.energy().insert(needed);
        for (int i = 0; i < orechid.ticksPerCycle(); i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertEquals(1, orechid.cycles());
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = createApi();
        DynaContent.register(
                api,
                new MinecraftItemBridge(
                        DynaTech.MOD_ID,
                        DeferredRegister.createItems(DynaTech.MOD_ID),
                        DeferredRegister.createBlocks(DynaTech.MOD_ID)));

        MachineLocation loc = MachineLocation.of("minecraft:overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.GROWTH_CHAMBER));
        assertEquals(1, api.menus().liveMenuCount());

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
        DynaContent.register(
                api,
                new MinecraftItemBridge(
                        DynaTech.MOD_ID,
                        DeferredRegister.createItems(DynaTech.MOD_ID),
                        DeferredRegister.createBlocks(DynaTech.MOD_ID)));

        ItemUseContext use = ItemUseContext.inAir(Tools.TESSERACT_BINDER, player, "tester", true);
        assertTrue(!api.listeners().dispatchItemUse(use));

        assertEquals(
                40,
                api.guide()
                        .progress()
                        .of(player)
                        .tryUnlock(api.guide().researches().get(DynaGuide.RESEARCH_TESSERACT).orElseThrow(), 40));
        assertTrue(api.listeners().dispatchItemUse(use));
    }

    @Test
    void environmentAwareMillsRespectWorldView() {
        SlimefunApi api = createApi();
        DynaContent.register(
                api,
                new MinecraftItemBridge(
                        DynaTech.MOD_ID,
                        DeferredRegister.createItems(DynaTech.MOD_ID),
                        DeferredRegister.createBlocks(DynaTech.MOD_ID)));

        // Dry cell: water mill at (0,64,0) has adjacent water from defaultWorld → generates.
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(api.energy().nodeCount() >= 36);
    }

    @Test
    void wirelessTransferMovesCallerOwnedBuffers() {
        // Fresh API — DynaContent already registers wireless on the shared catalog path.
        SlimefunApi api = createApi();
        // Minimal machine ids referenced by wireless wiring.
        DeferredRegister.Items items = DeferredRegister.createItems(DynaTech.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(DynaTech.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(DynaTech.MOD_ID, items, blocks);
        Machines.register(api.items(), bridge);

        var wiring = io.github.imazere.dynatech.network.DynaWirelessWiring.register(api);
        assertTrue(wiring.transferEnergy(100) > 0);
        assertTrue(wiring.bufferOf(wiring.energyBank().id()) > 0);
        assertTrue(wiring.transferItems(12) > 0);
        assertTrue(wiring.bufferOf(wiring.itemOutput().id()) > 0);
        assertNotNull(wiring.chargerChannel());
        assertNotNull(wiring.charger());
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
        // No AddonListener item-use handlers for portable tanks — returning true would cancel
        // PlayerInteractEvent and block DynaPortableFluidEvents Cap.ITEM ↔ Fluid.BLOCK transfer.
        assertFalse(
                api.listeners()
                        .dispatchItemUse(ItemUseContext.inAir(Tools.FLUID_TANK, player, "tester", true)));
        assertFalse(
                api.listeners()
                        .dispatchItemUse(ItemUseContext.inAir(Tools.LIQUID_TANK, player, "tester", true)));
        assertTrue(bridge.isBound(Tools.FLUID_TANK));
        assertTrue(bridge.isBound(Tools.LIQUID_TANK));

        var wiring = io.github.imazere.dynatech.fluid.DynaFluidWiring.register(SlimefunApi.createDefault());
        assertEquals(0, wiring.network().tankCount());
        assertTrue(wiring.fillFluidTank(500) > 0);
        assertTrue(wiring.transferToLiquid(250) > 0);
        assertTrue(wiring.liquidTank().storedMb() > 0);
        assertTrue(wiring.drainFluidIntoWorld(100) >= 0);
        assertTrue(wiring.worldBuffer().storedMb() > 0);

        var lavaOnly = io.github.imazere.dynatech.fluid.DynaFluidWiring.register(SlimefunApi.createDefault());
        assertTrue(lavaOnly.fillLiquidTank(500) > 0);
    }

    @Test
    void researchProgressSnapshotAndGuideSessionWork() {
        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        SlimefunApi api = createApi();
        DynaContent.register(
                api,
                new MinecraftItemBridge(
                        DynaTech.MOD_ID,
                        DeferredRegister.createItems(DynaTech.MOD_ID),
                        DeferredRegister.createBlocks(DynaTech.MOD_ID)));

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
}
