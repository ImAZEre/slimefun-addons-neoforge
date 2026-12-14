package io.github.imazere.galactifun.travel;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.bridge.multiblock.LevelStructureWorldView;

/** Upstream {@code StargateController#isPartOfStargate} ring layout. */
public final class GalStargateAssembly {
    private static final int[][] RING_OFFSETS = {
        {0, 1},
        {0, -1},
        {1, -2},
        {1, 2},
        {5, -2},
        {5, 2},
        {2, 3},
        {3, 3},
        {4, 3},
        {2, -3},
        {3, -3},
        {4, -3},
        {6, -1},
        {6, 0},
        {6, 1}
    };

    private GalStargateAssembly() {}

    public static boolean isComplete(LevelStructureWorldView view, int x, int y, int z) {
        for (int[] offset : RING_OFFSETS) {
            if (view.blockIdAt(x, y + offset[0], z + offset[1]).filter(GalStargateAssembly::isRing).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private static boolean isRing(String blockId) {
        return Machines.STARGATE_RING.path().equals(blockId);
    }
}