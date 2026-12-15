package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.combat.WarfareGunFire;
import io.github.imazere.slimefunwarfare.combat.WarfareProjectileLaunch;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class WarfareGunRuntime {
    private WarfareGunRuntime() {}

    /** @deprecated use {@link #gunWired(SlimefunApi, SlimefunItemId)} */
    @Deprecated
    public static boolean pistolWired(SlimefunApi api) {
        return gunWired(api, Guns.GUN_PISTOL);
    }

    /** @deprecated use {@link #gunWired(SlimefunApi, SlimefunItemId)} */
    @Deprecated
    public static boolean energyRifleWired(SlimefunApi api) {
        return gunWired(api, Guns.GUN_ENERGY_RIFLE);
    }

    public static boolean gunWired(SlimefunApi api, SlimefunItemId gun) {
        return WarfareGunFire.gunWired(api, gun);
    }

    public static boolean allGunsWired(SlimefunApi api) {
        for (SlimefunItemId gun : Guns.allFillable()) {
            if (!gunWired(api, gun)) {
                return false;
            }
        }
        return WarfareProjectileLaunch.energyRifleLaunchWired(api);
    }
}