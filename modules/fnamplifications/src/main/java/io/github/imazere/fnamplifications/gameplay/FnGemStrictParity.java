package io.github.imazere.fnamplifications.gameplay;

import java.util.Set;

import io.github.imazere.fnamplifications.tools.gem.FnGemUpstreamHandlers;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Gems with upstream-aligned handlers in {@link FnGemUpstreamHandlers}. */
public final class FnGemStrictParity {
    private static final Set<String> UNBIND = Set.of(
            "fn_gem_blemished_unbind",
            "fn_gem_damaged_unbind",
            "fn_gem_flawless_unbind",
            "fn_gem_precious_unbind");

    private FnGemStrictParity() {}

    public static boolean isFull(SlimefunItemId id) {
        String path = id.path();
        if (UNBIND.contains(path)) {
            return true;
        }
        return FnGemUpstreamHandlers.isUpstreamAligned(path);
    }
}