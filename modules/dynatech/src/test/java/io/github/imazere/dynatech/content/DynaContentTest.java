package io.github.imazere.dynatech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.DynaTech;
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
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the full DynaTech catalog against an in-memory {@link SlimefunApi} and exercises
 * tick/energy for deepen generators plus expanded catalog logics.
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
        assertTrue(api.items().contains(Materials.STAR_DUST));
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
        assertEquals(expected, api.items().size());
        assertEquals(expected, bridge.size());
        assertTrue(api.recipes().size() >= expected);

        // 3 deepen generators + 6 extra generators + 2 deepen growth + 6 growth variants + 14 machines
        assertEquals(31, behaviors.behaviors().size());
        assertEquals(31, api.ticker().size());
        assertEquals(31, api.energy().nodeCount());
        assertEquals(6, behaviors.generators().size());
        assertEquals(20, behaviors.consumers().size());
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
        GeneratorLogic culinary = behaviors.generator("culinary_generator");
        GeneratorLogic stardust = behaviors.generator("stardust_reactor");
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

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}
