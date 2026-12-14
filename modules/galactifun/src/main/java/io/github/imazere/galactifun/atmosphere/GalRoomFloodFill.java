package io.github.imazere.galactifun.atmosphere;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

/** Upstream {@code Util#floodFill} for sealed-room detection. */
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
                if (visited.contains(next)) {
                    continue;
                }
                BlockState state = level.getBlockState(next);
                if (isBarrier(state)) {
                    continue;
                }
                visited.add(next);
                queue.addLast(next);
            }
        }
        return Optional.of(visited);
    }

    private static boolean isBarrier(BlockState state) {
        return state.canOcclude() && !state.isAir();
    }
}