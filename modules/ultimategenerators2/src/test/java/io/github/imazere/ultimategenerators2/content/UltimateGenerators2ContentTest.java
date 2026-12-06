package io.github.imazere.ultimategenerators2.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.ultimategenerators2.UltimateGenerators2;
import io.github.imazere.ultimategenerators2.guide.UltimateGenerators2Guide;
import io.github.imazere.ultimategenerators2.items.Machines;
import io.github.imazere.ultimategenerators2.items.Materials;
import io.github.imazere.ultimategenerators2.machines.GeneratorLogic;
import io.github.imazere.ultimategenerators2.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.ultimategenerators2.items.UpstreamUg2;

class UltimateGenerators2ContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(UltimateGenerators2.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(UltimateGenerators2.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(UltimateGenerators2.MOD_ID, items, blocks);

        MachineBehaviors behaviors = UltimateGenerators2Content.register(api, bridge);

        assertTrue(api.items().contains(UpstreamUg2.ENDLESS_GENERATOR));
        assertTrue(api.items().contains(UpstreamUg2.DIESEL_GENERATOR));
        assertTrue(api.items().contains(Materials.GENERATOR_CORE));
        assertTrue(api.items().contains(Machines.BIO_GENERATOR));
        assertEquals(25 + api.catalog().size(), api.items().size());
        assertEquals(25, bridge.size());
        assertTrue(api.recipes().size() >= 25);
        assertEquals(13, api.ticker().size());
        assertEquals(13, api.energy().nodeCount());
        assertEquals(3, behaviors.consumerCount());
        assertEquals(10, behaviors.generatorCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.BIO_GENERATOR));
        assertTrue(api.menus().hasPreset(Machines.BIO_GENERATOR));
        assertTrue(api.guide().itemGroups().get(UltimateGenerators2Guide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void generatorProducesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = UltimateGenerators2Content.register(
                api,
                new MinecraftItemBridge(
                        UltimateGenerators2.MOD_ID,
                        DeferredRegister.createItems(UltimateGenerators2.MOD_ID),
                        DeferredRegister.createBlocks(UltimateGenerators2.MOD_ID)));

        GeneratorLogic gen = behaviors.generator("bio_generator");
        long before = gen.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(gen.energy().stored() > before);
    }
}
