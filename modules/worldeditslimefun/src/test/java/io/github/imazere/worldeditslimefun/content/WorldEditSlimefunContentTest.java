package io.github.imazere.worldeditslimefun.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.worldeditslimefun.WorldEditSlimefun;
import io.github.imazere.worldeditslimefun.guide.WorldEditSlimefunGuide;
import io.github.imazere.worldeditslimefun.items.Machines;
import io.github.imazere.worldeditslimefun.items.Materials;
import io.github.imazere.worldeditslimefun.items.UpstreamWand;
import io.github.imazere.worldeditslimefun.machines.ElectricConsumerLogic;
import io.github.imazere.worldeditslimefun.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class WorldEditSlimefunContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(WorldEditSlimefun.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(WorldEditSlimefun.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(WorldEditSlimefun.MOD_ID, items, blocks);

        MachineBehaviors behaviors = WorldEditSlimefunContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamWand.WESF_WAND));
        assertTrue(api.items().contains(Materials.SCHEMATIC_TOKEN));
        assertTrue(api.items().contains(Machines.SCHEMATIC_BINDER));
        assertEquals(10 + api.catalog().size(), api.items().size());
        assertEquals(10, bridge.size());
        assertTrue(api.recipes().size() >= 10);
        assertEquals(2, api.ticker().size());
        assertEquals(2, api.energy().nodeCount());
        assertEquals(2, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.SCHEMATIC_BINDER));
        assertTrue(api.menus().hasPreset(Machines.SCHEMATIC_BINDER));
        assertTrue(api.guide().itemGroups().get(WorldEditSlimefunGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = WorldEditSlimefunContent.register(
                api,
                new MinecraftItemBridge(
                        WorldEditSlimefun.MOD_ID,
                        DeferredRegister.createItems(WorldEditSlimefun.MOD_ID),
                        DeferredRegister.createBlocks(WorldEditSlimefun.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("schematic_binder");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
