package io.github.imazere.transcendence.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.transcendence.TranscEndence;
import io.github.imazere.transcendence.guide.TranscEndenceGuide;
import io.github.imazere.transcendence.items.Machines;
import io.github.imazere.transcendence.items.Materials;
import io.github.imazere.transcendence.machines.ElectricConsumerLogic;
import io.github.imazere.transcendence.machines.GeneratorLogic;
import io.github.imazere.transcendence.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.transcendence.items.UpstreamEndence;

class TranscEndenceContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(TranscEndence.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(TranscEndence.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(TranscEndence.MOD_ID, items, blocks);

        MachineBehaviors behaviors = TranscEndenceContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamEndence.STABLEINGOT));
        assertTrue(api.items().contains(UpstreamEndence.QUIRP_UP));
        assertTrue(api.items().contains(Materials.END_FRAGMENT));
        assertTrue(api.items().contains(Machines.VOID_COLLECTOR));
        assertEquals(42 + api.catalog().size(), api.items().size());
        assertEquals(42, bridge.size());
        assertTrue(api.recipes().size() >= 42);
        assertEquals(10, api.ticker().size());
        assertEquals(10, api.energy().nodeCount());
        assertEquals(9, behaviors.consumerCount());
        assertEquals(1, behaviors.generatorCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.VOID_COLLECTOR));
        assertTrue(api.menus().hasPreset(Machines.VOID_COLLECTOR));
        assertTrue(api.guide().itemGroups().get(TranscEndenceGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = TranscEndenceContent.register(
                api,
                new MinecraftItemBridge(
                        TranscEndence.MOD_ID,
                        DeferredRegister.createItems(TranscEndence.MOD_ID),
                        DeferredRegister.createBlocks(TranscEndence.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("void_collector");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }

    @Test
    void generatorProducesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = TranscEndenceContent.register(
                api,
                new MinecraftItemBridge(
                        TranscEndence.MOD_ID,
                        DeferredRegister.createItems(TranscEndence.MOD_ID),
                        DeferredRegister.createBlocks(TranscEndence.MOD_ID)));

        GeneratorLogic gen = behaviors.generator("horizon_generator");
        long before = gen.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(gen.energy().stored() > before);
    }
}
