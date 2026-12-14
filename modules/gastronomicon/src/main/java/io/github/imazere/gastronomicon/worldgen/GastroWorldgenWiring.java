package io.github.imazere.gastronomicon.worldgen;

import java.util.Objects;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.worldgen.PlantFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.WorldgenRegistry;

/** Registers representative Gastronomicon crops into {@link WorldgenRegistry}. */
public final class GastroWorldgenWiring {
    private GastroWorldgenWiring() {}

    public static int register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        WorldgenRegistry worldgen = api.worldgen();
        int count = 0;
        for (SlimefunItemId crop : crops()) {
            worldgen.registerPlant(
                    PlantFeatureDefinition.builder(crop)
                            .plantBlock(crop)
                            .soilBlock("minecraft:grass_block")
                            .triesPerChunk(2)
                            .dimension("minecraft:overworld")
                            .biome("#minecraft:is_overworld")
                            .build());
            count++;
        }
        return count;
    }

    private static SlimefunItemId[] crops() {
        return Crops.WORLDGEN_PLANT_BLOCKS.toArray(SlimefunItemId[]::new);
    }
}

