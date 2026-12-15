package io.github.imazere.supreme.gameplay;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Mob collector tool + mob tech collector machine — pending mobtech grant queue (not interact flags). */
public final class SupremeMobCollectionRuntime {
    private static final AtomicReference<SlimefunItemId> pending = new AtomicReference<>();

    private SupremeMobCollectionRuntime() {}

    /** Player used a mob collector tool on a mob kill (bridge supplies entity kind later). */
    public static void recordMobSample(String entityKind) {
        pending.set(mapEntity(entityKind));
    }

    public static void recordMobSample(SlimefunItemId mobTech) {
        pending.set(mobTech);
    }

    /** Returns and clears the next pending mobtech output for collector machines. */
    public static Optional<SlimefunItemId> pollPendingMobTech() {
        return Optional.ofNullable(pending.getAndSet(null));
    }

    public static Optional<SlimefunItemId> peekPendingMobTech() {
        return Optional.ofNullable(pending.get());
    }

    private static SlimefunItemId mapEntity(String kind) {
        String k = kind == null ? "" : kind.toLowerCase();
        if (k.contains("bee")) {
            return SupremeMobTech.MT_SimpleBee0;
        }
        if (k.contains("golem")) {
            return SupremeMobTech.MT_SimpleGolem0;
        }
        return SupremeMobTech.MT_SimpleZombie0;
    }
}