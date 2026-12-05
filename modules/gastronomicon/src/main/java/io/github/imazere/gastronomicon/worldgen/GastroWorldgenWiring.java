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
                            .soilBlock("minecraft:farmland")
                            .triesPerChunk(2)
                            .dimension("minecraft:overworld")
                            .biome("minecraft:plains")
                            .biome("minecraft:sunflower_plains")
                            .build());
            count++;
        }
        return count;
    }

    private static SlimefunItemId[] crops() {
        return new SlimefunItemId[] {
            Crops.QUINOA,
            Crops.OATS,
            Crops.SOYBEANS,
            Crops.BARLEY,
            Crops.RYE,
            Crops.SORGHUM,
            Crops.TURNIP,
            Crops.SQUASH,
            Crops.CELERY,
            Crops.BOK_CHOY,
            Crops.BROCCOLI,
            Crops.CUCUMBER,
            Crops.BASIL,
            Crops.SPINACH,
            Crops.MINT,
            Crops.CHILI_PEPPER,
            Crops.PARSLEY,
            Crops.LENTILS,
            Crops.PEANUTS,
            Crops.BEANS,
            Crops.PEAS,
            Crops.ASPARAGUS,
            Crops.GREEN_ONION,
            Crops.CAULIFLOWER,
            Crops.AVOCADO,
            Crops.TURMERIC,
            Crops.BRUSSLES_SPROUTS,
            Crops.CASSAVA,
            Crops.RED_BEANS,
            Crops.CANTALOUPE,
            Crops.HONEYDEW_MELON,
            Crops.VANILLA_BEANS,
            Crops.VANILLA_PLANT,
            Crops.LYCHEE,
            Crops.BANANA
        };
    }
}
