package io.github.imazere.fnamplifications.gameplay;

import java.util.Set;

import io.github.imazere.fnamplifications.machines.FnJukeboxPlayback;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.fnamplifications.tools.gear.FnGearProgress;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Post-#144 confirm: 7 remaining human strict PARTIAL ids (gear + jukebox). */
public final class FnPost144HumanStrictParity {
    public static final int POST144_PARTIAL_COUNT = 7;

    private FnPost144HumanStrictParity() {}

    public static Set<String> post144Paths() {
        return Set.of(
                "fn_gear_boots",
                "fn_gear_chestplate",
                "fn_gear_helmet",
                "fn_gear_leggings",
                "fn_jukebox_i",
                "fn_jukebox_ii",
                "fn_jukebox_iii");
    }

    public static boolean isFull(SlimefunItemId id, MachineBehaviors behaviors) {
        String path = id.path();
        if (!post144Paths().contains(path)) {
            return false;
        }
        if (path.startsWith("fn_gear_")) {
            return FnGearProgress.tieredPassivesWired();
        }
        if (path.startsWith("fn_jukebox_")) {
            return FnJukeboxPlayback.menuPlaybackWired() && behaviors.menuMachine(path) != null;
        }
        return false;
    }
}