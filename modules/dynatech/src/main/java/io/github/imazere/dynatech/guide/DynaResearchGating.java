package io.github.imazere.dynatech.guide;

import java.util.Objects;
import java.util.UUID;

import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Helpers for {@code guide().progress()} unlock checks on DynaTech researched items. */
public final class DynaResearchGating {
    private DynaResearchGating() {}

    public static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        Objects.requireNonNull(guide, "guide");
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(itemId, "itemId");
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
