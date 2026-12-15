package io.github.imazere.slimefunorechunks.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefunorechunks.guide.SlimefunOreChunksGuide;
import io.github.imazere.slimefunorechunks.items.Machines;
import io.github.imazere.slimefunorechunks.items.Materials;
import io.github.imazere.slimefunorechunks.machines.ElectricConsumerLogic;
import io.github.imazere.slimefunorechunks.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.slimefunorechunks.items.UpstreamOreChunks;

class SlimefunOreChunksContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(SlimefunOreChunks.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(SlimefunOreChunks.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(SlimefunOreChunks.MOD_ID, items, blocks);

        MachineBehaviors behaviors = SlimefunOreChunksContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamOreChunks.MAGNESIUM_ORE_CHUNK));
        assertTrue(api.items().contains(UpstreamOreChunks.ZINC_ORE_CHUNK));
        assertTrue(api.items().contains(UpstreamOreChunks.IRON_ORE_CHUNK));
        assertTrue(api.items().contains(Machines.CHUNK_GRINDER));
        assertEquals(15 + api.catalog().size(), api.items().size());
        assertEquals(15, bridge.size());
        assertTrue(api.recipes().size() >= 15);
        assertEquals(3, api.ticker().size());
        assertEquals(3, api.energy().nodeCount());
        assertEquals(3, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.CHUNK_GRINDER));
        assertTrue(api.menus().hasPreset(Machines.CHUNK_GRINDER));
        assertTrue(api.guide().itemGroups().get(SlimefunOreChunksGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = SlimefunOreChunksContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunOreChunks.MOD_ID,
                        DeferredRegister.createItems(SlimefunOreChunks.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunOreChunks.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("chunk_grinder");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
