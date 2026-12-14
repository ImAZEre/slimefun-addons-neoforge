package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

/** Upstream ForcefieldGenerator: facing line of light blocks, at most 64 long. */
public final class GalForcefieldLine {
    public static final int MAX_LENGTH = 64;
    public static final int LIGHT_LEVEL = 6;

    private GalForcefieldLine() {}

    public static List<BlockPos> lights(BlockPos origin, Direction facing, Predicate<BlockPos> blocked) {
        List<BlockPos> out = new ArrayList<>();
        BlockPos next = origin.relative(facing);
        int steps = 0;
        while (!blocked.test(next) && steps < MAX_LENGTH) {
            out.add(next.immutable());
            next = next.relative(facing);
            steps++;
        }
        return List.copyOf(out);
    }
}
