package io.github.imazere.gastronomicon.content;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.food.GastroFoodWiring;
import io.github.imazere.gastronomicon.guide.GastroGuide;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.items.UpstreamGastronomicon;
import io.github.imazere.gastronomicon.machines.MachineBehaviors;
import io.github.imazere.gastronomicon.machines.MultiStoveTemperatureStore;
import io.github.imazere.gastronomicon.machines.MultiStoveToolRequirements;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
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
        assertTrue(api.items().contains(RemainingDishes.VANILLA_ICE_CREAM));
        assertTrue(api.items().contains(Machines.LARGE_FERMENTER));
        assertTrue(api.guide().researches().get(GastroGuide.RESEARCH_CHEFS_HAT).isPresent());
        assertEquals(GastroContent.catalogItemCount(api) + api.catalog().size(), api.items().size());
        assertTrue(behaviors.behaviors().size() >= 15);
        assertTrue(api.machineDefinitions().isRegistered(Machines.ELECTRIC_STOVE));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FERMENTER));
        assertTrue(api.machineDefinitions().isRegistered(Machines.GRAIN_MILL));
        assertTrue(api.machineDefinitions().isRegistered(Machines.ELECTRIC_KITCHEN));
        assertTrue(api.machineDefinitions().isRegistered(Machines.CULINARY_WORKBENCH));
        assertTrue(api.machineDefinitions().isRegistered(Machines.REFRIGERATOR));
        assertTrue(api.machineDefinitions().isRegistered(Machines.FISHING_NET));
        assertTrue(api.machineDefinitions().isRegistered(Machines.HUNTING_TRAP));
        assertTrue(api.machineDefinitions().isRegistered(Machines.CHEF_ANDROID));
        assertTrue(api.menus().hasPreset(Machines.ELECTRIC_STOVE));
        assertTrue(api.menus().hasPreset(Machines.CULINARY_WORKBENCH));
        assertTrue(api.guide().itemGroups().get(GastroGuide.GROUP_ROOT).isPresent());
        assertTrue(api.listeners().itemUseListenerCount() >= 1);
        assertTrue(api.listeners().blockInteractListenerCount() >= 1);
        assertEquals(UpstreamGastronomicon.FILLABLE_FEATURE_COUNT, UpstreamGastronomicon.UPSTREAM_REGISTERABLE_COUNT
                + UpstreamGastronomicon.RECIPE_TYPE_COUNT
                + UpstreamGastronomicon.RESEARCH_COUNT);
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
        assertTrue(api.foods().size() >= GastroFoodWiring.edibleIds().size());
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
        assertTrue(bridge.isBound(Crops.BARLEY_SEEDS));
        assertTrue(!bridge.get(Crops.BARLEY_SEEDS).orElseThrow().hasBlock());
    }

    @Test
    void grainMillCraftsFlourFromMenu() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("prototype", 2, 64, 0);
        var menu = api.menus().create(loc, Machines.GRAIN_MILL);
        menu.set(11, LogicalItemStack.ofSlimefun(Crops.BARLEY, 1));
        behaviors.grainMill().energy().insert(512);

        for (int i = 0; i < 20; i++) {
            api.ticker().runTick();
        }
        assertTrue(behaviors.grainMill().crafted() >= 1);
        assertEquals(Foods.BARLEY_FLOUR, menu.get(15).slimefunId().orElse(null));
    }

    @Test
    void culinaryWorkbenchCraftsDoughFromBarleyFlour() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("prototype", 0, 64, 0);
        var menu = api.menus().create(loc, Machines.CULINARY_WORKBENCH);
        menu.set(10, LogicalItemStack.ofSlimefun(Foods.BARLEY_FLOUR, 1));
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:potion", 1));
        for (int i = 0; i < 12; i++) {
            api.ticker().runTick();
        }
        assertTrue(behaviors.recipeMachine(Machines.CULINARY_WORKBENCH.path()).crafted() >= 1);
        assertEquals(Materials.DOUGH, menu.get(15).slimefunId().orElse(null));
    }

    @Test
    void multiStoveCraftsToastFromMenu() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("prototype", 1, 64, 0);
        var menu = api.menus().create(loc, Machines.MULTI_STOVE);
        MultiStoveTemperatureStore.cycle(loc);
        MultiStoveTemperatureStore.cycle(loc);
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:bread", 1));
        assertTrue(MenuProcessing.findRecipe(api.recipes(), Machines.MULTI_STOVE_TYPE, menu).isPresent());
        for (int i = 0; i < 20; i++) {
            api.ticker().runTick();
        }
        assertTrue(behaviors.multiStove().crafted() >= 1);
        assertEquals(Foods.TOAST, menu.get(15).slimefunId().orElse(null));
    }

    @Test
    void fishingNetProducesLootCycles() {
        SlimefunApi api = SlimefunApi.createDefault();
        MachineBehaviors behaviors = GastroContent.register(api, bridge());

        MachineLocation loc = MachineLocation.of("prototype", 12, 64, 0);
        api.menus().create(loc, Machines.FISHING_NET);
        behaviors.fishingNet().energy().insert(4096);
        for (int i = 0; i < 120; i++) {
            api.ticker().runTick();
        }
        assertTrue(behaviors.fishingNet().produced() >= 1);
    }

    @Test
    void friedEggNeedsFryingPanInToolSlot() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());
        MachineLocation loc = MachineLocation.of("prototype", 3, 64, 0);
        var menu = api.menus().create(loc, Machines.MULTI_STOVE);
        menu.set(11, LogicalItemStack.ofVanilla("minecraft:egg", 1));
        assertFalse(MultiStoveToolRequirements.hasRequiredTool(menu, Foods.FRIED_EGG));
        menu.set(MultiStoveToolRequirements.TOOL_SLOT, LogicalItemStack.ofSlimefun(Tools.FRYING_PAN, 1));
        assertTrue(MultiStoveToolRequirements.hasRequiredTool(menu, Foods.FRIED_EGG));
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
        assertTrue(api.recipes().recipes().stream().anyMatch(r -> r.type().equals(Machines.REFRIGERATOR_TYPE)
                && r.result().equals(RemainingDishes.VANILLA_ICE_CREAM)));
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Gastronomicon.MOD_ID,
                DeferredRegister.createItems(Gastronomicon.MOD_ID),
                DeferredRegister.createBlocks(Gastronomicon.MOD_ID));
    }
}