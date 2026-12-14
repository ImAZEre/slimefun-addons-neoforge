package io.github.imazere.gastronomicon.machines;

import io.github.imazere.gastronomicon.items.GastroUpstreamStationMetadata;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Required stove heat per recipe result (upstream {@code Temperature} on multi-stove crafts). */
public final class MultiStoveRecipeTemperatures {
    private MultiStoveRecipeTemperatures() {}

    public static MultiStoveTemperature required(SlimefunItemId result) {
        return GastroUpstreamStationMetadata.multiStoveHeat(result);
    }
}