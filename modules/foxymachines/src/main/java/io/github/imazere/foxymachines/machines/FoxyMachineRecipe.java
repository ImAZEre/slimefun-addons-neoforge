package io.github.imazere.foxymachines.machines;

import java.util.List;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Single FoxyMachines menu processing step (shapeless inputs → outputs). */
public record FoxyMachineRecipe(List<RecipeIngredient> inputs, List<LogicalItemStack> outputs) {
    public FoxyMachineRecipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
        this(inputs, List.of(output));
    }

    public FoxyMachineRecipe {
        inputs = List.copyOf(inputs);
        outputs = List.copyOf(outputs);
    }
}