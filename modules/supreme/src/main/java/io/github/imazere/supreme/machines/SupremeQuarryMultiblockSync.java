package io.github.imazere.supreme.machines;

import java.util.Optional;
import java.util.OptionalInt;

import net.minecraft.server.level.ServerLevel;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;
import io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView;

/**
 * Quarry FULL bar requires a multiblock shell on a live level (not harness {@code produced()} alone).
 * Minimal gate: quarry BE on {@link LevelWorldEnvironmentView} with an adjacent Supreme generator BE block.
 */
public final class SupremeQuarryMultiblockSync {
    private SupremeQuarryMultiblockSync() {}

    public static boolean isFormed(
            SlimefunApi api, PlacedMachine quarry, Optional<WorldEnvironmentView> environment) {
        if (!(environment.orElse(null) instanceof LevelWorldEnvironmentView levelView)) {
            return false;
        }
        Optional<BlockCoords> origin = blockCoords(quarry.location());
        if (origin.isEmpty()) {
            return false;
        }
        if (!(levelView.level() instanceof ServerLevel level)) {
            return false;
        }
        BlockCoords o = origin.get();
        return isMachineAt(level, o.x() - 1, o.y(), o.z(), Machines.SUPREME_GENERATOR)
                || isMachineAt(level, o.x() + 1, o.y(), o.z(), Machines.SUPREME_GENERATOR);
    }

    private static boolean isMachineAt(ServerLevel level, int x, int y, int z, io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        return apiAt(level, x, y, z)
                .filter(be -> id.equals(be.slimefunId()))
                .isPresent();
    }

    private static Optional<io.github.imazere.slimefun.bridge.machine.MachineBlockEntity> apiAt(
            ServerLevel level, int x, int y, int z) {
        if (!(level.getBlockEntity(new net.minecraft.core.BlockPos(x, y, z))
                instanceof io.github.imazere.slimefun.bridge.machine.MachineBlockEntity machine)) {
            return Optional.empty();
        }
        return Optional.of(machine);
    }

    private static Optional<BlockCoords> blockCoords(MachineLocation origin) {
        OptionalInt y = origin.y();
        OptionalInt x = origin.x();
        OptionalInt z = origin.z();
        if (y.isEmpty() || x.isEmpty() || z.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(new BlockCoords(x.getAsInt(), y.getAsInt(), z.getAsInt()));
    }

    private record BlockCoords(int x, int y, int z) {}
}