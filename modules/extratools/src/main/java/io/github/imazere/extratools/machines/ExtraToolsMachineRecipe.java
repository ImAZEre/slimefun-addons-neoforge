package io.github.imazere.extratools.machines;

import java.util.List;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Single machine processing step (shapeless menu inputs → one logical output). */
public record ExtraToolsMachineRecipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
    public ExtraToolsMachineRecipe {
        inputs = List.copyOf(inputs);
    }
}