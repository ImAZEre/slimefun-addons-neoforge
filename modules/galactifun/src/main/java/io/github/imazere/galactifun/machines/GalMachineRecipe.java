package io.github.imazere.galactifun.machines;

import java.util.List;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Single machine recipe with optional multi-output (electrolyzer / salvager). */
public record GalMachineRecipe(List<RecipeIngredient> inputs, List<LogicalItemStack> outputs) {
    public GalMachineRecipe {
        inputs = List.copyOf(inputs);
        outputs = List.copyOf(outputs);
    }
}