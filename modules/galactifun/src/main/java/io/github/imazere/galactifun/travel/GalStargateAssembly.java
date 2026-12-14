package io.github.imazere.galactifun.travel;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.bridge.multiblock.LevelStructureWorldView;

/** Upstream {@code StargateController} YZ ring + portal layout. */
public final class GalStargateAssembly {
    public static final int[][] RING_OFFSETS = {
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

    private static final int[][] PORTAL_OFFSETS;

    static {
        List<int[]> portal = new ArrayList<>();
        portal.add(new int[] {1, -1});
        portal.add(new int[] {1, 0});
        portal.add(new int[] {1, 1});
        for (int y = 2; y <= 4; y++) {
            for (int z = -2; z <= 2; z++) {
                portal.add(new int[] {y, z});
            }
        }
        portal.add(new int[] {5, -1});
        portal.add(new int[] {5, 0});
        portal.add(new int[] {5, 1});
        PORTAL_OFFSETS = portal.toArray(int[][]::new);
    }

    private GalStargateAssembly() {}

    public static boolean isComplete(LevelStructureWorldView view, int x, int y, int z) {
        for (int[] offset : RING_OFFSETS) {
            if (view.blockIdAt(x, y + offset[0], z + offset[1]).filter(GalStargateAssembly::isRing).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static List<BlockPos> ringPositions(BlockPos controller) {
        List<BlockPos> out = new ArrayList<>(RING_OFFSETS.length);
        for (int[] offset : RING_OFFSETS) {
            out.add(controller.offset(0, offset[0], offset[1]));
        }
        return List.copyOf(out);
    }

    public static List<BlockPos> portalPositions(BlockPos controller) {
        List<BlockPos> out = new ArrayList<>(PORTAL_OFFSETS.length);
        for (int[] offset : PORTAL_OFFSETS) {
            out.add(controller.offset(0, offset[0], offset[1]));
        }
        return List.copyOf(out);
    }

    private static boolean isRing(String blockId) {
        return Machines.STARGATE_RING.path().equals(blockId);
    }
}
