package io.github.imazere.gastronomicon.items;

import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Upstream {@code ShapedGastroRecipe} dough alternates (barley / rye / sorghum + water bottle).
 * Registered as shapeless equivalents — same ingredient multiset as {@code RecipeUtil.collection}.
 */
public final class GastroUpstreamDoughCrafts {
    public static final int ALTERNATE_DOUGH_RECIPE_COUNT = 3;

    private GastroUpstreamDoughCrafts() {}

    public static void register(RecipeRegistry recipes) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        Materials.DOUGH,
                        Machines.CULINARY_WORKBENCH_TYPE,
                        RecipeIngredient.ofSlimefun(Foods.BARLEY_FLOUR),
                        RecipeIngredient.ofVanilla("minecraft:potion")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        Materials.DOUGH,
                        Machines.CULINARY_WORKBENCH_TYPE,
                        RecipeIngredient.ofSlimefun(Foods.RYE_FLOUR),
                        RecipeIngredient.ofVanilla("minecraft:potion")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        Materials.DOUGH,
                        Machines.CULINARY_WORKBENCH_TYPE,
                        RecipeIngredient.ofSlimefun(Foods.SORGHUM_FLOUR),
                        RecipeIngredient.ofVanilla("minecraft:potion")));
    }
}