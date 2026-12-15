package io.github.imazere.geneticchickengineering.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.geneticchickengineering.GeneticChickengineering;
import io.github.imazere.geneticchickengineering.guide.GeneticChickengineeringGuide;
import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.geneticchickengineering.items.Materials;
import io.github.imazere.geneticchickengineering.machines.ElectricConsumerLogic;
import io.github.imazere.geneticchickengineering.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;

class GeneticChickengineeringContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(GeneticChickengineering.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(GeneticChickengineering.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(GeneticChickengineering.MOD_ID, items, blocks);

        MachineBehaviors behaviors = GeneticChickengineeringContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamGce.GROWTH_CHAMBER));
        assertTrue(api.items().contains(UpstreamGce.CHICKEN_NET));
        assertTrue(api.items().contains(Materials.CHICKEN_GENE));
        assertTrue(api.items().contains(Machines.GENE_SEQUENCER));
        assertEquals(19 + api.catalog().size(), api.items().size());
        assertEquals(19, bridge.size());
        assertTrue(api.recipes().size() >= 19);
        assertEquals(10, api.ticker().size());
        assertEquals(10, api.energy().nodeCount());
        assertEquals(10, behaviors.consumerCount());
        assertEquals(0, behaviors.generatorCount());
        assertTrue(api.machineDefinitions().isRegistered(Machines.GENE_SEQUENCER));
        assertTrue(api.menus().hasPreset(Machines.GENE_SEQUENCER));
        assertTrue(api.guide().itemGroups().get(GeneticChickengineeringGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);

    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GeneticChickengineeringContent.register(
                api,
                new MinecraftItemBridge(
                        GeneticChickengineering.MOD_ID,
                        DeferredRegister.createItems(GeneticChickengineering.MOD_ID),
                        DeferredRegister.createBlocks(GeneticChickengineering.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.demoConsumer("gene_sequencer");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }
}
