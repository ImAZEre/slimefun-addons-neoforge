package io.github.imazere.galactifun.atmosphere;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

/** Upstream {@code Util#floodFill} using the impermeable-block set (not occlusion). */
public final class GalRoomFloodFill {
    private static final BlockPos[] NEIGHBORS = {
        BlockPos.ZERO.north(),
        BlockPos.ZERO.south(),
        BlockPos.ZERO.east(),
        BlockPos.ZERO.west(),
        BlockPos.ZERO.above(),
        BlockPos.ZERO.below()
    };

    private GalRoomFloodFill() {}

    public static Optional<Set<BlockPos>> floodFill(ServerLevel level, BlockPos start, int maxBlocks) {
        if (maxBlocks <= 0) {
            return Optional.empty();
        }
        return floodFill(
                start,
                maxBlocks,
                pos -> GalImpermeableBlocks.isImpermeable(level.getBlockState(pos)));
    }

    public static Optional<Set<BlockPos>> floodFill(
            BlockPos start, int maxBlocks, Predicate<BlockPos> impermeable) {
        if (maxBlocks <= 0) {
            return Optional.empty();
        }
        Set<BlockPos> visited = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            if (visited.size() > maxBlocks) {
                return Optional.empty();
            }
            BlockPos current = queue.removeFirst();
            for (BlockPos offset : NEIGHBORS) {
                BlockPos next = current.offset(offset);
                if (visited.contains(next) || queue.contains(next)) {
                    continue;
                }
                if (impermeable.test(next)) {
                    continue;
                }
                visited.add(next);
                queue.addLast(next);
            }
        }
        return Optional.of(visited);
    }
}
