package io.github.imazere.infinityexpansion.content;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.infinityexpansion.recipe.InfinityForgeMatcher;
import io.github.imazere.infinityexpansion.recipe.InfinityForgeRecipes;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

final class IeRecipeAuditWinning {
    private IeRecipeAuditWinning() {}

    static boolean isWinning(RecipeRegistry recipes, SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            offered.add(ing.required());
        }
        List<LogicalItemStack> grid = offered;
        if (recipe.ingredients().size() == 9) {
            grid = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                grid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
            }
        }
        if (InfinityForgeMatcher.isForgeType(recipe.type())
                && recipe.ingredients().size() == InfinityForgeMatcher.GRID_SIZE) {
            List<LogicalItemStack> forgeGrid = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                forgeGrid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
            }
            Optional<SlimefunRecipe> hit =
                    InfinityForgeRecipes.matcher().findCrafting(forgeGrid);
            return hit.isPresent()
                    && hit.get().result().equals(recipe.result())
                    && hit.get().type().equals(recipe.type());
        }
        Optional<SlimefunRecipe> hit =
                recipe.ingredients().size() == 9
                        ? recipes.findCrafting(recipe.type(), grid)
                        : recipes.findShapeless(recipe.type(), offered);
        return hit.isPresent() && hit.get() == recipe;
    }
}