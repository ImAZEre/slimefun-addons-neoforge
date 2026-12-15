package io.github.imazere.infinityexpansion.tools;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.slimefun.api.combat.DamageContext;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Infinity shield damage rejection via {@link DamageContext#cancel()}. */
public final class IeInfinityShield {
    private static final ConcurrentHashMap<UUID, SlimefunItemId> OFFHAND =
            new ConcurrentHashMap<>();
    private static final ThreadLocal<UUID> PRIMED_DEFENDER = new ThreadLocal<>();

    private IeInfinityShield() {}

    public static void primeDefender(UUID defenderId) {
        if (defenderId != null) {
            PRIMED_DEFENDER.set(defenderId);
        }
    }

    public static void clearPrime() {
        PRIMED_DEFENDER.remove();
    }

    /** Test hook: mark defender as blocking with infinity shield in offhand. */
    public static void setBlockingOffhand(UUID defenderId, boolean blocking) {
        if (blocking) {
            OFFHAND.put(defenderId, Gear.INFINITY_SHIELD);
        } else {
            OFFHAND.remove(defenderId);
        }
    }

    public static boolean tryBlock(DamageContext context) {
        if (context.isCanceled()) {
            return false;
        }
        UUID target = context.targetId();
        UUID primed = PRIMED_DEFENDER.get();
        if (OFFHAND.containsKey(target) || (primed != null && primed.equals(target))) {
            context.cancel();
            return true;
        }
        return false;
    }

    public static boolean isInfinityShield(Optional<SlimefunItemId> id) {
        return id.filter(Gear.INFINITY_SHIELD::equals).isPresent();
    }
}