package io.github.imazere.slimefunwarfare.combat;

import java.util.Objects;
import java.util.Optional;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.phys.Vec3;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.combat.ProjectileDefinition;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.combat.ProjectileSpawner;

/**
 * Resolves Warfare {@link ProjectileDefinition}s and spawns tagged arrows via core
 * {@link ProjectileSpawner}.
 */
public final class WarfareProjectileBridge {
    private WarfareProjectileBridge() {}

    public static Optional<ProjectileDefinition> resolve(SlimefunApi api, SlimefunItemId id) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(id, "id");
        return api.combat().getProjectile(id);
    }

    /** NBT key written onto spawned projectiles ({@link ProjectileSpawner#NBT_PROJECTILE_ID}). */
    public static String nbtKey() {
        return ProjectileSpawner.NBT_PROJECTILE_ID;
    }

    public static Optional<Arrow> spawnFromShooter(
            SlimefunApi api, ServerLevel level, LivingEntity shooter, SlimefunItemId projectileId) {
        return resolve(api, projectileId).map(def -> ProjectileSpawner.spawnFromShooter(level, shooter, def));
    }

    public static Optional<Arrow> spawn(
            SlimefunApi api,
            ServerLevel level,
            LivingEntity owner,
            SlimefunItemId projectileId,
            double x,
            double y,
            double z,
            Vec3 direction) {
        return resolve(api, projectileId)
                .map(def -> ProjectileSpawner.spawn(level, owner, def, x, y, z, direction));
    }
}
