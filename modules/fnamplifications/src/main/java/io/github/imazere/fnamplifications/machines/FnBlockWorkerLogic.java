package io.github.imazere.fnamplifications.machines;

import java.util.Objects;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;

public final class FnBlockWorkerLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final SlimefunItemId itemId;
    private MachineLocation location;
    private int progress;
    private int cycles;

    public FnBlockWorkerLogic(
            String name, EnergyNode energy, long energyPerTick, int ticksPerCycle, SlimefunItemId itemId) {
        Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.itemId = Objects.requireNonNull(itemId, "itemId");
    }

    public void bind(MachineLocation location) {
        this.location = location;
    }

    public int cycles() {
        return cycles;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        cycles++;
        performWorldAction();
        return 1;
    }

    private static boolean canBreakTarget(ServerLevel level, BlockPos target, BlockState state) {
        if (state.is(Blocks.BEDROCK)) {
            return false;
        }
        if (state.is(Blocks.BARRIER) || state.is(Blocks.END_PORTAL_FRAME) || state.is(Blocks.REINFORCED_DEEPSLATE)) {
            return false;
        }
        return state.getDestroySpeed(level, target) >= 0f;
    }

    private void performWorldAction() {
        if (location == null) {
            return;
        }
        ServerLevel level = resolveLevel(location);
        if (level == null) {
            return;
        }
        BlockPos base = new BlockPos(location.x().orElse(0), location.y().orElse(64), location.z().orElse(0));
        String path = itemId.path();
        if (path.contains("block_breaker")) {
            BlockPos target = base.below();
            BlockState state = level.getBlockState(target);
            if (!state.isAir() && canBreakTarget(level, target, state)) {
                level.destroyBlock(target, true);
            }
        } else if (path.contains("block_rotator")) {
            BlockPos target = base.below();
            BlockState state = level.getBlockState(target);
            if (!state.isAir() && state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                level.setBlock(target, state.rotate(Rotation.CLOCKWISE_90), 3);
            }
        } else if (path.contains("auto_ladder")) {
            for (Direction dir : Direction.Plane.HORIZONTAL) {
                BlockPos place = base.relative(dir);
                if (level.getBlockState(place).isAir()
                        && Blocks.LADDER.defaultBlockState().canSurvive(level, place)) {
                    level.setBlock(
                            place,
                            Blocks.LADDER
                                    .defaultBlockState()
                                    .setValue(BlockStateProperties.HORIZONTAL_FACING, dir.getOpposite()),
                            3);
                    break;
                }
            }
        }
    }

    private static ServerLevel resolveLevel(MachineLocation origin) {
        var server = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return null;
        }
        String dim = origin.dimension().orElse("minecraft:overworld");
        for (ServerLevel level : server.getAllLevels()) {
            if (level.dimension().identifier().toString().equals(dim)) {
                return level;
            }
        }
        return server.overworld();
    }
}
