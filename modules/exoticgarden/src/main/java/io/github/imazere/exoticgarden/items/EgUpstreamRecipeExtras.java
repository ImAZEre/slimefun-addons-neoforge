package io.github.imazere.exoticgarden.items;

import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream-shaped recipes not captured by the generator (kitchen workstation, grass seeds). */
public final class EgUpstreamRecipeExtras {
    private EgUpstreamRecipeExtras() {}

    public static void register(RecipeRegistry recipes, IngredientCatalog catalog) {
        recipes.register(SlimefunRecipe.ofIngredients(
                Tools.GRASS_SEEDS,
                Foods.BREAKING_GRASS,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:short_grass"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(SlimefunRecipe.ofIngredients(
                Tools.KITCHEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:brick_stairs"),
                RecipeIngredient.ofVanilla("minecraft:brick_stairs"),
                RecipeIngredient.ofVanilla("minecraft:bricks"),
                RecipeIngredient.ofVanilla("minecraft:stone_pressure_plate"),
                RecipeIngredient.ofVanilla("minecraft:iron_trapdoor"),
                RecipeIngredient.ofVanilla("minecraft:bookshelf"),
                RecipeIngredient.ofVanilla("minecraft:furnace"),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofVanilla("minecraft:crafting_table")));
    }
}