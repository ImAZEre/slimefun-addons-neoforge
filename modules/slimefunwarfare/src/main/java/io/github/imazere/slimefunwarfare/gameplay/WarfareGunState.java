package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Per-player gun cooldown bookkeeping (upstream {@code Gun.java} cadence). */
public final class WarfareGunState {
    public static final long COOLDOWN_MS = 500L;

    private static final Map<UUID, Long> LAST_FIRE = new ConcurrentHashMap<>();

    private WarfareGunState() {}

    public static boolean canFire(UUID player, SlimefunItemId gun) {
        long now = System.currentTimeMillis();
        long cooldown = cooldownFor(gun);
        Long last = LAST_FIRE.get(player);
        return last == null || now - last >= cooldown;
    }

    public static void recordFire(UUID player) {
        LAST_FIRE.put(player, System.currentTimeMillis());
    }

  /** @deprecated use {@link #canFire} + {@link #recordFire} */
    @Deprecated
    public static boolean tryFire(UUID player, SlimefunItemId gun) {
        if (!canFire(player, gun)) {
            return false;
        }
        recordFire(player);
        return true;
    }

    public static long cooldownFor(SlimefunItemId gun) {
        if (gun.equals(Guns.GUN_SNIPER)) {
            return 8000L;
        }
        if (gun.equals(Guns.GUN_MINIGUN)) {
            return 0L;
        }
        if (gun.equals(Guns.GUN_REVOLVER)) {
            return 300L;
        }
        if (gun.equals(Guns.GUN_ENERGY_RIFLE)) {
            return 200L;
        }
        return COOLDOWN_MS;
    }
}