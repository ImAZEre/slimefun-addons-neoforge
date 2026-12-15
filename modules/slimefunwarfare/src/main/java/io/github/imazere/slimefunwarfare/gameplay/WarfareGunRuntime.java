package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.combat.WarfareProjectileLaunch;
import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefun.api.SlimefunApi;

public final class WarfareGunRuntime {
    private WarfareGunRuntime() {}

    public static boolean pistolWired(SlimefunApi api) {
        return api.combat().getProjectile(Ammo.IRON_BULLET).isPresent()
                && api.listeners().itemUseListeners(Guns.GUN_PISTOL).orElse(java.util.List.of()).size() > 0
                && WarfareGunState.COOLDOWN_MS > 0;
    }

    public static boolean energyRifleWired(SlimefunApi api) {
        return api.combat().getProjectile(Guns.GUN_ENERGY_RIFLE).isPresent()
                && api.listeners().itemUseListeners(Guns.GUN_ENERGY_RIFLE).orElse(java.util.List.of()).size() > 0
                && PowerSuitEnergy.energyRifleDrainWired()
                && WarfareProjectileLaunch.energyRifleLaunchWired(api);
    }
}