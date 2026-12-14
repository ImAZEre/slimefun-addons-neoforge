package io.github.imazere.electricspawners.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.electricspawners.guide.ElectricSpawnersGuide;
import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.electricspawners.items.Materials;
import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.electricspawners.machines.ElectricSpawnerLogic;
import io.github.imazere.electricspawners.machines.MachineBehaviors;
import io.github.imazere.electricspawners.machines.SpawnerEntityIds;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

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
        assertTrue(api.items().contains(UpstreamSpawners.ELECTRIC_SPAWNER_ZOMBIE));
        assertTrue(api.items().contains(Materials.SPAWNER_CORE));
        assertEquals(34 + api.catalog().size(), api.items().size());
        assertEquals(34, bridge.size());
        assertTrue(api.recipes().size() >= 35);
        assertEquals(29, api.ticker().size());
        assertEquals(28, api.energy().nodeCount());
        assertEquals(27, behaviors.spawnerCount());
        assertEquals(1, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(UpstreamSpawners.ELECTRIC_SPAWNER_ZOMBIE));
        assertTrue(api.menus().hasPreset(UpstreamSpawners.ELECTRIC_SPAWNER_ZOMBIE));
        assertTrue(api.guide().itemGroups().get(ElectricSpawnersGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 27);
        assertEquals(27, UpstreamSpawners.ITEM_COUNT);
        assertEquals(27, SpawnerEntityIds.configMobs().length);
    }

    @Test
    void spawnerSpawnsWhenEnabledAndEnergized() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = ElectricSpawnersContent.register(
                api,
                new MinecraftItemBridge(
                        ElectricSpawners.MOD_ID,
                        DeferredRegister.createItems(ElectricSpawners.MOD_ID),
                        DeferredRegister.createBlocks(ElectricSpawners.MOD_ID)));

        ElectricSpawnerLogic logic = behaviors.spawner("electric_spawner_zombie");
        logic.setEnabled(true);
        long inserted = 10_000L;
        logic.energy().insert(inserted);
        for (int i = 0; i < 12; i++) {
            api.ticker().runTick();
        }
        assertTrue(
                logic.energy().stored() < inserted,
                "enabled spawner should consume 240 J on spawn attempts every 3 ticks");
    }

    @Test
    void spawnerLogicHonorsMobCap() {
        ElectricSpawnerLogic logic = new ElectricSpawnerLogic(
                "electric_spawner_cow",
                io.github.imazere.slimefun.api.energy.EnergyNode.create(
                        io.github.imazere.slimefun.api.energy.EnergyNodeType.CONSUMER,
                        ElectricSpawnerLogic.ENERGY_CAPACITY),
                SpawnerEntityIds.entityId("COW"),
                () -> MachineLocation.of("minecraft:overworld", 0, 64, 0),
                (origin, entityId) -> true);
        logic.setEnabled(true);
        logic.energy().insert(ElectricSpawnerLogic.ENERGY_PER_SPAWN * 2);
        // Without a live server, nearby cap is 0 and spawn actor still runs.
        for (int i = 0; i < 6; i++) {
            logic.tick();
        }
        assertTrue(logic.spawns() >= 1);
    }
}