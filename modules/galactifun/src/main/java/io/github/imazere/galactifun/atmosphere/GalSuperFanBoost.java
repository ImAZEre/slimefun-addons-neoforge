package io.github.imazere.galactifun.atmosphere;

import java.util.function.Predicate;

import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Upstream Super Fan: each of 8 horizontal neighbours adds (int)(range * 0.15) sequentially. */
public final class GalSuperFanBoost {
    private static final int[][] SURROUNDING = {
        {0, -1}, {1, -1}, {1, 0}, {1, 1}, {0, 1}, {-1, 1}, {-1, 0}, {-1, -1}
    };

    private GalSuperFanBoost() {}

    public static int boostedRange(int base, int adjacentFans) {
        int range = base;
        int fans = Math.max(0, adjacentFans);
        for (int i = 0; i < fans; i++) {
            range += (int) (range * 0.15);
        }
        return range;
    }

    public static int countAdjacentFans(MachineLocation origin, Predicate<MachineLocation> isFan) {
        var dim = origin.dimension();
        var x = origin.x();
        var y = origin.y();
        var z = origin.z();
        if (dim.isEmpty() || x.isEmpty() || y.isEmpty() || z.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (int[] offset : SURROUNDING) {
            MachineLocation neighbor =
                    MachineLocation.of(dim.get(), x.getAsInt() + offset[0], y.getAsInt(), z.getAsInt() + offset[1]);
            if (isFan.test(neighbor)) {
                count++;
            }
        }
        return count;
    }
}
