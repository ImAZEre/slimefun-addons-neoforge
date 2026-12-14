package io.github.imazere.gastronomicon.items;

import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Registers port recipes unless upstream ItemSetup station fixture already owns the result. */
public final class GastroRecipeRegistration {
    private GastroRecipeRegistration() {}

    public static void register(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (GastroUpstreamStationRecipes.definesStationRecipe(recipe.result().path())) {
            return;
        }
        recipes.register(recipe);
    }
}