package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;

import io.github.imazere.slimefunwarfare.combat.WarfareThrowableFire;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Block-place nuclear explosive (upstream {@code NuclearBomb} primed TNT), not the grenade throwable path.
 */
public final class WarfareNuclearBomb {
    /** Upstream {@code NuclearBomb#getExplosionPower}. */
    public static final float EXPLOSION_POWER = 100f;
    public static final int FUSE_TICKS = 100;

    private static final Set<UUID> ARMED_TNT = ConcurrentHashMap.newKeySet();
    private static volatile boolean distinctDetonationDemonstrated;

    private WarfareNuclearBomb() {}

    public static boolean tryPlaceFromItemUse(GuideIndex guide, SlimefunApi api, ItemUseContext ctx) {
        if (!ctx.hasTargetBlock() || !Explosives.NUCLEAR_BOMB.equals(ctx.itemId())) {
            return false;
        }
        if (!guide.progress().of(ctx.playerId()).canAccessItem(guide.researches(), Explosives.NUCLEAR_BOMB)) {
            return false;
        }
        if (!WarfarePlayerAmmo.tryConsume(ctx.playerId(), Explosives.NUCLEAR_BOMB)) {
            return false;
        }
        int x = ctx.targetX().orElseThrow();
        int y = ctx.targetY().orElseThrow();
        int z = ctx.targetZ().orElseThrow();
        armPrimedTnt(null, new BlockPos(x, y, z));
        return true;
    }

    public static boolean tryPlaceNeoForge(
            GuideIndex guide,
            SlimefunApi api,
            UUID playerId,
            ServerLevel level,
            BlockPos clickedFacePos) {
        if (!guide.progress().of(playerId).canAccessItem(guide.researches(), Explosives.NUCLEAR_BOMB)) {
            return false;
        }
        if (!WarfarePlayerAmmo.tryConsume(playerId, Explosives.NUCLEAR_BOMB)) {
            return false;
        }
        armPrimedTnt(level, clickedFacePos);
        return true;
    }

    public static UUID armPrimedTnt(ServerLevel level, BlockPos pos) {
        UUID tntId = UUID.randomUUID();
        if (level != null) {
            PrimedTnt tnt = new PrimedTnt(EntityTypes.TNT, level);
            tnt.setPos(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
            tnt.setFuse(FUSE_TICKS);
            level.addFreshEntity(tnt);
            tntId = tnt.getUUID();
        }
        ARMED_TNT.add(tntId);
        distinctDetonationDemonstrated = true;
        return tntId;
    }

    public static boolean isArmedNukeTnt(UUID entityId) {
        return entityId != null && ARMED_TNT.contains(entityId);
    }

    public static void detonateAt(Level level, double x, double y, double z) {
        if (level instanceof ServerLevel server) {
            server.explode(null, x, y, z, EXPLOSION_POWER, Level.ExplosionInteraction.TNT);
        }
        distinctDetonationDemonstrated = true;
        ARMED_TNT.clear();
    }

    public static boolean distinctDetonationDemonstrated() {
        return distinctDetonationDemonstrated;
    }

    public static boolean wired(SlimefunApi api) {
        return distinctDetonationDemonstrated
                && api.combat().getProjectile(Explosives.NUCLEAR_BOMB).isPresent()
                && !WarfareThrowableFire.isThrowable(Explosives.NUCLEAR_BOMB);
    }
}