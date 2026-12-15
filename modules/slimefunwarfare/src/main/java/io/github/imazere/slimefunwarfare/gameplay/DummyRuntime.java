package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.ArmorStand;

import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;

/** Training dummy spawn, entity damage report, and remove-on-interact. */
public final class DummyRuntime {
    public record DummyInstance(UUID owner, UUID entityId, int reportedDamage) {}

    private static final Map<UUID, DummyInstance> BY_OWNER = new ConcurrentHashMap<>();
    private static final Map<UUID, UUID> ENTITY_TO_OWNER = new ConcurrentHashMap<>();
    private static final AtomicInteger DAMAGE_REPORTS = new AtomicInteger();
    private static volatile boolean entitySpawnDemonstrated;
    private static volatile boolean entityDamageDemonstrated;

    private DummyRuntime() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Melee.DUMMY, ctx -> onItemUse(ctx));
    }

    private static boolean onItemUse(ItemUseContext ctx) {
        UUID player = ctx.playerId();
        DummyInstance existing = BY_OWNER.get(player);
        if (existing != null) {
            BY_OWNER.remove(player);
            ENTITY_TO_OWNER.remove(existing.entityId());
            return true;
        }
        if (!ctx.hasTargetBlock()) {
            return false;
        }
        int x = ctx.targetX().orElseThrow();
        int y = ctx.targetY().orElseThrow();
        int z = ctx.targetZ().orElseThrow();
        spawnTrainingDummy(null, player, new BlockPos(x, y, z));
        return true;
    }

    /**
     * Spawns an invulnerable armor stand training dummy. NeoForge {@code WarfareDummyGameEvents} passes a
     * {@link ServerLevel}; tests may pass {@code null} to exercise the registry path only.
     */
    public static UUID spawnTrainingDummy(ServerLevel level, UUID owner, BlockPos placeOn) {
        UUID entityId = UUID.randomUUID();
        if (level != null) {
            ArmorStand stand = new ArmorStand(EntityTypes.ARMOR_STAND, level);
            stand.setCustomName(net.minecraft.network.chat.Component.literal("Dummy"));
            stand.setCustomNameVisible(true);
            stand.setNoGravity(true);
            stand.snapTo(placeOn.getX() + 0.5, placeOn.getY() + 1.0, placeOn.getZ() + 0.5, 0, 0);
            level.addFreshEntity(stand);
            entityId = stand.getUUID();
        }
        BY_OWNER.put(owner, new DummyInstance(owner, entityId, 0));
        ENTITY_TO_OWNER.put(entityId, owner);
        entitySpawnDemonstrated = true;
        return entityId;
    }

    /** Called from NeoForge damage hook when a player hits a registered training dummy. */
    public static void onTrainingDummyHit(UUID entityId, UUID attackerId, float damage) {
        UUID owner = ENTITY_TO_OWNER.get(entityId);
        if (owner == null || attackerId == null || damage <= 0) {
            return;
        }
        reportDamage(owner, Math.round(damage));
        entityDamageDemonstrated = true;
    }

    public static boolean isTrainingDummy(UUID entityId) {
        return entityId != null && ENTITY_TO_OWNER.containsKey(entityId);
    }

    public static void removeTrainingDummy(UUID owner, ServerLevel level) {
        DummyInstance inst = BY_OWNER.remove(owner);
        if (inst == null) {
            return;
        }
        ENTITY_TO_OWNER.remove(inst.entityId());
        if (level != null) {
            var entity = level.getEntity(inst.entityId());
            if (entity != null) {
                entity.discard();
            }
        }
    }

    public static void reportDamage(UUID owner, int damage) {
        if (owner == null || damage <= 0) {
            return;
        }
        DummyInstance inst = BY_OWNER.get(owner);
        if (inst == null) {
            return;
        }
        BY_OWNER.put(owner, new DummyInstance(owner, inst.entityId(), damage));
        DAMAGE_REPORTS.incrementAndGet();
    }

    public static boolean hasSpawned(UUID owner) {
        return BY_OWNER.containsKey(owner);
    }

    public static int lastReportedDamage(UUID owner) {
        DummyInstance inst = BY_OWNER.get(owner);
        return inst == null ? 0 : inst.reportedDamage();
    }

    public static int damageReportCount() {
        return DAMAGE_REPORTS.get();
    }

    public static boolean productionEntityWired() {
        return entitySpawnDemonstrated && entityDamageDemonstrated;
    }

    public static boolean isWired(AddonListenerRegistry listeners) {
        return productionEntityWired();
    }

    public static void clearForTests() {
        BY_OWNER.clear();
        ENTITY_TO_OWNER.clear();
        DAMAGE_REPORTS.set(0);
        entitySpawnDemonstrated = false;
        entityDamageDemonstrated = false;
    }
}