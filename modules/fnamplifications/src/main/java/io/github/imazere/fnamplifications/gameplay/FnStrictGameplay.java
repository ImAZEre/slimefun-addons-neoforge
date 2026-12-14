package io.github.imazere.fnamplifications.gameplay;

import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.machines.FnDayNightGeneratorLogic;
import io.github.imazere.fnamplifications.machines.FnMachineRecipes;
import io.github.imazere.fnamplifications.machines.FnMaterialGeneratorLogic;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Honest strict-bar predicates (upstream-visible FX). Ratchet {@link FnGemStrictParity} as mechanics land.
 */
public final class FnStrictGameplay {
    private FnStrictGameplay() {}

    public static boolean satisfies(SlimefunItemId id, FnParityTier tier, SlimefunApi api, MachineBehaviors behaviors) {
        return switch (tier) {
            case PROCESSING_MACHINE -> processingOk(id, api);
            case GENERATOR -> generatorOk(behaviors, id);
            case MATERIAL_GENERATOR -> materialGeneratorOk(behaviors, id);
            case WORKER -> workerOk(behaviors, id, api);
            case STAFF -> FnStaffStrictParity.isFull(id);
            case QUIVER -> UpstreamFnResidual.allQuiverIds().contains(id);
            case GEAR -> UpstreamFnResidual.allGearIds().contains(id);
            case HANDHELD_TOOL -> handheldOk(id);
            case MYSTERY_STICK -> FnMysteryStickStrictParity.isFull(id);
            case GEM -> FnGemStrictParity.isFull(id);
            default -> false;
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

    private static boolean generatorOk(MachineBehaviors behaviors, SlimefunItemId id) {
        var logic = behaviors.generator(id.path());
        return logic instanceof FnDayNightGeneratorLogic;
    }

    private static boolean materialGeneratorOk(MachineBehaviors behaviors, SlimefunItemId id) {
        FnMaterialGeneratorLogic logic = behaviors.materialGenerator(id.path());
        return logic != null && logic.upstreamStyle();
    }

    private static boolean workerOk(MachineBehaviors behaviors, SlimefunItemId id, SlimefunApi api) {
        if (id.path().startsWith("fn_jukebox_")) {
            return FnMachineRecipes.jukeboxRecipes().size() >= 12;
        }
        return behaviors.worker(id.path()) != null;
    }

    private static boolean handheldOk(SlimefunItemId id) {
        return id.equals(UpstreamFnResidual.FN_HOE_5X5)
                || id.equals(UpstreamFnResidual.FN_HOE_5X5_AUTO_PLANT)
                || id.equals(UpstreamFnResidual.FN_ORIENT_PEARL)
                || id.equals(UpstreamFnResidual.FN_THROWABLE_TORCH);
    }
}