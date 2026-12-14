package io.github.imazere.gastronomicon.recipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Shaped-first station matching (skips automatic {@code perfect_*} wins). */
public final class GastroRecipeMatching {
    private GastroRecipeMatching() {}

    public static Optional<SlimefunRecipe> findStationRecipe(
            RecipeRegistry recipes, RecipeType type, List<LogicalItemStack> offered) {
        Objects.requireNonNull(recipes, "recipes");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(offered, "offered");
        Optional<SlimefunRecipe> hit =
                offered.size() == 9 ? findShaped(recipes, type, offered) : recipes.findShapeless(type, offered);
        if (hit.filter(r -> GastroPerfectFoods.isPerfect(r.result())).isPresent()) {
            return Optional.empty();
        }
        return hit;
    }

    /**
     * Harness probe: shaped station recipes must win {@link #findStationRecipe}; shapeless layouts keep
     * {@link RecipeMatcher#matchesShapeless} only (avoids ambiguous single-slot station ordering).
     */
    public static boolean recipeMatchesProbe(RecipeRegistry recipes, SlimefunRecipe recipe, List<LogicalItemStack> offered) {
        if (recipe.ingredients().size() == 9) {
            if (!RecipeMatcher.matchesShaped(recipe, offered)) {
                return false;
            }
            if (recipe.type() == RecipeType.ENHANCED_CRAFTING_TABLE) {
                // ECT grids can intentionally share layouts (e.g. fishing_net / fishing_net_i).
                return true;
            }
            return findStationRecipe(recipes, recipe.type(), offered)
                    .filter(hit -> hit.result().equals(recipe.result()))
                    .isPresent();
        }
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    public static boolean recipeWinsRegistry(RecipeRegistry recipes, SlimefunRecipe recipe, List<LogicalItemStack> offered) {
        return recipeMatchesProbe(recipes, recipe, offered);
    }

    public static boolean recipeWinsRegistry(RecipeRegistry recipes, SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            offered.add(ingredient.required());
        }
        return recipeWinsRegistry(recipes, recipe, offered);
    }

    private static Optional<SlimefunRecipe> findShaped(
            RecipeRegistry recipes, RecipeType type, List<LogicalItemStack> offered) {
        for (SlimefunRecipe recipe : recipes.recipes()) {
            if (recipe.type().equals(type)
                    && recipe.ingredients().size() == 9
                    && RecipeMatcher.matchesShaped(recipe, offered)) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }
}