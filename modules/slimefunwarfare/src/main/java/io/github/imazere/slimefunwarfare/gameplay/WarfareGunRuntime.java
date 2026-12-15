package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefun.api.SlimefunApi;

public final class WarfareGunRuntime {
    private WarfareGunRuntime() {}

    public static boolean isWired(SlimefunApi api) {
        return api.combat().getProjectile(Ammo.IRON_BULLET).isPresent()
                && api.combat().getProjectile(Guns.GUN_ENERGY_RIFLE).isPresent()
                && WarfareGunState.COOLDOWN_MS > 0;
    }
}