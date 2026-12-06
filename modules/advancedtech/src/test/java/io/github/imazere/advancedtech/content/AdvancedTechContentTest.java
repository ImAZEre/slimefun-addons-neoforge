package io.github.imazere.advancedtech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.guide.AdvancedTechGuide;
import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.advancedtech.items.Materials;
import io.github.imazere.advancedtech.machines.ElectricConsumerLogic;
import io.github.imazere.advancedtech.machines.GeneratorLogic;
import io.github.imazere.advancedtech.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;

class AdvancedTechContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(AdvancedTech.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(AdvancedTech.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(AdvancedTech.MOD_ID, items, blocks);

        MachineBehaviors behaviors = AdvancedTechContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamBaseItems.ADVANCED_SOLAR_GEN));
        assertTrue(api.items().contains(UpstreamBaseItems.COMMAND_HUB));
        assertTrue(api.items().contains(Materials.ADVANCED_CIRCUIT));
        assertTrue(api.items().contains(Machines.ADVANCED_ASSEMBLER));
        assertEquals(16 + api.catalog().size(), api.items().size());
        assertEquals(16, bridge.size());
        assertTrue(api.recipes().size() >= 16);
        assertEquals(3, api.ticker().size());
        assertEquals(3, api.energy().nodeCount());
        assertEquals(2, behaviors.consumerCount());
        assertEquals(1, behaviors.generatorCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.ADVANCED_ASSEMBLER));
        assertTrue(api.menus().hasPreset(Machines.ADVANCED_ASSEMBLER));
        assertTrue(api.guide().itemGroups().get(AdvancedTechGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = AdvancedTechContent.register(
                api,
                new MinecraftItemBridge(
                        AdvancedTech.MOD_ID,
                        DeferredRegister.createItems(AdvancedTech.MOD_ID),
                        DeferredRegister.createBlocks(AdvancedTech.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("advanced_assembler");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }

    @Test
    void generatorProducesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = AdvancedTechContent.register(
                api,
                new MinecraftItemBridge(
                        AdvancedTech.MOD_ID,
                        DeferredRegister.createItems(AdvancedTech.MOD_ID),
                        DeferredRegister.createBlocks(AdvancedTech.MOD_ID)));

        GeneratorLogic gen = behaviors.generator("quantum_generator");
        long before = gen.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(gen.energy().stored() > before);
    }
}
