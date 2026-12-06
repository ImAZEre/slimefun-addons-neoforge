package io.github.imazere.coloredenderchests.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.coloredenderchests.guide.ColoredEnderChestsGuide;
import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.Materials;
import io.github.imazere.coloredenderchests.machines.ElectricConsumerLogic;
import io.github.imazere.coloredenderchests.machines.MachineBehaviors;
import io.github.imazere.coloredenderchests.persistence.ColoredEnderNamedStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;

class ColoredEnderChestsContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ColoredEnderChests.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ColoredEnderChests.MOD_ID, items, blocks);

        MachineBehaviors behaviors = ColoredEnderChestsContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamColoredChests.SMALL_15_15_15));
        assertTrue(api.items().contains(UpstreamColoredChests.SMALL_0_0_0));
        assertTrue(api.items().contains(UpstreamColoredChests.BIG_0_0_0));
        assertTrue(api.items().contains(UpstreamColoredChests.big(7, 3, 12)));
        assertTrue(api.items().contains(Materials.ENDER_CHEST_FRAME));
        assertTrue(api.items().contains(Machines.WHITE_ENDER_CHEST));
        int bound = 8 + UpstreamColoredChests.ITEM_COUNT; // 3 mats + 5 machines + 8192
        assertEquals(bound + api.catalog().size(), api.items().size());
        assertEquals(bound, bridge.size());
        assertTrue(api.recipes().size() >= bound);
        assertEquals(5, api.ticker().size());
        assertEquals(5, api.energy().nodeCount());
        assertEquals(5, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.WHITE_ENDER_CHEST));
        assertTrue(api.menus().hasPreset(Machines.WHITE_ENDER_CHEST));
        assertTrue(api.menus().hasPreset(UpstreamColoredChests.SMALL_0_0_0));
        assertTrue(api.menus().hasPreset(UpstreamColoredChests.BIG_15_15_15));
        assertEquals(27, api.menus().getPreset(UpstreamColoredChests.SMALL_0_0_0).orElseThrow().size());
        assertEquals(54, api.menus().getPreset(UpstreamColoredChests.BIG_0_0_0).orElseThrow().size());
        assertTrue(api.guide().itemGroups().get(ColoredEnderChestsGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(ColoredEnderChestsGuide.RESEARCH_COLORED).isPresent());
        assertTrue(api.guide().researches().get(ColoredEnderChestsGuide.RESEARCH_BIG_COLORED).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void namedStoragePersistsColorInventories() {
        SlimefunApi api = SlimefunApi.createDefault();
        ColoredEnderChestsContent.register(
                api,
                new MinecraftItemBridge(
                        ColoredEnderChests.MOD_ID,
                        DeferredRegister.createItems(ColoredEnderChests.MOD_ID),
                        DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID)));

        ColoredEnderNamedStorageWiring wiring = ColoredEnderNamedStorageWiring.register(api);
        wiring.saveColorInventory(Machines.WHITE_ENDER_CHEST, "{\"slots\":[]}");
        assertTrue(wiring.loadColorInventory(Machines.WHITE_ENDER_CHEST).isPresent());
        assertEquals("white", wiring.colorOf(Machines.WHITE_ENDER_CHEST).orElseThrow());
        assertTrue(wiring.colorOf(Machines.RED_ENDER_CHEST).isPresent());
    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ColoredEnderChestsContent.register(
                api,
                new MinecraftItemBridge(
                        ColoredEnderChests.MOD_ID,
                        DeferredRegister.createItems(ColoredEnderChests.MOD_ID),
                        DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("white_ender_chest");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
