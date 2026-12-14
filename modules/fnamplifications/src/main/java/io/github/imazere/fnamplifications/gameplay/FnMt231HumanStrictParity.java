package io.github.imazere.fnamplifications.gameplay;

import java.util.Set;

import io.github.imazere.fnamplifications.bridge.FnHandheldWorkerGameEvents;
import io.github.imazere.fnamplifications.bridge.FnQuiverGameEvents;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.machines.FnJukeboxPlayback;
import io.github.imazere.fnamplifications.machines.FnMaterialGeneratorLogic;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.fnamplifications.multiblock.FnAltarMultiblocks;
import io.github.imazere.fnamplifications.multiblock.FmgGeneratorMultiblock;
import io.github.imazere.fnamplifications.tools.gear.FnGearProgress;
import io.github.imazere.fnamplifications.tools.stick.FnMysteryStickEffects;
import io.github.imazere.fnamplifications.tools.stick.FnMysteryStickHighTier;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Independent confirm (MT231) human strict bar for the 32 formerly-PARTIAL ids. */
public final class FnMt231HumanStrictParity {
    public static final int MT231_PARTIAL_COUNT = 32;

    private static final Set<String> FMG_BROKEN = Set.of(
            "fmg_generator_amethyst_broken",
            "fmg_generator_bone_broken",
            "fmg_generator_clay_broken",
            "fmg_generator_diamond_broken",
            "fmg_generator_dirt_broken",
            "fmg_generator_emerald_broken",
            "fmg_generator_honeycomb_broken",
            "fmg_generator_quartz_broken",
            "fmg_generator_terracotta_broken",
            "fmg_generator_warped_broken");

    private FnMt231HumanStrictParity() {}

    public static Set<String> mt231Paths() {
        return Set.of(
                "fmg_generator_amethyst_broken",
                "fmg_generator_bone_broken",
                "fmg_generator_clay_broken",
                "fmg_generator_diamond_broken",
                "fmg_generator_dirt_broken",
                "fmg_generator_emerald_broken",
                "fmg_generator_honeycomb_broken",
                "fmg_generator_quartz_broken",
                "fmg_generator_terracotta_broken",
                "fmg_generator_warped_broken",
                "fmg_generator_multiblock",
                "fn_gear_boots",
                "fn_gear_chestplate",
                "fn_gear_helmet",
                "fn_gear_leggings",
                "fn_jukebox_i",
                "fn_jukebox_ii",
                "fn_jukebox_iii",
                "fn_quiver",
                "fn_spectral_quiver",
                "fn_upgraded_quiver",
                "fn_upgraded_spectral_quiver",
                "fn_mystery_stick_6",
                "fn_mystery_stick_7",
                "fn_mystery_stick_8",
                "fn_mystery_stick_9",
                "fn_mystery_stick_10",
                "fn_mystery_stick_11",
                "fn_magic_altar",
                "fn_stick_altar",
                "fn_block_rotator",
                "fn_auto_ladder");
    }

    public static boolean isFull(SlimefunItemId id, MachineBehaviors behaviors) {
        String path = id.path();
        if (!mt231Paths().contains(path)) {
            return false;
        }
        if (FMG_BROKEN.contains(path)) {
            FnMaterialGeneratorLogic logic = behaviors.materialGenerator(path);
            return logic != null && logic.upstreamStyle() && logic.isBrokenVariant();
        }
        if (path.equals(UpstreamFnResidual.FMG_GENERATOR_MULTIBLOCK.path())) {
            return FmgGeneratorMultiblock.structureHandlerWired();
        }
        if (UpstreamFnResidual.allGearIds().contains(id)) {
            return FnGearProgress.tieredPassivesWired();
        }
        if (path.startsWith("fn_jukebox_")) {
            return FnJukeboxPlayback.menuPlaybackWired() && behaviors.menuMachine(path) != null;
        }
        if (UpstreamFnResidual.allQuiverIds().contains(id)) {
            return FnQuiverGameEvents.arrowLooseWired();
        }
        if (path.startsWith("fn_mystery_stick_")) {
            return FnMysteryStickHighTier.defines(id) || FnMysteryStickEffects.highTierTransformWired(id);
        }
        if (path.equals(UpstreamFnResidual.FN_MAGIC_ALTAR.path())) {
            return FnAltarMultiblocks.magicAltarRegistered();
        }
        if (path.equals(UpstreamFnResidual.FN_STICK_ALTAR.path())) {
            return FnAltarMultiblocks.stickAltarRegistered();
        }
        if (path.equals(UpstreamFnDeepen.FN_BLOCK_ROTATOR.path())
                || path.equals(UpstreamFnDeepen.FN_AUTO_LADDER.path())) {
            return FnHandheldWorkerGameEvents.handheldWorkerWired();
        }
        return false;
    }
}