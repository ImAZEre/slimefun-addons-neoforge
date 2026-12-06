package io.github.imazere.electricspawners.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.electricspawners.guide.ElectricSpawnersGuide;
import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.electricspawners.items.Materials;
import io.github.imazere.electricspawners.machines.ElectricConsumerLogic;
import io.github.imazere.electricspawners.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.electricspawners.items.UpstreamSpawners;

class ElectricSpawnersContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ElectricSpawners.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ElectricSpawners.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ElectricSpawners.MOD_ID, items, blocks);

        MachineBehaviors behaviors = ElectricSpawnersContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamSpawners.ELECTRIC_SPAWNER_CREEPER));
        assertTrue(api.items().contains(UpstreamSpawners.ELECTRIC_SPAWNER_BLAZE));
        assertTrue(api.items().contains(Materials.SPAWNER_CORE));
        assertTrue(api.items().contains(Machines.ELECTRIC_SPAWNER_ZOMBIE));
        assertEquals(34 + api.catalog().size(), api.items().size());
        assertEquals(34, bridge.size());
        assertTrue(api.recipes().size() >= 33);
        assertEquals(28, api.ticker().size());
        assertEquals(28, api.energy().nodeCount());
        assertEquals(28, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.ELECTRIC_SPAWNER_ZOMBIE));
        assertTrue(api.menus().hasPreset(Machines.ELECTRIC_SPAWNER_ZOMBIE));
        assertTrue(api.guide().itemGroups().get(ElectricSpawnersGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ElectricSpawnersContent.register(
                api,
                new MinecraftItemBridge(
                        ElectricSpawners.MOD_ID,
                        DeferredRegister.createItems(ElectricSpawners.MOD_ID),
                        DeferredRegister.createBlocks(ElectricSpawners.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("electric_spawner_zombie");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
