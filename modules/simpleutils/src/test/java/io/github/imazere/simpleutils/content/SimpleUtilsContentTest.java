package io.github.imazere.simpleutils.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.simpleutils.guide.SimpleUtilsGuide;
import io.github.imazere.simpleutils.items.Machines;
import io.github.imazere.simpleutils.items.Materials;
import io.github.imazere.simpleutils.machines.ElectricConsumerLogic;
import io.github.imazere.simpleutils.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.simpleutils.items.UpstreamUtils;

class SimpleUtilsContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(SimpleUtils.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(SimpleUtils.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(SimpleUtils.MOD_ID, items, blocks);

        MachineBehaviors behaviors = SimpleUtilsContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamUtils.SIMPLE_WORKBENCH));
        assertTrue(api.items().contains(UpstreamUtils.SIMPLE_WRENCH));
        assertTrue(api.items().contains(Materials.UTILITY_CORE));
        assertTrue(api.items().contains(Machines.AUTO_CRAFTER));
        assertEquals(13 + api.catalog().size(), api.items().size());
        assertEquals(13, bridge.size());
        assertTrue(api.recipes().size() >= 13);
        assertEquals(3, api.ticker().size());
        assertEquals(3, api.energy().nodeCount());
        assertEquals(3, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.AUTO_CRAFTER));
        assertTrue(api.menus().hasPreset(Machines.AUTO_CRAFTER));
        assertTrue(api.guide().itemGroups().get(SimpleUtilsGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 4);
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
        assertTrue(api.multiblocks().isRegistered(UpstreamUtils.SIMPLE_SIEVE));

    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = SimpleUtilsContent.register(
                api,
                new MinecraftItemBridge(
                        SimpleUtils.MOD_ID,
                        DeferredRegister.createItems(SimpleUtils.MOD_ID),
                        DeferredRegister.createBlocks(SimpleUtils.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("auto_crafter");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
