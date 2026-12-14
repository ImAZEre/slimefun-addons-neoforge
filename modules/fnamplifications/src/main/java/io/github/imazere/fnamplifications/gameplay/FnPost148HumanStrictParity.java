package io.github.imazere.fnamplifications.gameplay;

import java.util.Set;

import io.github.imazere.fnamplifications.tools.gear.FnGearProgress;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Post-#148 confirm: 4 remaining human strict PARTIAL ids (gear only). */
public final class FnPost148HumanStrictParity {
    public static final int POST148_PARTIAL_COUNT = 4;

    private FnPost148HumanStrictParity() {}

    public static Set<String> post148Paths() {
        return Set.of(
                "fn_gear_boots",
                "fn_gear_chestplate",
                "fn_gear_helmet",
                "fn_gear_leggings");
    }

    public static boolean isFull(SlimefunItemId id) {
        String path = id.path();
        if (!post148Paths().contains(path)) {
            return false;
        }
        return FnGearProgress.tieredPassivesWired();
    }
}