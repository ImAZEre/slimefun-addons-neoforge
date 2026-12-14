package io.github.imazere.fluffymachines.machines;

import java.util.List;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Single Fluffy machine processing step (menu inputs → logical output). */
public record FluffyMachineRecipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
    public FluffyMachineRecipe {
        inputs = List.copyOf(inputs);
    }
}