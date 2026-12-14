package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Station recipe find/consume including upstream container catalyst slots. */
public final class GastroStationRecipeProcessing {
    private GastroStationRecipeProcessing() {}

    public static Optional<SlimefunRecipe> findRecipe(
            RecipeRegistry recipes,
            RecipeType type,
            BlockMenu menu,
            Set<Integer> recipeInputSlots,
            Set<Integer> containerSlots) {
        Optional<SlimefunRecipe> match =
                GastroFilteredMenuProcessing.findRecipe(recipes, type, menu, recipeInputSlots);
        if (match.isEmpty()) {
            return Optional.empty();
        }
        if (!GastroStationContainers.hasRequiredContainer(menu, containerSlots, match.get().result())) {
            return Optional.empty();
        }
        return match;
    }

    public static boolean consumeAndProduce(
            BlockMenu menu,
            SlimefunRecipe recipe,
            int amount,
            Set<Integer> containerSlots) {
        Objects.requireNonNull(menu, "menu");
        Objects.requireNonNull(recipe, "recipe");
        if (amount <= 0) {
            return false;
        }
        if (!GastroStationContainers.hasRequiredContainer(menu, containerSlots, recipe.result())) {
            return false;
        }
        if (!MenuProcessing.consumeAndProduce(menu, recipe, amount)) {
            return false;
        }
        return GastroStationContainers.consumeContainer(menu, containerSlots, recipe.result());
    }
}