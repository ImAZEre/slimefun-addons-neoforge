package io.github.imazere.simpleutils.items;

import java.util.List;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream SimpleUtils items from
 * https://github.com/Riley31415/SimpleUtils Items.java.
 */
public final class UpstreamUtils {
    public static final int ITEM_COUNT = 4;

    public static final SlimefunItemId SIMPLE_WRENCH = id("simple_wrench");
    public static final SlimefunItemId SIMPLE_SIEVE = id("simple_sieve");
    public static final SlimefunItemId SIMPLE_ELEVATOR = id("simple_elevator");
    public static final SlimefunItemId SIMPLE_WORKBENCH = id("simple_workbench");

    private UpstreamUtils() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(SIMPLE_WRENCH, "Simple Wrench"));
        bridge.registerBoundBlock(items, new SlimefunItem(SIMPLE_SIEVE, "Simple Sieve"));
        bridge.registerBoundBlock(items, new SlimefunItem(SIMPLE_ELEVATOR, "Simple Elevator"));
        bridge.registerBoundBlock(items, new SlimefunItem(SIMPLE_WORKBENCH, "Simple Workbench"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId aluminum = catalogId(catalog, "aluminum_ingot");
        SlimefunItemId silver = catalogId(catalog, "silver_ingot");

        recipes.register(new SlimefunRecipe(
                SIMPLE_WRENCH,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(aluminum, silver, aluminum)));
        recipes.register(SlimefunRecipe.ofIngredients(
                SIMPLE_SIEVE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        RecipeIngredient.ofVanilla("minecraft:oak_trapdoor"),
                        RecipeIngredient.ofVanilla("minecraft:composter"))));
        recipes.register(SlimefunRecipe.ofIngredients(
                SIMPLE_ELEVATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        RecipeIngredient.ofVanilla("minecraft:quartz_block"),
                        RecipeIngredient.ofVanilla("minecraft:ender_pearl"))));
        recipes.register(SlimefunRecipe.ofIngredients(
                SIMPLE_WORKBENCH,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(RecipeIngredient.ofVanilla("minecraft:crafting_table"))));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SimpleUtils.MOD_ID, path);
    }
}
