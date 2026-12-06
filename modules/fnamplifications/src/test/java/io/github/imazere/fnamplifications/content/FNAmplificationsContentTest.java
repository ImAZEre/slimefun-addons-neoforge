package io.github.imazere.fnamplifications.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.guide.FNAmplificationsGuide;
import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.Materials;
import io.github.imazere.fnamplifications.machines.ElectricConsumerLogic;
import io.github.imazere.fnamplifications.machines.GeneratorLogic;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;

class FNAmplificationsContentTest {
    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FNAmplifications.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FNAmplifications.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FNAmplifications.MOD_ID, items, blocks);

        MachineBehaviors behaviors = FNAmplificationsContent.register(api, bridge);

        assertTrue(api.items().contains(UpstreamFnMaterials.FN_ASSEMBLY_STATION));
        assertTrue(api.items().contains(UpstreamFnMaterials.FN_METAL_SCRAPS));
        assertTrue(api.items().contains(UpstreamFnResidual.FN_STAFF_TP));
        assertTrue(api.items().contains(UpstreamFnResidual.FMG_GENERATOR_DIRT));
        assertTrue(api.items().contains(UpstreamFnResidual.FN_POWER_XPANSION_POWER_R12));
        assertTrue(api.items().contains(Materials.SCRAP));
        assertTrue(api.items().contains(Machines.SCRAP_RECYCLER));
        assertEquals(202 + api.catalog().size(), api.items().size());
        assertEquals(202, bridge.size());
        assertTrue(api.recipes().size() >= 202);
        assertEquals(31, api.ticker().size());
        assertEquals(31, api.energy().nodeCount());
        assertEquals(22, behaviors.consumerCount());
        assertEquals(9, behaviors.generatorCount());

        assertTrue(api.machineDefinitions().isRegistered(Machines.SCRAP_RECYCLER));
        assertTrue(api.menus().hasPreset(Machines.SCRAP_RECYCLER));
        assertTrue(api.guide().itemGroups().get(FNAmplificationsGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void consumerCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FNAmplificationsContent.register(
                api,
                new MinecraftItemBridge(
                        FNAmplifications.MOD_ID,
                        DeferredRegister.createItems(FNAmplifications.MOD_ID),
                        DeferredRegister.createBlocks(FNAmplifications.MOD_ID)));

        ElectricConsumerLogic logic = behaviors.consumer("scrap_recycler");
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }

    @Test
    void generatorProducesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FNAmplificationsContent.register(
                api,
                new MinecraftItemBridge(
                        FNAmplifications.MOD_ID,
                        DeferredRegister.createItems(FNAmplifications.MOD_ID),
                        DeferredRegister.createBlocks(FNAmplifications.MOD_ID)));

        GeneratorLogic gen = behaviors.generator("fal_generator");
        long before = gen.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(gen.energy().stored() > before);
    }
}
