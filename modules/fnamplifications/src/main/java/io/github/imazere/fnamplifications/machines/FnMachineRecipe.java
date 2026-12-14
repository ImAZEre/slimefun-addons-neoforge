package io.github.imazere.fnamplifications.machines;

import java.util.List;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Single FN machine processing step (shapeless menu inputs → one logical output). */
public record FnMachineRecipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
    public FnMachineRecipe {
        inputs = List.copyOf(inputs);
    }
}