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
import io.github.imazere.compressioncraft.machines.CompressionChains;
import io.github.imazere.compressioncraft.machines.ItemCompressorLogic;
import io.github.imazere.compressioncraft.machines.ItemDecompressorLogic;
import io.github.imazere.compressioncraft.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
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
        assertTrue(api.items().contains(id("jc_crying_obsidian_6")));
        int bound = 9 + UpstreamCompressionCraft.ITEM_COUNT;
        assertEquals(bound + api.catalog().size(), api.items().size());
        assertEquals(bound, bridge.size());
        assertTrue(api.recipes().size() >= bound);
        // 1 CompactorLogic + compressors + decompressors
        int tickers = 1 + behaviors.compressorCount() + behaviors.decompressorCount();
        assertEquals(tickers, api.ticker().size());
        assertEquals(tickers, api.energy().nodeCount());
        // auto_compressor + 6 JC compressors; decompressor + 6 JC decompressors
        assertEquals(1 + UpstreamCompressionCraft.MACHINE_COUNT / 2, behaviors.compressorCount());
        assertEquals(1 + UpstreamCompressionCraft.MACHINE_COUNT / 2, behaviors.decompressorCount());
        assertEquals(UpstreamCompressionCraft.MACHINE_COUNT + 2, behaviors.consumerCount());
        assertNotNull(behaviors.compactor());
        assertEquals(0, behaviors.generatorCount());
        assertEquals(51, CompressionChains.familyCount());
        assertEquals(306, CompressionChains.materialCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.COMPACTOR));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamCompressionCraft.JC_COMPRESSOR_6));
        assertTrue(api.machineDefinitions().isRegistered(UpstreamCompressionCraft.JC_DECOMPRESSOR_1));
        assertTrue(api.menus().hasPreset(Machines.COMPACTOR));
        assertTrue(api.menus().hasPreset(UpstreamCompressionCraft.JC_DECOMPRESSOR_1));
        assertTrue(api.guide().itemGroups().get(CompressionCraftGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
        assertTrue(api.recipes().byType(Machines.DECOMPRESSOR_TYPE).size() >= 255);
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
        MachineLocation loc = behaviors.prototypeLocation("compactor");
        var menu = api.menus().create(loc, Machines.COMPACTOR);
        menu.set(19, LogicalItemStack.ofSlimefun(Materials.COMPRESSED_COBBLESTONE, 2));
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
        assertTrue(logic.crafts() >= 1);
        assertEquals(Materials.DOUBLE_COMPRESSED_COBBLESTONE, logic.lastOutput().orElseThrow());
    }

    @Test
    void upstreamCompressorCraftsEightToOne() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = register(api);

        ItemCompressorLogic logic = behaviors.compressor("jc_compressor_1");
        assertNotNull(logic);
        MachineLocation loc = behaviors.prototypeLocation("jc_compressor_1");
        var menu = api.menus().create(loc, UpstreamCompressionCraft.JC_COMPRESSOR_1);
        menu.set(19, LogicalItemStack.ofVanilla("minecraft:cobblestone", 16));
        // Tier-1 compressor: 8 ticks/cycle → one craft leaves 8 cobble.
        for (int i = 0; i < 8; i++) {
            logic.energy().insert(10_000L);
            api.ticker().runTick();
        }
        assertEquals(1, logic.cycles());
        assertEquals(1, logic.crafts());
        assertEquals(UpstreamCompressionCraft.JC_COBBLESTONE_1, logic.lastOutput().orElseThrow());
        assertEquals(8, menu.get(19).count());
        assertEquals(UpstreamCompressionCraft.JC_COBBLESTONE_1, menu.get(24).slimefunId().orElseThrow());
        assertEquals(1, menu.get(24).count());
    }

    @Test
    void upstreamDecompressorExpandsOneToEightVanilla() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = register(api);

        ItemDecompressorLogic logic = behaviors.decompressor("jc_decompressor_1");
        assertNotNull(logic);
        MachineLocation loc = behaviors.prototypeLocation("jc_decompressor_1");
        var menu = api.menus().create(loc, UpstreamCompressionCraft.JC_DECOMPRESSOR_1);
        menu.set(19, LogicalItemStack.ofSlimefun(UpstreamCompressionCraft.JC_COBBLESTONE_1, 2));
        for (int i = 0; i < 8; i++) {
            logic.energy().insert(10_000L);
            api.ticker().runTick();
        }
        assertEquals(1, logic.cycles());
        assertEquals(1, logic.crafts());
        LogicalItemStack out = logic.lastOutput().orElseThrow();
        assertEquals("minecraft:cobblestone", out.vanillaItemId().orElseThrow());
        assertEquals(8, out.count());
        assertEquals(1, menu.get(19).count());
        assertEquals("minecraft:cobblestone", menu.get(24).vanillaItemId().orElseThrow());
        assertEquals(8, menu.get(24).count());
    }

    @Test
    void upstreamDecompressorExpandsSlimefunTier() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = register(api);

        ItemDecompressorLogic logic = behaviors.decompressor("jc_decompressor_2");
        assertNotNull(logic);
        MachineLocation loc = behaviors.prototypeLocation("jc_decompressor_2");
        var menu = api.menus().create(loc, UpstreamCompressionCraft.JC_DECOMPRESSOR_2);
        menu.set(19, LogicalItemStack.ofSlimefun(UpstreamCompressionCraft.JC_COBBLESTONE_2, 1));
        for (int i = 0; i < 40; i++) {
            logic.energy().insert(10_000L);
            api.ticker().runTick();
        }
        assertTrue(logic.crafts() >= 1);
        assertEquals(UpstreamCompressionCraft.JC_COBBLESTONE_1, logic.lastSlimefunOutput().orElseThrow());
        assertTrue(menu.get(19).isEmpty());
        assertEquals(UpstreamCompressionCraft.JC_COBBLESTONE_1, menu.get(24).slimefunId().orElseThrow());
        assertEquals(8, menu.get(24).count());
    }

    private static MachineBehaviors register(SlimefunApi api) {
        return CompressionCraftContent.register(
                api,
                new MinecraftItemBridge(
                        CompressionCraft.MOD_ID,
                        DeferredRegister.createItems(CompressionCraft.MOD_ID),
                        DeferredRegister.createBlocks(CompressionCraft.MOD_ID)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(CompressionCraft.MOD_ID, path);
    }
}
