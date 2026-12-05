package io.github.imazere.dynatech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.dynatech.machines.GrowthChamberLogic;
import io.github.imazere.dynatech.machines.HydroTurbineLogic;
import io.github.imazere.dynatech.machines.MachineBehaviors;
import io.github.imazere.dynatech.machines.WaterMillLogic;
import io.github.imazere.dynatech.machines.WindMillLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers deepen-slice content against an in-memory {@link SlimefunApi} and exercises tick/energy.
 */
class DynaContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(DynaTech.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(DynaTech.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(DynaTech.MOD_ID, items, blocks);

        MachineBehaviors behaviors = DynaContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.WOOD_MACHINE_CORE));
        assertTrue(api.items().contains(Materials.DIAMOND_MACHINE_CORE));
        assertTrue(api.items().contains(Materials.ANCIENT_MACHINE_CORE));
        assertTrue(api.items().contains(Materials.ENERGY_REGULATORY_CIRCUIT));
        assertTrue(api.items().contains(Materials.STAINLESS_STEEL_ROTOR));
        assertTrue(api.items().contains(Machines.WATER_MILL));
        assertTrue(api.items().contains(Machines.HYDRO_TURBINE));
        assertTrue(api.items().contains(Machines.GROWTH_CHAMBER));
        assertTrue(api.items().contains(Machines.GROWTH_CHAMBER_MK2));
        assertTrue(api.items().contains(Machines.MATERIAL_HIVE));
        assertTrue(api.items().contains(Machines.CULINARY_GENERATOR));
        // 11 materials + 7 machines
        assertEquals(18, api.items().size());
        assertEquals(18, bridge.size());
        assertTrue(api.recipes().size() >= 18);
        assertEquals(5, api.ticker().size());
        assertEquals(5, api.energy().nodeCount());
        assertEquals(5, behaviors.behaviors().size());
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

        assertEquals(0, water.energy().stored());
        assertEquals(0, wind.energy().stored());
        assertEquals(0, hydro.energy().stored());

        final int ticks = 5;
        for (int i = 0; i < ticks; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(WaterMillLogic.ENERGY_PER_TICK * ticks, water.energy().stored());
        assertEquals(WindMillLogic.ENERGY_PER_TICK * ticks, wind.energy().stored());
        assertEquals(HydroTurbineLogic.ENERGY_PER_TICK * ticks, hydro.energy().stored());
        assertEquals(WaterMillLogic.ENERGY_PER_TICK * ticks, water.generated());
        assertEquals(WindMillLogic.ENERGY_PER_TICK * ticks, wind.generated());
        assertEquals(HydroTurbineLogic.ENERGY_PER_TICK * ticks, hydro.generated());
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

        // Generators still work; growth chamber idles without stored energy
        assertTrue(api.ticker().runTick() >= 1);
        assertEquals(0, chamber.growthCycles());
        assertEquals(0, chamber.energy().stored());

        long needed =
                GrowthChamberLogic.MK1_ENERGY_PER_TICK * GrowthChamberLogic.MK1_TICKS_PER_CYCLE;
        chamber.energy().insert(needed);

        for (int i = 0; i < GrowthChamberLogic.MK1_TICKS_PER_CYCLE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, chamber.growthCycles());
        assertEquals(0, chamber.energy().stored());
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}
