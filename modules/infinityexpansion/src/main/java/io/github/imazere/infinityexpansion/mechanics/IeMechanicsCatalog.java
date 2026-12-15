package io.github.imazere.infinityexpansion.mechanics;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Fillable ids with verified real mechanics (independent strict bar). */
public final class IeMechanicsCatalog {
    private static final Set<SlimefunItemId> FULL = new LinkedHashSet<>();

    private IeMechanicsCatalog() {}

    public static void markFull(SlimefunItemId id) {
        if (id != null) {
            FULL.add(id);
        }
    }

    public static void markFull(Iterable<SlimefunItemId> ids) {
        for (SlimefunItemId id : ids) {
            markFull(id);
        }
    }

    public static void markFull(SlimefunItemId... ids) {
        if (ids == null) {
            return;
        }
        for (SlimefunItemId id : ids) {
            markFull(id);
        }
    }

    public static boolean hasFullMechanics(SlimefunItemId id) {
        return id != null && FULL.contains(id);
    }

    public static Set<SlimefunItemId> snapshot() {
        return Collections.unmodifiableSet(FULL);
    }

    public static void clearForTests() {
        FULL.clear();
    }
}