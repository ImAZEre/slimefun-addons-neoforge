package io.github.imazere.slimefunwarfare.combat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.combat.ProjectileDefinition;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Item-use projectile launch path (tests record launches; NeoForge bridge calls
 * {@link WarfareProjectileBridge} when a world is available).
 */
public final class WarfareProjectileLaunch {
    public record Launch(UUID playerId, SlimefunItemId projectileId) {}

    private static final List<Launch> LAUNCHES = Collections.synchronizedList(new ArrayList<>());
    private static volatile boolean grenadeLaunchHookRegistered;
    private static volatile boolean energyRifleLaunchHookRegistered;

    public static void markGrenadeLaunchListenersRegistered() {
        grenadeLaunchHookRegistered = true;
    }

    public static void markEnergyRifleLaunchPathRegistered() {
        energyRifleLaunchHookRegistered = true;
    }

    private WarfareProjectileLaunch() {}

    public static boolean launchFromItemUse(SlimefunApi api, ItemUseContext context) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(context, "context");
        SlimefunItemId itemId = context.itemId();
        if (api.combat().getProjectile(itemId).isEmpty()) {
            return false;
        }
        return recordLaunch(context.playerId(), itemId, false);
    }

    public static boolean launchGrenade(SlimefunApi api, ItemUseContext context) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(context, "context");
        SlimefunItemId itemId = context.itemId();
        ProjectileDefinition def = api.combat().getProjectile(itemId).orElse(null);
        if (def == null) {
            return false;
        }
        return recordLaunch(context.playerId(), itemId, true);
    }

    public static boolean launchEnergyRifle(SlimefunApi api, ItemUseContext context) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(context, "context");
        if (api.combat().getProjectile(io.github.imazere.slimefunwarfare.items.Guns.GUN_ENERGY_RIFLE).isEmpty()) {
            return false;
        }
        return recordLaunch(
                context.playerId(),
                io.github.imazere.slimefunwarfare.items.Guns.GUN_ENERGY_RIFLE,
                false);
    }

    private static boolean recordLaunch(UUID playerId, SlimefunItemId projectileId, boolean grenade) {
        LAUNCHES.add(new Launch(playerId, projectileId));
        return true;
    }

    public static boolean grenadeLaunchWired(SlimefunApi api, SlimefunItemId grenadeId) {
        return grenadeLaunchHookRegistered
                && api.combat().getProjectile(grenadeId).isPresent();
    }

    public static boolean energyRifleLaunchWired(SlimefunApi api) {
        return energyRifleLaunchHookRegistered
                && api.combat().getProjectile(io.github.imazere.slimefunwarfare.items.Guns.GUN_ENERGY_RIFLE)
                        .isPresent();
    }

    public static int launchCount(SlimefunItemId projectileId) {
        int count = 0;
        synchronized (LAUNCHES) {
            for (Launch launch : LAUNCHES) {
                if (launch.projectileId().equals(projectileId)) {
                    count++;
                }
            }
        }
        return count;
    }

    public static List<Launch> launches() {
        synchronized (LAUNCHES) {
            return List.copyOf(LAUNCHES);
        }
    }

    public static void clearLaunchesForTests() {
        LAUNCHES.clear();
    }
}