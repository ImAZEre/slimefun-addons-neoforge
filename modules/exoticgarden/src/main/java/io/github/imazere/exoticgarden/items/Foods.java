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
 * ExoticGarden misc ingredients, juices, and simple foods (first slice + deepen).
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
    public static final SlimefunItemId RASPBERRY_JUICE = id("raspberry_juice");
    public static final SlimefunItemId BLACKBERRY_JUICE = id("blackberry_juice");
    public static final SlimefunItemId CRANBERRY_JUICE = id("cranberry_juice");
    public static final SlimefunItemId ELDERBERRY_JUICE = id("elderberry_juice");
    public static final SlimefunItemId PINEAPPLE_JUICE = id("pineapple_juice");
    public static final SlimefunItemId ICED_TEA = id("iced_tea");
    public static final SlimefunItemId JELLY_SANDWICH = id("jelly_sandwich");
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
        bridge.registerBoundItem(items, item(RASPBERRY_JUICE, "Raspberry Juice"));
        bridge.registerBoundItem(items, item(BLACKBERRY_JUICE, "Blackberry Juice"));
        bridge.registerBoundItem(items, item(CRANBERRY_JUICE, "Cranberry Juice"));
        bridge.registerBoundItem(items, item(ELDERBERRY_JUICE, "Elderberry Juice"));
        bridge.registerBoundItem(items, item(PINEAPPLE_JUICE, "Pineapple Juice"));
        bridge.registerBoundItem(items, item(ICED_TEA, "Iced Tea"));
        bridge.registerBoundItem(items, item(JELLY_SANDWICH, "Jelly Sandwich"));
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
        recipes.register(new SlimefunRecipe(RASPBERRY_JUICE, JUICER, List.of(Plants.RASPBERRY)));
        recipes.register(new SlimefunRecipe(BLACKBERRY_JUICE, JUICER, List.of(Plants.BLACKBERRY)));
        recipes.register(new SlimefunRecipe(CRANBERRY_JUICE, JUICER, List.of(Plants.CRANBERRY)));
        recipes.register(new SlimefunRecipe(ELDERBERRY_JUICE, JUICER, List.of(Plants.ELDERBERRY)));
        recipes.register(new SlimefunRecipe(PINEAPPLE_JUICE, JUICER, List.of(Plants.PINEAPPLE)));

        recipes.register(new SlimefunRecipe(
                GRAPE_SMOOTHIE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(GRAPE_JUICE, ICE_CUBE)));

        recipes.register(new SlimefunRecipe(
                ICED_TEA,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Plants.TEA_LEAF, ICE_CUBE)));

        // Jelly sandwich stub — full kitchen recipe chain is TODO
        recipes.register(new SlimefunRecipe(
                JELLY_SANDWICH,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(GRAPE_JUICE)));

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
