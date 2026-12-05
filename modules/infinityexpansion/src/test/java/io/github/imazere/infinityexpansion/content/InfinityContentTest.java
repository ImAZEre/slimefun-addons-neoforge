package io.github.imazere.infinityexpansion.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.machines.CobblePressLogic;
import io.github.imazere.infinityexpansion.machines.MachineBehaviors;
import io.github.imazere.infinityexpansion.machines.VoidHarvesterLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers deepen-slice content against an in-memory {@link SlimefunApi} and exercises tick/energy.
 */
class InfinityContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(InfinityExpansion.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(InfinityExpansion.MOD_ID, items, blocks);

        MachineBehaviors behaviors = InfinityContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.VOID_BIT));
        assertTrue(api.items().contains(Materials.INFINITY_CORE));
        assertTrue(api.items().contains(Materials.COBBLE_5));
        assertTrue(api.items().contains(Machines.VOID_HARVESTER));
        assertTrue(api.items().contains(Machines.QUARRY));
        assertTrue(api.items().contains(Machines.DATA_INFUSER));
        // 21 materials + 6 machines
        assertEquals(27, api.items().size());
        assertEquals(27, bridge.size());
        assertTrue(api.recipes().getType(Machines.VOID_HARVESTER_TYPE.id()).isPresent());
        assertTrue(api.recipes().getType(Machines.QUARRY_TYPE.id()).isPresent());
        assertTrue(api.recipes().size() >= 16);
        assertEquals(4, api.ticker().size());
        assertEquals(4, api.energy().nodeCount());
        assertEquals(4, behaviors.behaviors().size());
    }

    @Test
    void voidHarvesterConsumesEnergyAndProducesBits() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(InfinityExpansion.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(InfinityExpansion.MOD_ID, items, blocks);

        MachineBehaviors behaviors = InfinityContent.register(api, bridge);
        VoidHarvesterLogic harvester = behaviors.voidHarvester();
        CobblePressLogic press = behaviors.cobblePress();

        // Without energy, machines idle
        assertEquals(0, api.ticker().runTick());
        assertEquals(0, harvester.bitsProduced());

        harvester.energy().insert(VoidHarvesterLogic.ENERGY_PER_TICK * VoidHarvesterLogic.TICKS_PER_BIT);
        press.energy().insert(CobblePressLogic.ENERGY_PER_TICK * CobblePressLogic.TICKS_PER_COMPRESS);

        for (int i = 0; i < VoidHarvesterLogic.TICKS_PER_BIT; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, harvester.bitsProduced());
        assertEquals(1, press.compressions());
        assertEquals(0, harvester.energy().stored());
    }
}
