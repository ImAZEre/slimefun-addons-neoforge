package io.github.imazere.fnamplifications.gameplay;

import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class FnParityTiers {
    private FnParityTiers() {}

    public static FnParityTier tier(SlimefunItemId id) {
        String path = id.path();
        if (path.equals("fn_gem_loot")) {
            return FnParityTier.DOCUMENTED_RESIDUAL;
        }
        if (path.equals(UpstreamFnDeepen.FN_GEM_ALTAR.path())
                || path.equals(UpstreamFnDeepen.FN_GEM_UPGRADER.path())
                || path.equals(UpstreamFnDeepen.FN_GEM_DOWNGRADER.path())
                || path.contains("display")
                || path.equals("fn_gem_fine_jasper_crafting")) {
            return FnParityTier.ASSET;
        }
        if (UpstreamFnDeepen.allGemIds().contains(id)) {
            return FnParityTier.GEM;
        }
        if (path.startsWith("fn_magical_items_")) {
            return FnParityTier.ASSET;
        }
        if (path.startsWith("fn_staff_")) {
            return FnParityTier.STAFF;
        }
        if (path.contains("quiver")) {
            return FnParityTier.QUIVER;
        }
        if (path.startsWith("fn_gear_")) {
            return FnParityTier.GEAR;
        }
        if (path.startsWith("fn_mystery_stick_")) {
            return FnParityTier.MYSTERY_STICK;
        }
        if (path.startsWith("fmg_generator_")) {
            return path.contains("broken") || path.contains("multiblock") ? FnParityTier.ASSET : FnParityTier.MATERIAL_GENERATOR;
        }
        if (path.startsWith("fn_power_xpansion_") || path.startsWith("fn_fal_generator_tier")) {
            return FnParityTier.GENERATOR;
        }
        if (path.startsWith("fn_fal_compressor_")
                || path.startsWith("fn_fal_condenser_")
                || path.startsWith("fn_fal_recycler_")
                || path.startsWith("fn_fal_transformer_")
                || path.equals(UpstreamFnDeepen.FN_FAL_DOWNGRADER.path())) {
            return FnParityTier.PROCESSING_MACHINE;
        }
        if (path.startsWith("fn_block_breaker_")
                || path.equals(UpstreamFnDeepen.FN_BLOCK_ROTATOR.path())
                || path.equals(UpstreamFnDeepen.FN_AUTO_LADDER.path())
                || path.startsWith("fn_jukebox_")) {
            return FnParityTier.WORKER;
        }
        if (path.equals(UpstreamFnResidual.FN_HOE_5X5.path())
                || path.equals(UpstreamFnResidual.FN_HOE_5X5_AUTO_PLANT.path())
                || path.equals(UpstreamFnResidual.FN_ORIENT_PEARL.path())
                || path.equals(UpstreamFnResidual.FN_THROWABLE_TORCH.path())) {
            return FnParityTier.HANDHELD_TOOL;
        }
        return FnParityTier.ASSET;
    }
}