package io.github.imazere.gastronomicon.machines;

import java.util.List;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Single Gastronomicon menu step (shapeless inputs → outputs). */
public record GastroMachineRecipe(List<RecipeIngredient> inputs, List<LogicalItemStack> outputs) {
    public GastroMachineRecipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
        this(inputs, List.of(output));
    }

    public GastroMachineRecipe {
        inputs = List.copyOf(inputs);
        outputs = List.copyOf(outputs);
    }
}