package io.github.imazere.compressioncraft.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.compressioncraft.CompressionCraft;
import io.github.imazere.compressioncraft.guide.CompressionCraftGuide;
import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.compressioncraft.items.Materials;
import io.github.imazere.compressioncraft.items.UpstreamCompressionCraft;
import io.github.imazere.compressioncraft.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class CompressionCraftContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(CompressionCraft.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(CompressionCraft.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(CompressionCraft.MOD_ID, items, blocks);

        MachineBehaviors behaviors = CompressionCraftContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.COMPRESSED_COBBLESTONE));
        assertTrue(api.items().contains(Machines.COMPACTOR));
        assertTrue(api.items().contains(UpstreamCompressionCraft.JC_COMPRESSOR_1));
        assertTrue(api.items().contains(UpstreamCompressionCraft.JC_COBBLESTONE_6));
        int bound = 9 + UpstreamCompressionCraft.ITEM_COUNT;
        assertEquals(bound + api.catalog().size(), api.items().size());
        assertEquals(bound, bridge.size());
        assertTrue(api.recipes().size() >= bound);
        int tickers = 3 + UpstreamCompressionCraft.MACHINE_COUNT;
        assertEquals(tickers, api.ticker().size());
        assertEquals(tickers, api.energy().nodeCount());
        // Compactor is a dedicated CompactorLogic; remaining electric consumers stay mapped.
        assertEquals(2 + UpstreamCompressionCraft.MACHINE_COUNT, behaviors.consumerCount());
        assertNotNull(behaviors.compactor());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.COMPACTOR));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamCompressionCraft.JC_COMPRESSOR_6));
        assertTrue(api.menus().hasPreset(Machines.COMPACTOR));
        assertTrue(api.menus().hasPreset(UpstreamCompressionCraft.JC_DECOMPRESSOR_1));
        assertTrue(api.guide().itemGroups().get(CompressionCraftGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = CompressionCraftContent.register(
                api,
                new MinecraftItemBridge(
                        CompressionCraft.MOD_ID,
                        DeferredRegister.createItems(CompressionCraft.MOD_ID),
                        DeferredRegister.createBlocks(CompressionCraft.MOD_ID)));

        var logic = behaviors.compactor();
        assertNotNull(logic);
        var menu =
                api.menus()
                        .create(
                                io.github.imazere.slimefun.api.machine.MachineLocation.of(
                                        "compressioncraft", 0, 64, 0),
                                Machines.COMPACTOR);
        menu.set(19, LogicalItemStack.ofSlimefun(Materials.COMPRESSED_COBBLESTONE, 2));
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
        assertTrue(logic.crafts() >= 1);
        assertEquals(Materials.DOUBLE_COMPRESSED_COBBLESTONE, logic.lastOutput().orElseThrow());
    }
}
