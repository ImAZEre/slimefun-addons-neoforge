package io.github.imazere.fnamplifications.parity;

import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.machines.FnMachineRecipes;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Gameplay tier expectations for strict FULL (beyond recipe + obtainability). */
final class FnParityGameplay {
    enum Tier {
        ASSET,
        PROCESSING_MACHINE,
        GENERATOR,
        MATERIAL_GENERATOR,
        GEM,
        STAFF,
        QUIVER,
        GEAR,
        MYSTERY_STICK,
        HANDHELD_TOOL,
        WORKER,
        DOCUMENTED_RESIDUAL
    }

    private FnParityGameplay() {}

    static boolean isPortOnly(SlimefunItemId id) {
        return switch (id.path()) {
            case "scrap",
                    "metal_scrap",
                    "amplifier_chip",
                    "fal_alloy",
                    "power_crystal",
                    "scrap_recycler",
                    "amplifier_station",
                    "fal_generator" -> true;
            default -> false;
        };
    }

    static Tier tier(SlimefunItemId id) {
        String path = id.path();
        if (path.equals("fn_gem_loot")) {
            return Tier.DOCUMENTED_RESIDUAL;
        }
        if (path.equals(UpstreamFnDeepen.FN_GEM_ALTAR.path())
                || path.equals(UpstreamFnDeepen.FN_GEM_UPGRADER.path())
                || path.equals(UpstreamFnDeepen.FN_GEM_DOWNGRADER.path())
                || path.contains("display")
                || path.equals("fn_gem_fine_jasper_crafting")) {
            return Tier.ASSET;
        }
        if (UpstreamFnDeepen.allGemIds().contains(id)) {
            return Tier.GEM;
        }
        if (path.startsWith("fn_magical_items_")) {
            return Tier.ASSET;
        }
        if (path.startsWith("fn_staff_")) {
            return Tier.STAFF;
        }
        if (path.contains("quiver")) {
            return Tier.QUIVER;
        }
        if (path.startsWith("fn_gear_")) {
            return Tier.GEAR;
        }
        if (path.startsWith("fn_mystery_stick_")) {
            return Tier.MYSTERY_STICK;
        }
        if (path.startsWith("fmg_generator_")) {
            return path.contains("broken") || path.contains("multiblock") ? Tier.ASSET : Tier.MATERIAL_GENERATOR;
        }
        if (path.startsWith("fn_power_xpansion_") || path.startsWith("fn_fal_generator_tier")) {
            return Tier.GENERATOR;
        }
        if (path.startsWith("fn_fal_compressor_")
                || path.startsWith("fn_fal_condenser_")
                || path.startsWith("fn_fal_recycler_")
                || path.startsWith("fn_fal_transformer_")
                || path.equals(UpstreamFnDeepen.FN_FAL_DOWNGRADER.path())) {
            return Tier.PROCESSING_MACHINE;
        }
        if (path.startsWith("fn_block_breaker_")
                || path.equals(UpstreamFnDeepen.FN_BLOCK_ROTATOR.path())
                || path.equals(UpstreamFnDeepen.FN_AUTO_LADDER.path())
                || path.startsWith("fn_jukebox_")) {
            return Tier.WORKER;
        }
        if (path.equals(UpstreamFnResidual.FN_HOE_5X5.path())
                || path.equals(UpstreamFnResidual.FN_HOE_5X5_AUTO_PLANT.path())
                || path.equals(UpstreamFnResidual.FN_ORIENT_PEARL.path())
                || path.equals(UpstreamFnResidual.FN_THROWABLE_TORCH.path())) {
            return Tier.HANDHELD_TOOL;
        }
        return Tier.ASSET;
    }

    static boolean satisfiesGameplay(SlimefunItemId id, Tier tier, SlimefunApi api, MachineBehaviors behaviors) {
        return switch (tier) {
            case DOCUMENTED_RESIDUAL -> true;
            case ASSET -> true;
            case PROCESSING_MACHINE -> processingOk(id, api);
            case GENERATOR -> false;
            case MATERIAL_GENERATOR -> false;
            case GEM, STAFF, MYSTERY_STICK, QUIVER, GEAR, HANDHELD_TOOL, WORKER -> false;
        };
    }

    private static boolean processingOk(SlimefunItemId id, SlimefunApi api) {
        String path = id.path();
        var catalog = api.catalog();
        if (path.startsWith("fn_fal_compressor_")) {
            return FnMachineRecipes.compressorRecipes(catalog).size() >= 8;
        }
        if (path.startsWith("fn_fal_condenser_")) {
            return FnMachineRecipes.condenserRecipes(catalog).size() >= 10;
        }
        if (path.startsWith("fn_fal_recycler_")) {
            return FnMachineRecipes.recyclerRecipes(catalog).size() >= 20;
        }
        if (path.startsWith("fn_fal_transformer_")) {
            return FnMachineRecipes.transformerRecipes(catalog).size() >= 8;
        }
        if (path.equals(UpstreamFnDeepen.FN_FAL_DOWNGRADER.path())) {
            return FnMachineRecipes.downgraderRecipes(catalog).size() >= 20;
        }
        return false;
    }
}