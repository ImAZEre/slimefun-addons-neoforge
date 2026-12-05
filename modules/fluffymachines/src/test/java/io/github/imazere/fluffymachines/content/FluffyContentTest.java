package io.github.imazere.fluffymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.fluffymachines.machines.ChargingBenchLogic;
import io.github.imazere.fluffymachines.machines.DustFabricatorLogic;
import io.github.imazere.fluffymachines.machines.GeneratorCoreLogic;
import io.github.imazere.fluffymachines.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers deepen-slice content against an in-memory {@link SlimefunApi} and exercises tick/energy.
 */
class FluffyContentTest {
    @Test
    void registersToolsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FluffyMachines.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FluffyMachines.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FluffyMachines.MOD_ID, items, blocks);

        MachineBehaviors behaviors = FluffyContent.register(api, bridge);

        assertTrue(api.items().contains(ToolsAndMisc.WATERING_CAN));
        assertTrue(api.items().contains(ToolsAndMisc.PAXEL));
        assertTrue(api.items().contains(ToolsAndMisc.PORTABLE_CHARGER));
        assertTrue(api.items().contains(Machines.AUTO_CRAFTING_TABLE));
        assertTrue(api.items().contains(Machines.DUST_FABRICATOR));
        assertTrue(api.items().contains(Machines.CHARGING_BENCH));
        assertTrue(api.items().contains(Machines.BACKPACK_LOADER));
        // 9 tools/misc + 9 machines
        assertEquals(18, api.items().size());
        assertEquals(18, bridge.size());
        assertTrue(api.recipes().size() >= 18);
        assertEquals(4, api.ticker().size());
        assertEquals(4, api.energy().nodeCount());
        assertEquals(4, behaviors.behaviors().size());
    }

    @Test
    void generatorInsertsEnergyAndConsumersAdvanceWithStoredEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FluffyMachines.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FluffyMachines.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FluffyMachines.MOD_ID, items, blocks);

        MachineBehaviors behaviors = FluffyContent.register(api, bridge);
        DustFabricatorLogic fabricator = behaviors.dustFabricator();
        ChargingBenchLogic bench = behaviors.chargingBench();
        GeneratorCoreLogic generator = behaviors.generatorCore();

        // Without energy, consumers idle (generator still works)
        assertTrue(api.ticker().runTick() >= 1);
        assertEquals(0, fabricator.fabrications());
        assertEquals(0, bench.chargeCycles());
        assertEquals(1, generator.ticksGenerated());
        assertEquals(GeneratorCoreLogic.ENERGY_PER_TICK, generator.energy().stored());

        fabricator.energy().insert(DustFabricatorLogic.ENERGY_PER_TICK * DustFabricatorLogic.TICKS_PER_FABRICATION);
        bench.energy().insert(ChargingBenchLogic.ENERGY_PER_TICK * ChargingBenchLogic.TICKS_PER_CHARGE);

        for (int i = 0; i < DustFabricatorLogic.TICKS_PER_FABRICATION; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, fabricator.fabrications());
        assertEquals(1, bench.chargeCycles());
        assertEquals(0, fabricator.energy().stored());
        assertEquals(0, bench.energy().stored());
        assertEquals(1 + DustFabricatorLogic.TICKS_PER_FABRICATION, generator.ticksGenerated());
    }
}
