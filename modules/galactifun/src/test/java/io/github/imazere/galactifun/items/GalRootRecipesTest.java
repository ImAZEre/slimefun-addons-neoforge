package io.github.imazere.galactifun.items;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.content.GalactifunContent;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GalRootRecipesTest {
    @Test
    void aluminumCompositeSmelteryMatchesWithUpstreamIngredients() {
        SlimefunApi api = SlimefunApi.createDefault();
        GalactifunContent.register(api, bridge());
        IngredientCatalog catalog = api.catalog();
        List<LogicalItemStack> offered =
                List.of(
                        stack(catalog, "aluminum_ingot"),
                        stack(catalog, "magnesium_dust"),
                        stack(catalog, "zinc_dust"),
                        stack(catalog, "tin_dust"),
                        stack(catalog, "aluminum_dust"));

        assertTrue(
                RecipeMatcher.findShapeless(api.recipes().recipes(), RecipeType.SMELTERY, offered)
                        .filter(r -> r.result().equals(Materials.ALUMINUM_COMPOSITE))
                        .isPresent());
    }

    @Test
    void aluminumCompositeSheetCompressorMatchesNineComposites() {
        SlimefunApi api = SlimefunApi.createDefault();
        GalactifunContent.register(api, bridge());
        RecipeType compressor = new RecipeType("slimefun", "compressor");
        List<LogicalItemStack> offered = new java.util.ArrayList<>();
        for (int i = 0; i < 9; i++) {
            offered.add(LogicalItemStack.ofSlimefun(Materials.ALUMINUM_COMPOSITE, 1));
        }

        long sheetRecipes =
                api.recipes().recipes().stream()
                        .filter(r -> "galactifun:aluminum_composite_sheet".equals(r.result().toString()))
                        .count();
        org.junit.jupiter.api.Assertions.assertTrue(
                sheetRecipes >= 1, "expected sheet recipe, count=" + sheetRecipes);
        assertTrue(
                RecipeMatcher.findShapeless(api.recipes().recipes(), compressor, offered)
                        .filter(r -> r.result().equals(Materials.ALUMINUM_COMPOSITE_SHEET))
                        .isPresent());
    }

    @Test
    void goldFoilCompressorMatchesFourGoldBlocks() {
        SlimefunApi api = SlimefunApi.createDefault();
        GalactifunContent.register(api, bridge());
        IngredientCatalog catalog = api.catalog();
        RecipeType compressor = new RecipeType("slimefun", "compressor");
        LogicalItemStack block = stack(catalog, "gold_24k_block");
        List<LogicalItemStack> offered = List.of(block, block, block, block);

        assertTrue(
                RecipeMatcher.findShapeless(api.recipes().recipes(), compressor, offered)
                        .filter(r -> r.result().equals(Materials.GOLD_FOIL))
                        .isPresent());
    }

  @Test
  void redstoneCircuitPressUsesBlockAndSilicon() {
    SlimefunApi api = SlimefunApi.createDefault();
    GalactifunContent.register(api, bridge());
    IngredientCatalog catalog = api.catalog();
    List<LogicalItemStack> offered =
        List.of(
            LogicalItemStack.ofVanilla("minecraft:redstone_block", 1),
            stack(catalog, "silicon"));

    assertTrue(
        RecipeMatcher.findShapeless(api.recipes().recipes(), Machines.CIRCUIT_PRESS_TYPE, offered)
            .filter(r -> r.result().equals(Materials.REDSTONE_CIRCUIT))
            .isPresent());
  }

    private static LogicalItemStack stack(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return LogicalItemStack.of(id, id.toString(), 1);
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Galactifun.MOD_ID,
                DeferredRegister.createItems(Galactifun.MOD_ID),
                DeferredRegister.createBlocks(Galactifun.MOD_ID));
    }
}