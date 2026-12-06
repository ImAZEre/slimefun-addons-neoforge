package io.github.imazere.fastmachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.guide.FastMachinesGuide;
import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.fastmachines.items.Materials;
import io.github.imazere.fastmachines.machines.ElectricConsumerLogic;
import io.github.imazere.fastmachines.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;

class FastMachinesContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FastMachines.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FastMachines.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FastMachines.MOD_ID, items, blocks);

        MachineBehaviors behaviors = FastMachinesContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamFastMachines.FAST_ANCIENT_ALTAR));
        assertTrue(api.items().contains(UpstreamFastMachines.FAST_CORE));
        assertTrue(api.items().contains(Materials.SPEED_CIRCUIT));
        assertTrue(api.items().contains(Machines.FAST_FURNACE));
        assertEquals(20 + api.catalog().size(), api.items().size());
        assertEquals(20, bridge.size());
        assertTrue(api.recipes().size() >= 20);
        assertEquals(13, api.ticker().size());
        assertEquals(13, api.energy().nodeCount());
        assertEquals(13, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.FAST_FURNACE));
        assertTrue(api.menus().hasPreset(Machines.FAST_FURNACE));
        assertTrue(api.guide().itemGroups().get(FastMachinesGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FastMachinesContent.register(
                api,
                new MinecraftItemBridge(
                        FastMachines.MOD_ID,
                        DeferredRegister.createItems(FastMachines.MOD_ID),
                        DeferredRegister.createBlocks(FastMachines.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("fast_furnace");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
