package io.github.imazere.galactifun.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.machines.CircuitPressLogic;
import io.github.imazere.galactifun.machines.ConsumerLogic;
import io.github.imazere.galactifun.machines.GeneratorLogic;
import io.github.imazere.galactifun.machines.MachineBehaviors;
import io.github.imazere.galactifun.machines.OxygenCollectorLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GalactifunContentTest {
    private static final int EXPECTED_ITEM_COUNT = 68;

    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge bridge = bridge();

        GalactifunContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.ION_ENGINE));
        assertTrue(api.items().contains(Machines.FUSION_REACTOR));
        assertEquals(EXPECTED_ITEM_COUNT, api.items().size());
        assertEquals(EXPECTED_ITEM_COUNT, bridge.size());
        assertTrue(api.recipes().size() >= EXPECTED_ITEM_COUNT);
    }

    @Test
    void wiresDeepenTickAndEnergyBehaviors() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GalactifunContent.register(api, bridge());

        assertEquals(7, api.ticker().size());
        assertEquals(7, api.energy().nodeCount());
        assertTrue(behaviors.consumer("diamond_anvil") != null);
        assertTrue(behaviors.generator("fusion_reactor") != null);
    }

    @Test
    void circuitPressRequiresEnergyAndProducesCircuits() {
        SlimefunApi api = SlimefunApi.createDefault();
        CircuitPressLogic press = GalactifunContent.register(api, bridge()).circuitPress();

        long needed = CircuitPressLogic.ENERGY_PER_TICK * CircuitPressLogic.TICKS_PER_CIRCUIT;
        press.energy().insert(needed);

        for (int i = 0; i < CircuitPressLogic.TICKS_PER_CIRCUIT; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, press.circuitsProduced());
    }

    @Test
    void oxygenCollectorRequiresEnergyAndFillsCanisters() {
        SlimefunApi api = SlimefunApi.createDefault();
        OxygenCollectorLogic collector =
                GalactifunContent.register(api, bridge()).oxygenCollector();

        long needed =
                OxygenCollectorLogic.ENERGY_PER_TICK * OxygenCollectorLogic.TICKS_PER_CANISTER;
        collector.energy().insert(needed);

        for (int i = 0; i < OxygenCollectorLogic.TICKS_PER_CANISTER; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, collector.canistersFilled());
    }

    @Test
    void diamondAnvilConsumerCountsCycles() {
        SlimefunApi api = SlimefunApi.createDefault();
        ConsumerLogic anvil = GalactifunContent.register(api, bridge()).consumer("diamond_anvil");

        long perCycle = anvil.energyPerTick() * anvil.ticksPerCycle();
        anvil.energy().insert(perCycle);

        for (int i = 0; i < anvil.ticksPerCycle(); i++) {
            api.ticker().runTick();
        }

        assertEquals(1, anvil.cycles());
    }

    @Test
    void fusionReactorGeneratesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        GeneratorLogic fusion = GalactifunContent.register(api, bridge()).generator("fusion_reactor");

        api.ticker().runTick();

        assertEquals(fusion.energyPerTick(), fusion.generated());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Galactifun.MOD_ID,
                DeferredRegister.createItems(Galactifun.MOD_ID),
                DeferredRegister.createBlocks(Galactifun.MOD_ID));
    }
}