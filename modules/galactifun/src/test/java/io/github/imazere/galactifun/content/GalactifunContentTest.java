package io.github.imazere.galactifun.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.machines.CircuitPressLogic;
import io.github.imazere.galactifun.machines.MachineBehaviors;
import io.github.imazere.galactifun.machines.OxygenCollectorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers first-slice content against an in-memory {@link SlimefunApi} and exercises tick/energy.
 */
class GalactifunContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Galactifun.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Galactifun.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Galactifun.MOD_ID, items, blocks);

        MachineBehaviors behaviors = GalactifunContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.ALUMINUM_COMPOSITE));
        assertTrue(api.items().contains(Materials.HEAVY_DUTY_SHEET));
        assertTrue(api.items().contains(Materials.DIAMOND_CIRCUIT));
        assertTrue(api.items().contains(Materials.OXYGEN_CANISTER));
        assertTrue(api.items().contains(Machines.ASSEMBLY_TABLE));
        assertTrue(api.items().contains(Machines.CIRCUIT_PRESS));
        assertTrue(api.items().contains(Machines.OXYGEN_COLLECTOR));
        // 10 materials + 3 machines
        assertEquals(13, api.items().size());
        assertEquals(13, bridge.size());
        assertTrue(api.recipes().size() >= 13);
        assertEquals(2, api.ticker().size());
        assertEquals(2, api.energy().nodeCount());
        assertEquals(2, behaviors.behaviors().size());
    }

    @Test
    void circuitPressRequiresEnergyAndProducesCircuits() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = GalactifunContent.register(
                api,
                new MinecraftItemBridge(
                        Galactifun.MOD_ID,
                        DeferredRegister.createItems(Galactifun.MOD_ID),
                        DeferredRegister.createBlocks(Galactifun.MOD_ID)));

        CircuitPressLogic press = behaviors.circuitPress();

        assertTrue(api.ticker().runTick() >= 0);
        assertEquals(0, press.circuitsProduced());
        assertEquals(0, press.energy().stored());

        long needed = CircuitPressLogic.ENERGY_PER_TICK * CircuitPressLogic.TICKS_PER_CIRCUIT;
        press.energy().insert(needed);

        for (int i = 0; i < CircuitPressLogic.TICKS_PER_CIRCUIT; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, press.circuitsProduced());
        assertEquals(0, press.energy().stored());
    }

    @Test
    void oxygenCollectorRequiresEnergyAndFillsCanisters() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = GalactifunContent.register(
                api,
                new MinecraftItemBridge(
                        Galactifun.MOD_ID,
                        DeferredRegister.createItems(Galactifun.MOD_ID),
                        DeferredRegister.createBlocks(Galactifun.MOD_ID)));

        OxygenCollectorLogic collector = behaviors.oxygenCollector();

        long needed =
                OxygenCollectorLogic.ENERGY_PER_TICK * OxygenCollectorLogic.TICKS_PER_CANISTER;
        collector.energy().insert(needed);

        for (int i = 0; i < OxygenCollectorLogic.TICKS_PER_CANISTER; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, collector.canistersFilled());
        assertEquals(0, collector.energy().stored());
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}
