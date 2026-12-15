package io.github.imazere.gastronomicon.crops;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Visible block id per planting kind and maturity age (upstream stem / fruit / sapling stages). */
public final class GastroCropGrowthStages {
    private GastroCropGrowthStages() {}

    public static SlimefunItemId blockFor(GastroCropCatalog.Spec spec, int age) {
        return switch (spec.kind()) {
            case FRUITING -> fruitingBlock(spec, age);
            case VINE -> stageThree(spec, age);
            case SAPLING -> stageThree(spec, age);
            case CROP_SEED, SIMPLE -> spec.plantBlock();
        };
    }

    private static SlimefunItemId fruitingBlock(GastroCropCatalog.Spec spec, int age) {
        if (age >= CropGrowthTracker.MATURE) {
            return spec.harvestCrop();
        }
        if (age >= CropGrowthTracker.MATURE / 2) {
            return spec.stemBlock().orElse(spec.plantBlock());
        }
        return spec.plantBlock();
    }

    private static SlimefunItemId stageThree(GastroCropCatalog.Spec spec, int age) {
        if (age >= CropGrowthTracker.MATURE * 2 / 3) {
            return spec.harvestCrop();
        }
        return spec.plantBlock();
    }
}