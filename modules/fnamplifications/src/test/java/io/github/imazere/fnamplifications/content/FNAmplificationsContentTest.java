package io.github.imazere.fnamplifications.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.guide.FNAmplificationsGuide;
import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.Materials;
import io.github.imazere.fnamplifications.items.UpstreamFnCatalog;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.machines.FnMenuMachineLogic;
import io.github.imazere.fnamplifications.machines.FnMaterialGeneratorLogic;
import io.github.imazere.fnamplifications.machines.GeneratorLogic;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.fnamplifications.tools.FnToolBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.ProcessingConsumerLogic;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class FNAmplificationsContentTest {
    private static final int TOTAL_BINDINGS = UpstreamFnCatalog.ITEM_COUNT + UpstreamFnCatalog.PORT_ONLY_COUNT;

    @Test
    void registersMaterialsMachinesAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(FNAmplifications.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(FNAmplifications.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(FNAmplifications.MOD_ID, items, blocks);

        MachineBehaviors behaviors = FNAmplificationsContent.register(api, bridge);

        assertEquals(194, UpstreamFnCatalog.ITEM_COUNT);
        assertTrue(api.items().contains(UpstreamFnMaterials.FN_ASSEMBLY_STATION));
        assertTrue(api.items().contains(UpstreamFnResidual.FN_STAFF_TP));
        assertTrue(api.items().contains(UpstreamFnResidual.FMG_GENERATOR_DIRT));
        assertEquals(TOTAL_BINDINGS + api.catalog().size(), api.items().size());
        assertEquals(TOTAL_BINDINGS, bridge.size());
        assertTrue(api.recipes().size() >= TOTAL_BINDINGS);
        assertTrue(api.ticker().size() >= 60);
        assertEquals(api.ticker().size(), api.energy().nodeCount());
        assertEquals(api.ticker().size(), behaviors.behaviors().size());
        assertTrue(behaviors.menuMachineCount() >= 21);
        assertNotNull(behaviors.menuMachine(UpstreamFnDeepen.FN_GEM_UPGRADER.path()));
        assertNotNull(behaviors.menuMachine(UpstreamFnDeepen.FN_GEM_DOWNGRADER.path()));
        assertTrue(behaviors.processorCount() >= 4);
        assertTrue(behaviors.generatorCount() >= 21);
        assertTrue(behaviors.materialGeneratorCount() >= 21);

        assertNotNull(behaviors.processor(Machines.SCRAP_RECYCLER.path()));
        assertNotNull(behaviors.menuMachine(UpstreamFnDeepen.FN_FAL_COMPRESSOR_1.path()));
        assertNotNull(behaviors.materialGenerator(UpstreamFnResidual.FMG_GENERATOR_DIRT.path()));

        assertTrue(api.machineDefinitions().isRegistered(Machines.SCRAP_RECYCLER));
        assertTrue(api.menus().hasPreset(UpstreamFnMaterials.FN_ASSEMBLY_STATION));
        assertTrue(api.guide().itemGroups().get(FNAmplificationsGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
    }

    @Test
    void processorCompletesCycleWithEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FNAmplificationsContent.register(api, bridge());

        ProcessingConsumerLogic logic = behaviors.processor(Machines.SCRAP_RECYCLER.path());
        logic.energy().insert(10_000L);
        for (int i = 0; i < 40; i++) {
            api.ticker().runTick();
        }
        assertTrue(logic.cycles() >= 1);
    }

    @Test
    void generatorProducesEnergy() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FNAmplificationsContent.register(api, bridge());

        GeneratorLogic gen = behaviors.generator("fal_generator");
        long before = gen.energy().stored();
        assertTrue(api.ticker().runTick() >= 1);
        assertTrue(gen.energy().stored() > before);
    }

    @Test
    void menuMachineAndToolsFireWithEnergyAndUse() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = FNAmplificationsContent.register(api, bridge());

        FnMenuMachineLogic compressor = behaviors.menuMachine(UpstreamFnDeepen.FN_FAL_COMPRESSOR_1.path());
        compressor.energy().insert(20_000L);
        FnMaterialGeneratorLogic dirtGen = behaviors.materialGenerator(UpstreamFnResidual.FMG_GENERATOR_DIRT.path());
        dirtGen.energy().insert(20_000L);
        for (int i = 0; i < 50; i++) {
            api.ticker().runTick();
        }
        assertTrue(compressor.cycles() >= 1);
        assertTrue(dirtGen.cycles() >= 1);

        UUID player = UUID.randomUUID();
        assertFalse(api.listeners()
                .dispatchItemUse(ItemUseContext.inAir(
                        UpstreamFnResidual.FN_STAFF_TP, player, "tester", true)));
        assertTrue(api.listeners()
                .dispatchItemUse(ItemUseContext.inAir(
                        UpstreamFnDeepen.FN_GEM_LIFESTEAL, player, "tester", true)));
        assertTrue(FnToolBehaviors.GEM_USES.get() >= 1);
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                FNAmplifications.MOD_ID,
                DeferredRegister.createItems(FNAmplifications.MOD_ID),
                DeferredRegister.createBlocks(FNAmplifications.MOD_ID));
    }
}