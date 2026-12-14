package io.github.imazere.fnamplifications.gameplay;

import java.util.Set;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Gems that pass independent upstream-effect parity (expand as mechanics land). */
public final class FnGemStrictParity {
    private static final Set<String> FULL = Set.of(
            "fn_gem_atrophy",
            "fn_gem_sedate",
            "fn_gem_thunder",
            "fn_gem_blindbind",
            "fn_gem_telepathy");

    private FnGemStrictParity() {}

    public static boolean isFull(SlimefunItemId id) {
        return FULL.contains(id.path());
    }
}