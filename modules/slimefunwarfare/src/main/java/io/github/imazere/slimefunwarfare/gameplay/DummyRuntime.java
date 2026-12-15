package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;

/** Training dummy spawn, damage report, and remove-on-use. */
public final class DummyRuntime {
    public record DummyInstance(UUID owner, UUID dummyId, int reportedDamage) {}

    private static final Map<UUID, DummyInstance> ACTIVE = new ConcurrentHashMap<>();
    private static final AtomicInteger DAMAGE_REPORTS = new AtomicInteger();
    private static volatile boolean wired;

    private DummyRuntime() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Melee.DUMMY, ctx -> onItemUse(ctx));
        wired = true;
    }

    private static boolean onItemUse(ItemUseContext ctx) {
        wired = true;
        UUID player = ctx.playerId();
        DummyInstance existing = ACTIVE.get(player);
        if (existing != null) {
            ACTIVE.remove(player);
            return true;
        }
        UUID dummyId = UUID.randomUUID();
        ACTIVE.put(player, new DummyInstance(player, dummyId, 0));
        return true;
    }

    public static void reportDamage(UUID owner, int damage) {
        if (owner == null || damage <= 0) {
            return;
        }
        DummyInstance inst = ACTIVE.get(owner);
        if (inst == null) {
            return;
        }
        ACTIVE.put(owner, new DummyInstance(owner, inst.dummyId(), damage));
        DAMAGE_REPORTS.incrementAndGet();
    }

    public static boolean hasSpawned(UUID owner) {
        return ACTIVE.containsKey(owner);
    }

    public static int lastReportedDamage(UUID owner) {
        DummyInstance inst = ACTIVE.get(owner);
        return inst == null ? 0 : inst.reportedDamage();
    }

    public static int damageReportCount() {
        return DAMAGE_REPORTS.get();
    }

    public static boolean isWired(AddonListenerRegistry listeners) {
        return wired;
    }

    public static void clearForTests() {
        ACTIVE.clear();
        DAMAGE_REPORTS.set(0);
    }
}