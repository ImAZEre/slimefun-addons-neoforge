package io.github.imazere.gastronomicon.crops;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Visible block id per planting kind and maturity age (upstream stem / fruit / sapling stages). */
public final class GastroCropGrowthStages {
    private GastroCropGrowthStages() {}

    public static SlimefunItemId blockFor(GastroCropCatalog.Spec spec, int age) {
        return switch (spec.kind()) {
            case FRUITING -> age >= CropGrowthTracker.MATURE / 2 ? spec.harvestCrop() : spec.plantBlock();
            case VINE -> stageThree(spec, age);
            case SAPLING -> stageThree(spec, age);
            case CROP_SEED, SIMPLE -> spec.plantBlock();
        };
    }

    private static SlimefunItemId stageThree(GastroCropCatalog.Spec spec, int age) {
        if (age >= CropGrowthTracker.MATURE * 2 / 3) {
            return spec.harvestCrop();
        }
        if (age >= CropGrowthTracker.MATURE / 3) {
            return spec.plantBlock();
        }
        return spec.plantBlock();
    }
}