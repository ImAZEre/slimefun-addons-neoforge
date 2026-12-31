package io.github.imazere.supreme.bridge;

import java.util.Objects;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;
import io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView;

/** Places a {@link MachineBlockEntity} on the integrated server for independent parity evidence. */
public final class SupremeBlockEntityPlacement {
    private SupremeBlockEntityPlacement() {}

    public static boolean serverAvailable() {
        return ServerLifecycleHooks.getCurrentServer() != null;
    }

    public static Optional<ServerLevel> overworld() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return Optional.empty();
        }
        return Optional.of(server.overworld());
    }

    public static Optional<MachineBlockEntity> placeMachine(SlimefunItemId machineId, MachineLocation location) {
        return overworld().flatMap(level -> placeMachine(level, machineId, location));
    }

    public static Optional<MachineBlockEntity> placeMachine(
            ServerLevel level, SlimefunItemId machineId, MachineLocation location) {
        Optional<MachineBlockEntity> placed = placeAt(level, machineId, location);
        placed.ifPresent(MachineBlockEntity::ensureAttached);
        return placed;
    }

    public static MachineLocation locationOf(ServerLevel level, BlockPos pos) {
        return MachineLocation.of(level.dimension().identifier().toString(), pos.getX(), pos.getY(), pos.getZ());
    }

    public static boolean hasIndependentPlacementEvidence(MachineBlockEntity machine) {
        Optional<PlacedMachine> placed = machine.placed();
        if (placed.isEmpty()) {
            return false;
        }
        if (!(placed.get().environment().orElse(null) instanceof LevelWorldEnvironmentView)) {
            return false;
        }
        return machine.menu().isPresent();
    }

    private static Optional<MachineBlockEntity> placeAt(
            ServerLevel level, SlimefunItemId machineId, MachineLocation location) {
        Objects.requireNonNull(level, "level");
        if (location.dimension().filter(dim -> dim.equals(level.dimension().identifier().toString())).isEmpty()) {
            return Optional.empty();
        }
        if (location.x().isEmpty() || location.y().isEmpty() || location.z().isEmpty()) {
            return Optional.empty();
        }
        return Supreme.getInstance()
                .itemBridge()
                .get(machineId)
                .flatMap(binding -> binding.block().map(holder -> holder.get().defaultBlockState()))
                .flatMap(
                        state -> {
                            BlockPos pos =
                                    new BlockPos(location.x().getAsInt(), location.y().getAsInt(), location.z().getAsInt());
                            if (!level.setBlockAndUpdate(pos, state)) {
                                return Optional.empty();
                            }
                            if (!(state.getBlock() instanceof MachineBlock)) {
                                return Optional.empty();
                            }
                            if (!(level.getBlockEntity(pos) instanceof MachineBlockEntity machine)) {
                                return Optional.empty();
                            }
                            return Optional.of(machine);
                        });
    }
}