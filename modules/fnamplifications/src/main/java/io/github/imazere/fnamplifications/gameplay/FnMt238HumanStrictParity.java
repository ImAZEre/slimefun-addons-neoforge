package io.github.imazere.fnamplifications.gameplay;

import java.util.Set;

import io.github.imazere.fnamplifications.machines.FnJukeboxPlayback;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.fnamplifications.tools.gear.FnGearProgress;
import io.github.imazere.fnamplifications.tools.stick.FnMysteryStickHighTier;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Post-#140 confirm: 13 remaining human strict PARTIAL ids. */
public final class FnMt238HumanStrictParity {
    public static final int MT238_PARTIAL_COUNT = 13;

    private FnMt238HumanStrictParity() {}

    public static Set<String> mt238Paths() {
        return Set.of(
                "fn_gear_boots",
                "fn_gear_chestplate",
                "fn_gear_helmet",
                "fn_gear_leggings",
                "fn_jukebox_i",
                "fn_jukebox_ii",
                "fn_jukebox_iii",
                "fn_mystery_stick_6",
                "fn_mystery_stick_7",
                "fn_mystery_stick_8",
                "fn_mystery_stick_9",
                "fn_mystery_stick_10",
                "fn_mystery_stick_11");
    }

    public static boolean isFull(SlimefunItemId id, MachineBehaviors behaviors) {
        String path = id.path();
        if (!mt238Paths().contains(path)) {
            return false;
        }
        if (path.startsWith("fn_gear_")) {
            return FnGearProgress.tieredPassivesWired();
        }
        if (path.startsWith("fn_jukebox_")) {
            return FnJukeboxPlayback.menuPlaybackWired() && behaviors.menuMachine(path) != null;
        }
        if (path.startsWith("fn_mystery_stick_")) {
            return FnMysteryStickHighTier.defines(id);
        }
        return false;
    }
}