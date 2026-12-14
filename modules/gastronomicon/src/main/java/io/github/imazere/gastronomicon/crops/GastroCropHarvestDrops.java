package io.github.imazere.gastronomicon.crops;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Harvest tables from upstream SimpleSeed / CropSeed / FruitingSeed / VineSeed. */
public final class GastroCropHarvestDrops {
    private GastroCropHarvestDrops() {}

    public static Set<SlimefunItemId> simplePlants() {
        return Set.of(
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
    }

    public static List<Drop> harvestDrops(SlimefunItemId plant, int cropAmount) {
        return harvestDrops(plant, plant, cropAmount, true);
    }

    public static List<Drop> harvestDrops(
            SlimefunItemId plantedSeed, SlimefunItemId plantBlock, int cropAmount, boolean mature) {
        GastroCropCatalog.Spec spec =
                GastroCropCatalog.spec(plantedSeed).or(() -> GastroCropCatalog.spec(plantBlock)).orElse(null);
        List<Drop> drops = new ArrayList<>();
        if (spec == null) {
            drops.add(new Drop(plantBlock, Math.max(1, cropAmount)));
            return drops;
        }
        if (!mature) {
            drops.add(new Drop(plantedSeed, 1));
            return drops;
        }
        int amount = Math.max(1, cropAmount);
        switch (spec.kind()) {
            case SIMPLE -> drops.add(new Drop(spec.plantBlock(), amount >= 2 ? 2 : amount));
            case CROP_SEED -> {
                drops.add(new Drop(plantedSeed, 1));
                drops.add(new Drop(spec.harvestCrop(), amount));
            }
            case FRUITING -> {
                drops.add(new Drop(plantedSeed, 1));
                drops.add(new Drop(spec.harvestCrop(), amount));
            }
            case VINE -> {
                drops.add(new Drop(spec.plantBlock(), 1));
                drops.add(new Drop(spec.harvestCrop(), amount));
            }
            case SAPLING -> {
                drops.add(new Drop(spec.plantBlock(), 1));
                drops.add(new Drop(spec.harvestCrop(), amount));
            }
        }
        return drops;
    }

    public record Drop(SlimefunItemId id, int count) {}
}
