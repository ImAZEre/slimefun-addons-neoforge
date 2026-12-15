package io.github.imazere.supreme.gameplay;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Mob collector tool + mob tech collector machine — pending mobtech grant queue (not interact flags). */
public final class SupremeMobCollectionRuntime {
    private static final AtomicReference<SlimefunItemId> pending = new AtomicReference<>();

    private SupremeMobCollectionRuntime() {}

    /** Enqueue after a survival mob kill with a collector tool (see {@link SupremeMobKillMapping}). */
    public static void enqueueMobSample(SlimefunItemId mobTech) {
        pending.set(mobTech);
    }

    public static Optional<SlimefunItemId> peekPendingMobTech() {
        return Optional.ofNullable(pending.get());
    }

    public static void clearPendingMobTech() {
        pending.set(null);
    }

}