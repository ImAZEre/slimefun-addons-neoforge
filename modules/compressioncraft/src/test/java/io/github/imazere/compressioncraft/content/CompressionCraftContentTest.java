package io.github.imazere.compressioncraft.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.compressioncraft.CompressionCraft;
import io.github.imazere.compressioncraft.guide.CompressionCraftGuide;
import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.compressioncraft.items.Materials;
import io.github.imazere.compressioncraft.machines.ElectricConsumerLogic;
import io.github.imazere.compressioncraft.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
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
        assertEquals(8 + api.catalog().size(), api.items().size());
        assertEquals(8, bridge.size());
        assertTrue(api.recipes().size() >= 8);
        assertEquals(3, api.ticker().size());
        assertEquals(3, api.energy().nodeCount());
        assertEquals(3, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.COMPACTOR));
        assertTrue(api.menus().hasPreset(Machines.COMPACTOR));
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

        ElectricConsumerLogic logic = behaviors.consumer("compactor");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
