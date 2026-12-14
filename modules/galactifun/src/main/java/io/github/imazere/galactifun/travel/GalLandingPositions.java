package io.github.imazere.galactifun.travel;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;

/** Safe rocket landing at surface or on a placed landing hatch. */
public final class GalLandingPositions {
    public record Landing(BlockPos feet, boolean viaHatch, BlockPos hatchBase) {}

    private GalLandingPositions() {}

    public static Landing resolve(ServerLevel level, String dimensionId) {
        Optional<BlockPos> hatch = findHatch(dimensionId);
        if (hatch.isPresent()) {
            return new Landing(hatch.get().above(), true, hatch.get());
        }
        int x = 0;
        int z = 0;
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
        BlockPos feet = new BlockPos(x, Math.max(y + 1, level.getMinY() + 2), z);
        return new Landing(feet, false, feet);
    }

    private static Optional<BlockPos> findHatch(String dimensionId) {
        for (PlacedMachine placed : Slimefun.api().worldMachines().all()) {
            if (!Machines.LANDING_HATCH.equals(placed.itemId())) {
                continue;
            }
            MachineLocation loc = placed.location();
            if (loc.dimension().filter(dimensionId::equals).isEmpty()) {
                continue;
            }
            if (loc.x().isEmpty() || loc.y().isEmpty() || loc.z().isEmpty()) {
                continue;
            }
            return Optional.of(
                    new BlockPos(loc.x().getAsInt(), loc.y().getAsInt(), loc.z().getAsInt()));
        }
        return Optional.empty();
    }

    public static boolean isSolidSurface(ServerLevel level, BlockPos feet) {
        BlockState below = level.getBlockState(feet.below());
        return below.canOcclude() && !below.isAir();
    }
}