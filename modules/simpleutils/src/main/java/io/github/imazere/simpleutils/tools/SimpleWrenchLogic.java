package io.github.imazere.simpleutils.tools;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Upstream wrench: cooldown, break energy-net / player-head machines, set block to air when allowed.
 */
public final class SimpleWrenchLogic {
    public static final int COOLDOWN_TICKS = 50;
    public static final AtomicInteger BREAKS = new AtomicInteger();

    private static final Map<UUID, Long> LAST_USE = new ConcurrentHashMap<>();
    private static volatile BreakActor breakActor = SimpleWrenchLogic::logicalBreak;

    @FunctionalInterface
    public interface BreakActor {
        boolean breakBlock(WorldEnvironmentView world, int x, int y, int z);
    }

    private SimpleWrenchLogic() {}

    public static void installBreakActor(BreakActor actor) {
        breakActor = actor == null ? SimpleWrenchLogic::logicalBreak : actor;
    }

    public static void resetForTests() {
        LAST_USE.clear();
        BREAKS.set(0);
    }

    public static boolean onItemUse(SlimefunApi api, ItemUseContext ctx, Optional<WorldEnvironmentView> world) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(ctx, "ctx");
        if (!ctx.hasTargetBlock()) {
            return false;
        }
        if (!canBreakTarget(api, ctx.targetBlockId().orElse(""), null)) {
            return false;
        }
        return applyBreak(ctx.playerId(), world, ctx.targetX().orElseThrow(), ctx.targetY().orElseThrow(), ctx.targetZ().orElseThrow());
    }

    public static boolean onMachineTarget(
            SlimefunApi api,
            ItemUseContext ctx,
            SlimefunItemId placedMachineId,
            Optional<WorldEnvironmentView> world) {
        Objects.requireNonNull(placedMachineId, "placedMachineId");
        if (!canBreakTarget(api, ctx.targetBlockId().orElse(""), placedMachineId)) {
            return false;
        }
        return applyBreak(ctx.playerId(), world, ctx.targetX().orElseThrow(), ctx.targetY().orElseThrow(), ctx.targetZ().orElseThrow());
    }

  public static boolean canBreakTarget(SlimefunApi api, String targetBlockId, SlimefunItemId placedMachineId) {
        if (isPlayerHead(targetBlockId)) {
            return true;
        }
        if (placedMachineId != null && isEnergyMachine(api, placedMachineId)) {
            return true;
        }
        return false;
    }

    public static boolean isEnergyMachine(SlimefunApi api, SlimefunItemId machineId) {
        Optional<MachineDefinition> def = api.machineDefinitions().get(machineId);
        return def.isPresent() && def.get().hasEnergy();
    }

    public static boolean isPlayerHead(String blockId) {
        return "minecraft:player_head".equals(blockId) || "minecraft:player_wall_head".equals(blockId);
    }

    private static boolean applyBreak(UUID playerId, Optional<WorldEnvironmentView> world, int x, int y, int z) {
        long now = System.nanoTime();
        Long last = LAST_USE.get(playerId);
        if (last != null && now - last < COOLDOWN_TICKS * 1_000_000L) {
            return false;
        }
        LAST_USE.put(playerId, now);
        boolean broke = breakActor.breakBlock(world.orElse(null), x, y, z);
        if (broke) {
            BREAKS.incrementAndGet();
        }
        return broke;
    }

    private static boolean logicalBreak(WorldEnvironmentView world, int x, int y, int z) {
        if (world != null) {
            return world.setBlockIdAt(x, y, z, "minecraft:air");
        }
        return true;
    }
}