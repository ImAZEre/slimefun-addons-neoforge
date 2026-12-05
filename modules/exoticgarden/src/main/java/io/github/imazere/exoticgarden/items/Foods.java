package io.github.imazere.exoticgarden.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice ExoticGarden misc ingredients, juices, and simple foods.
 *
 * <p>Hunger / potion effects are not wired yet (no food-component bridge). Recipes are logical
 * stubs registered into {@link RecipeRegistry}.
 */
public final class Foods {
    public static final RecipeType HARVEST_BUSH =
            new RecipeType(ExoticGarden.MOD_ID, "harvest_bush");
    public static final RecipeType BREAKING_GRASS =
            new RecipeType(ExoticGarden.MOD_ID, "breaking_grass");
    public static final RecipeType JUICER =
            new RecipeType(ExoticGarden.MOD_ID, "juicer");

    public static final SlimefunItemId ICE_CUBE = id("ice_cube");
    public static final SlimefunItemId GRAPE_JUICE = id("grape_juice");
    public static final SlimefunItemId BLUEBERRY_JUICE = id("blueberry_juice");
    public static final SlimefunItemId STRAWBERRY_JUICE = id("strawberry_juice");
    public static final SlimefunItemId GRAPE_SMOOTHIE = id("grape_smoothie");
    public static final SlimefunItemId TOMATO_SOUP = id("tomato_soup");
    public static final SlimefunItemId STRAWBERRY_SALAD = id("strawberry_salad");

    private Foods() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(HARVEST_BUSH);
        recipes.registerType(BREAKING_GRASS);
        recipes.registerType(JUICER);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ICE_CUBE, "Ice Cube"));
        bridge.registerBoundItem(items, item(GRAPE_JUICE, "Grape Juice"));
        bridge.registerBoundItem(items, item(BLUEBERRY_JUICE, "Blueberry Juice"));
        bridge.registerBoundItem(items, item(STRAWBERRY_JUICE, "Strawberry Juice"));
        bridge.registerBoundItem(items, item(GRAPE_SMOOTHIE, "Grape Smoothie"));
        bridge.registerBoundItem(items, item(TOMATO_SOUP, "Tomato Soup"));
        bridge.registerBoundItem(items, item(STRAWBERRY_SALAD, "Strawberry Salad"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Ice cube: upstream GRIND_STONE from vanilla ice — empty inputs until stack matching exists
        recipes.register(new SlimefunRecipe(ICE_CUBE, RecipeType.GRIND_STONE, Collections.emptyList()));

        recipes.register(new SlimefunRecipe(GRAPE_JUICE, JUICER, List.of(Plants.GRAPE)));
        recipes.register(new SlimefunRecipe(BLUEBERRY_JUICE, JUICER, List.of(Plants.BLUEBERRY)));
        recipes.register(new SlimefunRecipe(STRAWBERRY_JUICE, JUICER, List.of(Plants.STRAWBERRY)));

        recipes.register(new SlimefunRecipe(
                GRAPE_SMOOTHIE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(GRAPE_JUICE, ICE_CUBE)));

        recipes.register(new SlimefunRecipe(
                TOMATO_SOUP,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Plants.TOMATO)));

        recipes.register(new SlimefunRecipe(
                STRAWBERRY_SALAD,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Plants.STRAWBERRY, Plants.LETTUCE, Plants.TOMATO)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExoticGarden.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
