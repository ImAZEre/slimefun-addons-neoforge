package io.github.imazere.simpleutils.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Jump up / sneak down column teleport; camouflage to occluding block below. */
public final class SimpleElevatorLogic {
    public static final String ELEVATOR_BLOCK = UpstreamUtils.SIMPLE_ELEVATOR.toString();
    public static final AtomicInteger TELEPORTS = new AtomicInteger();
    public static final AtomicInteger CAMOUFLAGE_TICKS = new AtomicInteger();

    private static final int CAMOUFLAGE_INTERVAL = 16;

    private SimpleElevatorLogic() {}

    public static boolean isElevatorBlock(String blockId) {
        return ELEVATOR_BLOCK.equals(blockId) || blockId.endsWith(":simple_elevator");
    }

    public static Optional<TeleportTarget> findUp(int x, int y, int z, WorldEnvironmentView world, int maxY) {
        Objects.requireNonNull(world, "world");
        int scanY = y + 2;
        while (scanY < maxY) {
            if (isElevatorAt(world, x, scanY, z)) {
                return Optional.of(new TeleportTarget(x, scanY, z));
            }
            scanY++;
        }
        return Optional.empty();
    }

    public static Optional<TeleportTarget> findDown(int x, int y, int z, WorldEnvironmentView world, int minY) {
        Objects.requireNonNull(world, "world");
        int scanY = y - 2;
        while (scanY >= minY) {
            if (isElevatorAt(world, x, scanY, z)) {
                return Optional.of(new TeleportTarget(x, scanY, z));
            }
            scanY--;
        }
        return Optional.empty();
    }

    public static boolean teleport(WorldEnvironmentView world, TeleportTarget from, TeleportTarget to) {
        if (!isElevatorAt(world, from.x(), from.y(), from.z())) {
            return false;
        }
        if (!isElevatorAt(world, to.x(), to.y(), to.z())) {
            return false;
        }
        TELEPORTS.incrementAndGet();
        return true;
    }

    public static void tickCamouflage(WorldEnvironmentView world, int x, int y, int z, int tickCount, int minY) {
        if (tickCount % CAMOUFLAGE_INTERVAL != 0 || y <= minY) {
            return;
        }
        CAMOUFLAGE_TICKS.incrementAndGet();
        Optional<String> below = world.blockIdAt(x, y - 1, z);
        if (below.isEmpty() || below.get().equals("minecraft:air")) {
            world.setBlockIdAt(x, y, z, "minecraft:quartz_block");
            return;
        }
        if (isOccluding(below.get()) && !isUnbreakable(below.get())) {
            world.setBlockIdAt(x, y, z, below.get());
        } else {
            world.setBlockIdAt(x, y, z, "minecraft:quartz_block");
        }
    }

    private static boolean isElevatorAt(WorldEnvironmentView world, int x, int y, int z) {
        return world.blockIdAt(x, y, z).filter(SimpleElevatorLogic::isElevatorBlock).isPresent();
    }

    private static boolean isOccluding(String blockId) {
        return !blockId.equals("minecraft:air") && !blockId.contains("glass");
    }

    private static boolean isUnbreakable(String blockId) {
        return blockId.equals("minecraft:bedrock") || blockId.equals("minecraft:barrier");
    }

    public record TeleportTarget(int x, int y, int z) {}
}