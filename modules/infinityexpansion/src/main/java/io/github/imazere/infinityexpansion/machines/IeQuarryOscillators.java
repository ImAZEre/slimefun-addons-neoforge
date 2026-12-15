package io.github.imazere.infinityexpansion.machines;

import java.util.Optional;

import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Maps quarry oscillator items to biased quarry outputs. */
public final class IeQuarryOscillators {
    private IeQuarryOscillators() {}

    public static Optional<SlimefunItemId> slimefunOutput(SlimefunItemId oscillator) {
        if (oscillator.equals(Quarries.DIAMOND_OSCILLATOR)) {
            return Optional.of(Materials.DIAMOND_SINGULARITY);
        }
        if (oscillator.equals(Quarries.EMERALD_OSCILLATOR)) {
            return Optional.of(Materials.EMERALD_SINGULARITY);
        }
        if (oscillator.equals(Quarries.REDSTONE_OSCILLATOR)) {
            return Optional.of(Materials.REDSTONE_SINGULARITY);
        }
        if (oscillator.equals(Quarries.LAPIS_OSCILLATOR)) {
            return Optional.of(Materials.LAPIS_SINGULARITY);
        }
        if (oscillator.equals(Quarries.QUARTZ_OSCILLATOR)) {
            return Optional.of(Materials.QUARTZ_SINGULARITY);
        }
        return Optional.empty();
    }

    public static Optional<String> vanillaOutput(SlimefunItemId oscillator) {
        return slimefunOutput(oscillator).isPresent()
                ? Optional.empty()
                : Optional.of("minecraft:iron_ore");
    }
}