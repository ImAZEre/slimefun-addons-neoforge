package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Upstream {@code ForcefieldGenerator}: light barrier up to 64 blocks, 64 J/t when active. */
public final class GalForcefieldGeneratorLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 64L;
    private static final int MAX_STEPS = 64;
    private static final int LIGHT_LEVEL = 6;

    private final MachineLocation location;
    private final EnergyNode energy;

    public GalForcefieldGeneratorLogic(MachineLocation location, EnergyNode energy) {
        this.location = location;
        this.energy = energy;
    }

    public BlockPos origin() {
        return new BlockPos(
                location.x().orElseThrow(),
                location.y().orElseThrow(),
                location.z().orElseThrow());
    }

    public boolean toggle(ServerLevel level) {
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return false;
        }
        BlockPos origin = origin();
        if (runtime.forcefields().isActive(origin)) {
            deactivate(level, runtime, origin);
            return false;
        }
        activateOnPlace(level);
        return true;
    }

    public void activateOnPlace(ServerLevel level) {
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null) {
            return;
        }
        activate(level, runtime, origin());
    }

    private void activate(ServerLevel level, GalactifunRuntime runtime, BlockPos origin) {
        Direction facing = facing(level, origin);
        BlockPos cursor = origin.relative(facing);
        List<BlockPos> placed = new ArrayList<>();
        for (int step = 0; step < MAX_STEPS; step++) {
            BlockState existing = level.getBlockState(cursor);
            if (existing.canOcclude() && !existing.isAir()) {
                break;
            }
            BlockState light =
                    Blocks.LIGHT.defaultBlockState().setValue(BlockStateProperties.LEVEL, LIGHT_LEVEL);
            level.setBlockAndUpdate(cursor, light);
            placed.add(cursor.immutable());
            cursor = cursor.relative(facing);
        }
        if (!placed.isEmpty()) {
            runtime.forcefields().setActive(origin, true, placed);
        }
    }

    public static void deactivate(ServerLevel level, GalactifunRuntime runtime, BlockPos origin) {
        for (BlockPos pos : runtime.forcefields().lights(origin)) {
            if (level.getBlockState(pos).is(Blocks.LIGHT)) {
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            }
        }
        runtime.forcefields().setActive(origin, false, List.of());
    }

    private static Direction facing(ServerLevel level, BlockPos origin) {
        BlockState state = level.getBlockState(origin);
        if (state.hasProperty(BlockStateProperties.FACING)) {
            return state.getValue(BlockStateProperties.FACING);
        }
        if (state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
            return state.getValue(BlockStateProperties.HORIZONTAL_FACING);
        }
        return Direction.NORTH;
    }

    @Override
    public int tick() {
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime == null || location.dimension().isEmpty()) {
            return 0;
        }
        BlockPos origin = origin();
        if (!runtime.forcefields().isActive(origin)) {
            return 0;
        }
        ServerLevel level = resolveLevel(location.dimension().get());
        if (level == null) {
            return 0;
        }
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            deactivate(level, runtime, origin);
            return 1;
        }
        return 1;
    }

    private static ServerLevel resolveLevel(String dimensionId) {
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return null;
        }
        return server.getLevel(
                net.minecraft.resources.ResourceKey.create(
                        net.minecraft.core.registries.Registries.DIMENSION,
                        net.minecraft.resources.Identifier.parse(dimensionId)));
    }
}