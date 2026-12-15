package io.github.imazere.slimefunwarfare.combat;

import java.util.Objects;
import java.util.UUID;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import io.github.imazere.slimefunwarfare.gameplay.PowerSuitEnergy;
import io.github.imazere.slimefunwarfare.gameplay.WarfareGunState;
import io.github.imazere.slimefunwarfare.gameplay.WarfarePlayerAmmo;
import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Shared gun fire path for API listeners and NeoForge {@link WarfareProjectileEvents}. */
public final class WarfareGunFire {
    private static volatile boolean unifiedFirePathRegistered;

    private WarfareGunFire() {}

    public static void markUnifiedFirePathRegistered() {
        unifiedFirePathRegistered = true;
    }

    public static boolean unifiedFirePathRegistered() {
        return unifiedFirePathRegistered;
    }

    public static SlimefunItemId ammoFor(SlimefunItemId gun) {
        Objects.requireNonNull(gun, "gun");
        if (gun.equals(Guns.GUN_ENERGY_RIFLE)) {
            return null;
        }
        if (gun.equals(Guns.GUN_PISTOL)) {
            return Ammo.IRON_BULLET;
        }
        if (gun.equals(Guns.GUN_REVOLVER)) {
            return Ammo.LEAD_BULLET;
        }
        if (gun.equals(Guns.GUN_MACHINE_GUN) || gun.equals(Guns.GUN_MINIGUN)) {
            return Ammo.LEAD_BULLET;
        }
        if (gun.equals(Guns.GUN_RIFLE) || gun.equals(Guns.GUN_ASSAULT_RIFLE)) {
            return Ammo.DU_BULLET;
        }
        if (gun.equals(Guns.GUN_SHOTGUN)) {
            return Ammo.GOLD_BULLET;
        }
        if (gun.equals(Guns.GUN_SNIPER)) {
            return Ammo.TRINITROBULLETENE_BULLET;
        }
        return Ammo.IRON_BULLET;
    }

    public static SlimefunItemId projectileFor(SlimefunItemId gun) {
        Objects.requireNonNull(gun, "gun");
        if (gun.equals(Guns.GUN_ENERGY_RIFLE)) {
            return Guns.GUN_ENERGY_RIFLE;
        }
        if (gun.equals(Guns.GUN_MACHINE_GUN) || gun.equals(Guns.GUN_MINIGUN)) {
            return Guns.GUN_MACHINE_GUN;
        }
        SlimefunItemId ammo = ammoFor(gun);
        return ammo == null ? Guns.GUN_PISTOL : ammo;
    }

    public static boolean fireFromItemUse(GuideIndex guide, SlimefunApi api, ItemUseContext ctx, SlimefunItemId gun) {
        return fire(guide, api, ctx.playerId(), gun, null, null);
    }

    public static boolean fireNeoForge(
            GuideIndex guide, SlimefunApi api, UUID playerId, SlimefunItemId gun, ServerLevel level, ServerPlayer player) {
        return fire(guide, api, playerId, gun, level, player);
    }

    private static boolean fire(
            GuideIndex guide,
            SlimefunApi api,
            UUID playerId,
            SlimefunItemId gun,
            ServerLevel level,
            LivingEntity shooter) {
        Objects.requireNonNull(guide, "guide");
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(gun, "gun");
        if (!guide.progress().of(playerId).canAccessItem(guide.researches(), gun)) {
            return false;
        }
        if (!WarfareGunState.canFire(playerId, gun)) {
            return false;
        }
        if (gun.equals(Guns.GUN_ENERGY_RIFLE)) {
            if (!PowerSuitEnergy.tryConsumeEnergyRifleShot(playerId)) {
                return false;
            }
        } else {
            SlimefunItemId ammo = ammoFor(gun);
            if (ammo == null || !WarfarePlayerAmmo.tryConsume(playerId, ammo)) {
                return false;
            }
        }
        WarfareGunState.recordFire(playerId);
        SlimefunItemId projectileId = projectileFor(gun);
        if (api.combat().getProjectile(projectileId).isEmpty()) {
            return false;
        }
        markUnifiedFirePathRegistered();
        if (level != null && shooter != null) {
            WarfareProjectileBridge.spawnFromShooter(api, level, shooter, projectileId);
        }
        WarfareProjectileLaunch.recordSpawn(playerId, projectileId, gun.equals(Guns.GUN_ENERGY_RIFLE));
        return true;
    }

    public static boolean gunWired(SlimefunApi api, SlimefunItemId gun) {
        if (!unifiedFirePathRegistered) {
            return false;
        }
        if (api.combat().getProjectile(projectileFor(gun)).isEmpty()) {
            return false;
        }
        if (api.listeners().itemUseListeners(gun).orElse(java.util.List.of()).isEmpty()) {
            return false;
        }
        if (gun.equals(Guns.GUN_ENERGY_RIFLE)) {
            return PowerSuitEnergy.energyRifleDrainWired() && WarfareProjectileLaunch.energyRifleLaunchWired(api);
        }
        SlimefunItemId ammo = ammoFor(gun);
        return ammo != null && WarfarePlayerAmmo.consumePathWired();
    }
}