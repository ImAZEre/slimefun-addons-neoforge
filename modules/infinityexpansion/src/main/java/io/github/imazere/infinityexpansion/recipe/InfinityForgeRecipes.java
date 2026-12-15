package io.github.imazere.infinityexpansion.recipe;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Registers 6×6 {@link Blocks#INFINITY_FORGE_TYPE} recipes into the global matcher. */
public final class InfinityForgeRecipes {
    private static final InfinityForgeMatcher MATCHER = InfinityForgeMatcher.create();

    private InfinityForgeRecipes() {}

    public static InfinityForgeMatcher matcher() {
        return MATCHER;
    }

    public static void register(RecipeRegistry recipes) {
        registerOne(
                recipes,
                SlimefunRecipe.ofIngredients(
                        Gear.INFINITY_MATRIX,
                        Blocks.INFINITY_FORGE_TYPE,
                        IeRecipeShapes.forge6x6Ring(Materials.INFINITY_INGOT, Materials.INFINITY_CORE)));
        registerOne(
                recipes,
                SlimefunRecipe.ofIngredients(
                        Gear.INFINITY_CROWN,
                        Blocks.INFINITY_FORGE_TYPE,
                        IeRecipeShapes.forge6x6Ring(Materials.INFINITY_INGOT, Gear.INFINITY_MATRIX)));
    }

    private static void registerOne(RecipeRegistry recipes, SlimefunRecipe recipe) {
        recipes.register(recipe);
        boolean tracked =
                MATCHER.recipes().stream().anyMatch(r -> r.result().equals(recipe.result()));
        if (!tracked) {
            MATCHER.register(recipe);
        }
    }
}