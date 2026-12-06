package io.github.imazere.extratools.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.extratools.guide.ExtraToolsGuide;
import io.github.imazere.extratools.items.Machines;
import io.github.imazere.extratools.items.Materials;
import io.github.imazere.extratools.machines.ElectricConsumerLogic;
import io.github.imazere.extratools.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.extratools.items.UpstreamMachines;

class ExtraToolsContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExtraTools.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExtraTools.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExtraTools.MOD_ID, items, blocks);

        MachineBehaviors behaviors = ExtraToolsContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamMachines.PULVERIZER));
        assertTrue(api.items().contains(UpstreamMachines.GOLD_TRANSMUTER));
        assertTrue(api.items().contains(Materials.REINFORCED_HANDLE));
        assertTrue(api.items().contains(Machines.TOOL_FORGE));
        assertEquals(17 + api.catalog().size(), api.items().size());
        assertEquals(17, bridge.size());
        assertTrue(api.recipes().size() >= 17);
        assertEquals(1, api.ticker().size());
        assertEquals(1, api.energy().nodeCount());
        assertEquals(1, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.TOOL_FORGE));
        assertTrue(api.menus().hasPreset(Machines.TOOL_FORGE));
        assertTrue(api.guide().itemGroups().get(ExtraToolsGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ExtraToolsContent.register(
                api,
                new MinecraftItemBridge(
                        ExtraTools.MOD_ID,
                        DeferredRegister.createItems(ExtraTools.MOD_ID),
                        DeferredRegister.createBlocks(ExtraTools.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("tool_forge");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
