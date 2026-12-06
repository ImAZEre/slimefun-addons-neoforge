package io.github.imazere.gastronomicon.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.guide.GastroGuide;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.machines.ElectricKitchenLogic;
import io.github.imazere.gastronomicon.machines.ElectricStoveLogic;
import io.github.imazere.gastronomicon.machines.FermenterLogic;
import io.github.imazere.gastronomicon.machines.GrainMillLogic;
import io.github.imazere.gastronomicon.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GastroContentTest {
    @Test
    void registersDeepenCatalog() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);

        MachineBehaviors behaviors = GastroContent.register(api, bridge);

        assertTrue(api.items().contains(Crops.ASPARAGUS));
        assertTrue(api.items().contains(Tools.BAKING_TRAY));
        assertTrue(api.items().contains(Foods.GREEK_SALAD));
        assertTrue(api.items().contains(Machines.GRAIN_MILL));
        assertTrue(api.items().contains(Materials.FLOUR));
        assertTrue(api.items().contains(io.github.imazere.gastronomicon.items.RemainingDishes.VANILLA_ICE_CREAM));
        assertTrue(api.items().contains(Machines.LARGE_FERMENTER));
        assertTrue(api.guide().researches().get(GastroGuide.RESEARCH_CHEFS_HAT).isPresent());
        assertEquals(GastroContent.CATALOG_ITEM_COUNT + api.catalog().size(), api.items().size());
        assertEquals(4, api.ticker().size());
        assertEquals(4, behaviors.behaviors().size());

        assertTrue(api.machineDefinitions().isRegistered(Machines.ELECTRIC_STOVE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FERMENTER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.GRAIN_MILL));
        assertTrue(api.machineDefinitions().isRegistered(Machines.ELECTRIC_KITCHEN));
        assertEquals(4, api.machineDefinitions().size());
        assertTrue(api.menus().hasPreset(Machines.ELECTRIC_STOVE));
        assertTrue(api.menus().hasPreset(Machines.CULINARY_WORKBENCH));
        assertTrue(api.guide().itemGroups().get(GastroGuide.GROUP_ROOT).isPresent());
        assertTrue(api.guide().researches().get(GastroGuide.RESEARCH_KITCHEN).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
    }

    @Test
    void menusAndListenersWireThroughCoreApi() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertNotNull(api.menus().create(loc, Machines.GRAIN_MILL));
        assertEquals(1, api.menus().liveMenuCount());

        UUID player = UUID.fromString("00000000-0000-0000-0000-000000000042");
        ItemUseContext use = ItemUseContext.inAir(Tools.CHEFS_HAT, player, "tester", true);
        assertTrue(!api.listeners().dispatchItemUse(use));
        api.guide()
                .progress()
                .of(player)
                .tryUnlock(api.guide().researches().get(GastroGuide.RESEARCH_BASICS).orElseThrow(), 10);
        assertTrue(api.listeners().dispatchItemUse(use));
        assertTrue(api.foods().size() >= 20);
        assertTrue(api.worldgen().plantCount() >= 10);
    }

    @Test
    void worldgenPlantBlocksAreBoundBlocks() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);

        assertEquals(Crops.WORLDGEN_PLANT_BLOCKS.size(), api.worldgen().plantCount());
        for (var crop : Crops.WORLDGEN_PLANT_BLOCKS) {
            assertTrue(bridge.get(crop).orElseThrow().hasBlock(), "plantBlock must be BoundBlock: " + crop);
            assertEquals(crop, api.worldgen().getPlant(crop).orElseThrow().plantBlockId());
        }
        // Seeds stay BoundItem-only (not plant-placed).
        assertTrue(bridge.isBound(Crops.BARLEY_SEEDS));
        assertTrue(!bridge.get(Crops.BARLEY_SEEDS).orElseThrow().hasBlock());
    }

    @Test
    void grainMillAndElectricKitchenConsumers() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());

        GrainMillLogic mill = behaviors.grainMill();
        mill.energy().insert(GrainMillLogic.ENERGY_PER_TICK * GrainMillLogic.TICKS_PER_BATCH);
        for (int i = 0; i < GrainMillLogic.TICKS_PER_BATCH; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, mill.batchesMilled());

        ElectricKitchenLogic kitchen = behaviors.electricKitchen();
        kitchen.energy().insert(ElectricKitchenLogic.ENERGY_PER_TICK * ElectricKitchenLogic.TICKS_PER_CRAFT);
        for (int i = 0; i < ElectricKitchenLogic.TICKS_PER_CRAFT; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, kitchen.craftCycles());
    }

    @Test
    void electricStoveRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());

        ElectricStoveLogic logic = behaviors.electricStove();
        logic.energy().insert(ElectricStoveLogic.ENERGY_PER_TICK * ElectricStoveLogic.TICKS_PER_COOK);
        for (int i = 0; i < ElectricStoveLogic.TICKS_PER_COOK; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, logic.cookCycles());
    }

    @Test
    void fermenterRequiresEnergyAndProduces() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());

        FermenterLogic logic = behaviors.fermenter();
        logic.energy().insert(FermenterLogic.ENERGY_PER_TICK * FermenterLogic.TICKS_PER_BATCH);
        for (int i = 0; i < FermenterLogic.TICKS_PER_BATCH; i++) {
            api.ticker().runTick();
        }
        assertEquals(1, logic.batchesProduced());
    }


    @Test
    void dishRecipesHaveIngredients() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());
        var pbj = api.recipes().recipes().stream()
                .filter(r -> r.result().equals(Foods.PBJ_SANDWICH))
                .findFirst()
                .orElseThrow();
        assertTrue(pbj.ingredients().size() >= 2);
        var greek = api.recipes().recipes().stream()
                .filter(r -> r.result().equals(Foods.GREEK_SALAD))
                .findFirst()
                .orElseThrow();
        assertTrue(greek.ingredients().size() >= 2);
        assertTrue(api.guide().researches().get(GastroGuide.RESEARCH_DISHES).isPresent());
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Gastronomicon.MOD_ID,
                DeferredRegister.createItems(Gastronomicon.MOD_ID),
                DeferredRegister.createBlocks(Gastronomicon.MOD_ID));
    }
}
