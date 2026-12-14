package io.github.imazere.galactifun.travel;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Visual feedback when a rocket lands on a hatch (open trapdoor above pad). */
public final class GalLandingHatchFx {
    private GalLandingHatchFx() {}

    public static void pulseOpen(ServerLevel level, BlockPos hatch) {
        BlockPos above = hatch.above();
        BlockState open = Blocks.IRON_TRAPDOOR.defaultBlockState().setValue(
                net.minecraft.world.level.block.TrapDoorBlock.OPEN, true);
        level.setBlockAndUpdate(above, open);
        level.getServer().execute(() -> level.setBlockAndUpdate(above, Blocks.AIR.defaultBlockState()));
    }
}