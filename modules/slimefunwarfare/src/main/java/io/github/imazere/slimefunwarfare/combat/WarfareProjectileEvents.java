package io.github.imazere.slimefunwarfare.combat;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.combat.ProjectileDefinition;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.combat.ProjectileSpawner;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;
import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;

/**
 * In-world gun / explosive use → {@link ProjectileSpawner#spawnFromShooter} with NBT tagging.
 */
@EventBusSubscriber(modid = SlimefunWarfare.MOD_ID)
public final class WarfareProjectileEvents {
    private static final Set<SlimefunItemId> GUNS = Set.of(
            Guns.GUN_PISTOL,
            Guns.GUN_REVOLVER,
            Guns.GUN_MACHINE_GUN,
            Guns.GUN_MINIGUN,
            Guns.GUN_RIFLE,
            Guns.GUN_SHOTGUN,
            Guns.GUN_ASSAULT_RIFLE,
            Guns.GUN_SNIPER,
            Guns.GUN_ENERGY_RIFLE);

    private static final Set<SlimefunItemId> THROWABLES = Set.of(Explosives.GRENADE, Explosives.NUCLEAR_BOMB);

    private WarfareProjectileEvents() {}

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        Optional<SlimefunItemId> held =
                LogicalItemStackBridge.fromItemStack(event.getItemStack()).slimefunId();
        if (held.isEmpty()) {
            return;
        }
        SlimefunItemId itemId = held.get();
        if (!GUNS.contains(itemId) && !THROWABLES.contains(itemId)) {
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (!canAccess(player.getUUID(), itemId)) {
            return;
        }

        SlimefunItemId projectileId = projectileFor(itemId);
        Optional<ProjectileDefinition> definition = Slimefun.api().combat().getProjectile(projectileId);
        if (definition.isEmpty()) {
            return;
        }
        ProjectileSpawner.spawnFromShooter(level, player, definition.get());
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
    }

    private static boolean canAccess(UUID playerId, SlimefunItemId itemId) {
        GuideIndex guide = Slimefun.api().guide();
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }

    private static SlimefunItemId projectileFor(SlimefunItemId gunOrThrowable) {
        if (THROWABLES.contains(gunOrThrowable)) {
            return gunOrThrowable;
        }
        if (gunOrThrowable.equals(Guns.GUN_MACHINE_GUN) || gunOrThrowable.equals(Guns.GUN_MINIGUN)) {
            return Guns.GUN_MACHINE_GUN;
        }
        if (gunOrThrowable.equals(Guns.GUN_PISTOL)) {
            return Ammo.IRON_BULLET;
        }
        if (gunOrThrowable.equals(Guns.GUN_REVOLVER)) {
            return Ammo.LEAD_BULLET;
        }
        if (gunOrThrowable.equals(Guns.GUN_RIFLE) || gunOrThrowable.equals(Guns.GUN_ASSAULT_RIFLE)) {
            return Ammo.DU_BULLET;
        }
        if (gunOrThrowable.equals(Guns.GUN_SHOTGUN)) {
            return Ammo.GOLD_BULLET;
        }
        if (gunOrThrowable.equals(Guns.GUN_SNIPER) || gunOrThrowable.equals(Guns.GUN_ENERGY_RIFLE)) {
            return Ammo.TRINITROBULLETENE_BULLET;
        }
        return Ammo.IRON_BULLET;
    }
}
