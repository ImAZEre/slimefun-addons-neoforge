package io.github.imazere.fnamplifications.items;

import io.github.imazere.fnamplifications.machines.FnMachineRecipes;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream recipes the Java generator cannot express (guide dummies, wildcard gems). */
public final class FnUpstreamRecipeExtras {
    private FnUpstreamRecipeExtras() {}

    public static void register(RecipeRegistry recipes, IngredientCatalog catalog) {
        recipes.register(SlimefunRecipe.ofIngredients(
                UpstreamFnDeepen.FN_GEM_UPGRADES_DISPLAY_ITEM,
                FnMachineRecipes.FN_GEM_UPGRADE,
                RecipeIngredient.ofSlimefun(UpstreamFnDeepen.FN_GEM_BERSERK),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(UpstreamFnDeepen.FN_GEM_BERSERK),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(UpstreamFnDeepen.FN_GEM_FINE_JASPER_CRAFTING),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(UpstreamFnDeepen.FN_GEM_BERSERK),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(UpstreamFnDeepen.FN_GEM_BERSERK)));

        recipes.register(SlimefunRecipe.ofIngredients(
                UpstreamFnResidual.FMG_GENERATOR_MULTIBLOCK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(UpstreamFnResidual.FMG_GENERATOR_DIRT_BROKEN),
                RecipeIngredient.EMPTY_SLOT));
    }
}