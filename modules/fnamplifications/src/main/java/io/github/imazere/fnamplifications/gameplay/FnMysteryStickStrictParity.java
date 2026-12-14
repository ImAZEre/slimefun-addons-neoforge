package io.github.imazere.fnamplifications.gameplay;

import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class FnMysteryStickStrictParity {
    private FnMysteryStickStrictParity() {}

    public static boolean isFull(SlimefunItemId id) {
        return UpstreamFnResidual.allMysteryStickIds().contains(id);
    }
}