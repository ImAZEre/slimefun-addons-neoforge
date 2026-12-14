package io.github.imazere.gastronomicon.crops;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Seed + crop drops when harvesting planted gastro crop blocks (upstream seed types). */
public final class GastroCropHarvestDrops {
    private static final Set<SlimefunItemId> SIMPLE_PLANTS =
            Set.of(
                    Crops.QUINOA,
                    Crops.OATS,
                    Crops.SOYBEANS,
                    Crops.BRUSSLES_SPROUTS,
                    Crops.CASSAVA,
                    Crops.LENTILS,
                    Crops.PEANUTS,
                    Crops.BEANS,
                    Crops.PEAS,
                    Crops.TURMERIC,
                    Crops.RED_BEANS);

    private GastroCropHarvestDrops() {}

    public static Set<SlimefunItemId> simplePlants() {
        return SIMPLE_PLANTS;
    }

    public static List<Drop> harvestDrops(SlimefunItemId plant, int cropAmount) {
        List<Drop> drops = new ArrayList<>();
        if (SIMPLE_PLANTS.contains(plant)) {
            int seeds = cropAmount >= 2 ? 2 : 1;
            drops.add(new Drop(plant, seeds));
            return drops;
        }
        SlimefunItemId seeds = seedForCrop(plant);
        drops.add(new Drop(plant, Math.max(1, cropAmount)));
        if (seeds != null) {
            drops.add(new Drop(seeds, 1));
        }
        return drops;
    }

    private static SlimefunItemId seedForCrop(SlimefunItemId crop) {
        String path = crop.path();
        if (crop.equals(Crops.AVOCADO)) {
            return Crops.AVOCADO_PIT;
        }
        if (crop.equals(Crops.LYCHEE)) {
            return Crops.LYCHEE_SAPLING;
        }
        if (crop.equals(Crops.BANANA)) {
            return Crops.BANANA_SAPLING;
        }
        if (crop.equals(Crops.VANILLA_BEANS)) {
            return Crops.VANILLA_PLANT;
        }
        SlimefunItemId seeds = new SlimefunItemId(crop.namespace(), path + "_seeds");
        if (path.endsWith("_seeds")) {
            return null;
        }
        return seeds;
    }

    public record Drop(SlimefunItemId id, int count) {}
}