package io.github.imazere.betternucleargenerator.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.betternucleargenerator.guide.BetterNuclearGeneratorGuide;
import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.betternucleargenerator.items.Materials;
import io.github.imazere.betternucleargenerator.machines.ElectricConsumerLogic;
import io.github.imazere.betternucleargenerator.machines.GeneratorLogic;
import io.github.imazere.betternucleargenerator.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;

class BetterNuclearGeneratorContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(BetterNuclearGenerator.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(BetterNuclearGenerator.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(BetterNuclearGenerator.MOD_ID, items, blocks);

        MachineBehaviors behaviors = BetterNuclearGeneratorContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamReactor.REACTOR_CORE));
        assertTrue(api.items().contains(UpstreamReactor.BORIUM));
        assertTrue(api.items().contains(Materials.URANIUM_PELLET));
        assertTrue(api.items().contains(Machines.NUCLEAR_REACTOR));
        assertEquals(21 + api.catalog().size(), api.items().size());
        assertEquals(21, bridge.size());
        assertTrue(api.recipes().size() >= 21);
        assertEquals(5, api.ticker().size());
        assertEquals(5, api.energy().nodeCount());
        assertEquals(3, behaviors.consumerCount());
        assertEquals(2, behaviors.generatorCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.NUCLEAR_REACTOR));
        assertTrue(api.menus().hasPreset(Machines.NUCLEAR_REACTOR));
        assertTrue(api.multiblocks().isRegistered(Machines.NUCLEAR_REACTOR));
        assertTrue(api.guide().itemGroups().get(BetterNuclearGeneratorGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = BetterNuclearGeneratorContent.register(
                api,
                new MinecraftItemBridge(
                        BetterNuclearGenerator.MOD_ID,
                        DeferredRegister.createItems(BetterNuclearGenerator.MOD_ID),
                        DeferredRegister.createBlocks(BetterNuclearGenerator.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("fuel_enricher");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }

    @Test
    void generatorProducesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = BetterNuclearGeneratorContent.register(
                api,
                new MinecraftItemBridge(
                        BetterNuclearGenerator.MOD_ID,
                        DeferredRegister.createItems(BetterNuclearGenerator.MOD_ID),
                        DeferredRegister.createBlocks(BetterNuclearGenerator.MOD_ID)));

        GeneratorLogic gen = behaviors.generator("nuclear_reactor");
        long before = gen.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(gen.energy().stored() > before);
    }
}
