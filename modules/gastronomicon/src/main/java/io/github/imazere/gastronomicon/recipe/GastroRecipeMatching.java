package io.github.imazere.gastronomicon.recipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Shaped-first matching via {@link RecipeRegistry#findCrafting} (skips automatic {@code perfect_*} wins). */
public final class GastroRecipeMatching {
    private GastroRecipeMatching() {}

    public static Optional<SlimefunRecipe> findStationRecipe(
            RecipeRegistry recipes, RecipeType type, List<LogicalItemStack> offered) {
        Objects.requireNonNull(recipes, "recipes");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(offered, "offered");
        Optional<SlimefunRecipe> hit =
                offered.size() == 9
                        ? recipes.findCrafting(type, normalizeCraftingGrid(offered))
                        : recipes.findShapeless(type, offered);
        if (hit.filter(r -> GastroPerfectFoods.isPerfect(r.result())).isPresent()) {
            return Optional.empty();
        }
        return hit;
    }

    /**
     * Harness probe: shaped recipes must match layout; ECT allows shared grids; stations must win
     * {@link RecipeRegistry#findCrafting} for their layout.
     */
    public static boolean recipeMatchesProbe(RecipeRegistry recipes, SlimefunRecipe recipe, List<LogicalItemStack> offered) {
        if (recipe.ingredients().size() == 9) {
            List<LogicalItemStack> grid = normalizeCraftingGrid(offered);
            if (!RecipeMatcher.matchesShaped(recipe, grid)) {
                return false;
            }
            if (recipe.type() == RecipeType.ENHANCED_CRAFTING_TABLE) {
                return true;
            }
            Optional<SlimefunRecipe> hit = recipes.findCrafting(recipe.type(), grid);
            if (hit.filter(h -> h.result().equals(recipe.result())).isPresent()) {
                return true;
            }
            if (GastroPerfectFoods.isPerfect(recipe.result())) {
                SlimefunItemId base = GastroPerfectFoods.baseId(recipe.result());
                return hit.filter(h -> h.result().equals(base)).isPresent();
            }
            return false;
        }
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    public static boolean recipeWinsRegistry(RecipeRegistry recipes, SlimefunRecipe recipe, List<LogicalItemStack> offered) {
        return recipeMatchesProbe(recipes, recipe, offered);
    }

    public static boolean recipeWinsRegistry(RecipeRegistry recipes, SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            offered.add(ingredient.isEmptySlot() ? LogicalItemStack.EMPTY : ingredient.required());
        }
        return recipeWinsRegistry(recipes, recipe, offered);
    }

    private static List<LogicalItemStack> normalizeCraftingGrid(List<LogicalItemStack> offered) {
        List<LogicalItemStack> grid = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            LogicalItemStack stack = i < offered.size() ? offered.get(i) : null;
            grid.add(stack == null ? LogicalItemStack.EMPTY : stack);
        }
        return grid;
    }
}