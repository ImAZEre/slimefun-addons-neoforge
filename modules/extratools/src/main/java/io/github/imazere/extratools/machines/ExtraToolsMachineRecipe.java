package io.github.imazere.extratools.machines;

import java.util.List;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Single machine processing step (shapeless menu inputs → one or more logical outputs). */
public record ExtraToolsMachineRecipe(List<RecipeIngredient> inputs, List<LogicalItemStack> outputs) {
    public ExtraToolsMachineRecipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
        this(inputs, List.of(output));
    }

    public ExtraToolsMachineRecipe {
        inputs = List.copyOf(inputs);
        outputs = List.copyOf(outputs);
    }
}