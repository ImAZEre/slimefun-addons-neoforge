package io.github.imazere.supreme.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.machines.CoreForgeLogic;
import io.github.imazere.supreme.machines.ElectricConsumerLogic;
import io.github.imazere.supreme.machines.GeneratorLogic;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.supreme.machines.SupremeSmelteryLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class SupremeContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Supreme.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Supreme.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Supreme.MOD_ID, items, blocks);

        MachineBehaviors behaviors = SupremeContent.register(api, bridge);

        assertTrue(api.items().contains(Materials.TITANIUM_ALLOY));
        assertTrue(api.items().contains(Materials.REFINED_CORE));
        assertTrue(api.items().contains(Materials.ALLOY_TITANIUM));
        assertTrue(api.items().contains(Materials.THORNIUM_INGOT));
        assertTrue(api.items().contains(Machines.CORE_FORGE));
        assertTrue(api.items().contains(Machines.COAL_QUARRY));
        assertTrue(api.items().contains(Machines.AQUA_GENERATOR));
        assertEquals(139, api.items().size());
        assertEquals(139, bridge.size());
        assertTrue(api.recipes().size() >= 139);
        assertEquals(14, api.ticker().size());
        assertEquals(14, api.energy().nodeCount());
        assertEquals(8, behaviors.consumerCount());
        assertEquals(4, behaviors.generatorCount());
    }

    @Test
    void coreForgeRequiresEnergyAndProduces() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = SupremeContent.register(
                api,
                new MinecraftItemBridge(
                        Supreme.MOD_ID,
                        DeferredRegister.createItems(Supreme.MOD_ID),
                        DeferredRegister.createBlocks(Supreme.MOD_ID)));

        CoreForgeLogic logic = behaviors.coreForge();
        long needed = CoreForgeLogic.ENERGY_PER_TICK * CoreForgeLogic.TICKS_PER_CORE;
        logic.energy().insert(needed);
        for (int i = 0; i < CoreForgeLogic.TICKS_PER_CORE; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertEquals(1, logic.coresRefined());
    }

    @Test
    void quarryConsumerAndAquaGeneratorTick() {
        SlimefunApi api = createApi();
        MachineBehaviors behaviors = SupremeContent.register(
                api,
                new MinecraftItemBridge(
                        Supreme.MOD_ID,
                        DeferredRegister.createItems(Supreme.MOD_ID),
                        DeferredRegister.createBlocks(Supreme.MOD_ID)));

        ElectricConsumerLogic quarry = behaviors.consumer("coal_quarry");
        quarry.energy().insert(160L * 40);
        for (int i = 0; i < 40; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }
        assertEquals(1, quarry.cycles());

        GeneratorLogic aqua = behaviors.generator("aqua_generator");
        long before = aqua.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(aqua.energy().stored() > before);
    }

    private static SlimefunApi createApi() {
        return SlimefunApi.createDefault();
    }
}
