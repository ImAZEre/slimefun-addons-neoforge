package io.github.imazere.mechanization.recipes;

import java.util.List;
import java.util.Objects;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** One datapack-aligned processing recipe for alloy / arc / grinder style machines. */
public record MechMachineRecipe(
        String id, List<SlimefunItemId> inputs, SlimefunItemId output, int ticks) {
    public MechMachineRecipe {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(output, "output");
        if (id.isBlank()) {
            throw new IllegalArgumentException("id must not be blank");
        }
        if (inputs.isEmpty()) {
            throw new IllegalArgumentException("inputs must not be empty");
        }
        if (ticks < 1) {
            throw new IllegalArgumentException("ticks must be >= 1");
        }
        inputs = List.copyOf(inputs);
    }
}
