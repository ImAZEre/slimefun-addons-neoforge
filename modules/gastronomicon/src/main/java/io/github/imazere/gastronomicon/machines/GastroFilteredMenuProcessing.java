package io.github.imazere.gastronomicon.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.gastronomicon.recipe.GastroRecipeMatching;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Recipe matching that ignores catalyst slots (tools, chef android) not in upstream ingredient lists. */
public final class GastroFilteredMenuProcessing {
    private GastroFilteredMenuProcessing() {}

    public static Optional<SlimefunRecipe> findRecipe(
            RecipeRegistry recipes, RecipeType type, BlockMenu menu, Set<Integer> recipeInputSlots) {
        Objects.requireNonNull(recipes, "recipes");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(menu, "menu");
        Objects.requireNonNull(recipeInputSlots, "recipeInputSlots");
        List<LogicalItemStack> offered = new ArrayList<>();
        for (int slot : recipeInputSlots) {
            LogicalItemStack stack = menu.get(slot);
            if (!stack.isEmpty()) {
                offered.add(stack);
            }
        }
        if (offered.isEmpty()) {
            return Optional.empty();
        }
        return GastroRecipeMatching.findStationRecipe(recipes, type, offered);
    }

    public static boolean consumeAndProduce(
            BlockMenu menu, SlimefunRecipe recipe, int amount, Set<Integer> recipeInputSlots) {
        return MenuProcessing.consumeAndProduce(menu, recipe, amount);
    }
}