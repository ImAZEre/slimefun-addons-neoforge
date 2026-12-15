package io.github.imazere.slimefunwarfare.combat;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;

import io.github.imazere.slimefunwarfare.gameplay.WarfarePlayerAmmo;
import io.github.imazere.slimefunwarfare.items.ChemicalGrenades;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Grenade / throwable launch (chemical payload id = item id). */
public final class WarfareThrowableFire {
    public static final Set<SlimefunItemId> THROWABLES = Set.of(
            Explosives.GRENADE,
            Explosives.NUCLEAR_BOMB,
            ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE,
            ChemicalGrenades.AZIDOAZIDE_AZIDE_GRENADE,
            ChemicalGrenades.ARSENIC_GRENADE,
            ChemicalGrenades.PYRO_POWDER_GRENADE,
            ChemicalGrenades.THIOACETONE_GRENADE,
            ChemicalGrenades.OSMIUM_DUST_GRENADE);

    private static volatile boolean throwableBridgeRegistered;

    private WarfareThrowableFire() {}

    public static void markThrowableBridgeRegistered() {
        throwableBridgeRegistered = true;
    }

    public static boolean throwableBridgeRegistered() {
        return throwableBridgeRegistered;
    }

    public static boolean isThrowable(SlimefunItemId id) {
        return id != null && THROWABLES.contains(id);
    }

    public static boolean launchFromItemUse(GuideIndex guide, SlimefunApi api, ItemUseContext ctx) {
        return launch(guide, api, ctx.playerId(), ctx.itemId(), null, null);
    }

    public static boolean launchNeoForge(
            GuideIndex guide,
            SlimefunApi api,
            UUID playerId,
            SlimefunItemId throwable,
            ServerLevel level,
            LivingEntity shooter) {
        return launch(guide, api, playerId, throwable, level, shooter);
    }

    private static boolean launch(
            GuideIndex guide,
            SlimefunApi api,
            UUID playerId,
            SlimefunItemId throwable,
            ServerLevel level,
            LivingEntity shooter) {
        Objects.requireNonNull(guide, "guide");
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(throwable, "throwable");
        if (!isThrowable(throwable)) {
            return false;
        }
        if (!guide.progress().of(playerId).canAccessItem(guide.researches(), throwable)) {
            return false;
        }
        if (api.combat().getProjectile(throwable).isEmpty()) {
            return false;
        }
        if (!WarfarePlayerAmmo.tryConsume(playerId, throwable)) {
            return false;
        }
        markThrowableBridgeRegistered();
        WarfareProjectileLaunch.markGrenadeLaunchListenersRegistered();
        if (io.github.imazere.slimefunwarfare.items.Explosives.NUCLEAR_BOMB.equals(throwable)) {
            io.github.imazere.slimefunwarfare.gameplay.WarfareNuclearBomb.markDetonationPathWired();
        }
        if (level != null && shooter != null) {
            WarfareProjectileBridge.spawnFromShooter(api, level, shooter, throwable);
        }
        return WarfareProjectileLaunch.recordSpawn(playerId, throwable, true);
    }

    public static boolean grenadeWired(SlimefunApi api, SlimefunItemId id) {
        return throwableBridgeRegistered
                && THROWABLES.contains(id)
                && api.combat().getProjectile(id).isPresent()
                && WarfarePlayerAmmo.consumePathWired();
    }

    public static boolean emptyGrenadeWired(SlimefunApi api) {
        return grenadeWired(api, Explosives.GRENADE);
    }
}