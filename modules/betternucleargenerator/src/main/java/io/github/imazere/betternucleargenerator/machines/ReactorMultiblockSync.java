package io.github.imazere.betternucleargenerator.machines;

import java.util.Optional;
import java.util.OptionalInt;

import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.multiblock.MatchedMultiblock;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockMatcher;
import io.github.imazere.slimefun.api.multiblock.StructureWorldView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;
import io.github.imazere.slimefun.bridge.multiblock.LevelStructureWorldView;
import io.github.imazere.slimefun.bridge.world.LevelWorldEnvironmentView;

/** Gates {@link ReactorCoreLogic} on upstream reactor shell validation. */
public final class ReactorMultiblockSync {
    private ReactorMultiblockSync() {}

    public static boolean isComplete(
            SlimefunApi api, MachineLocation origin, Optional<WorldEnvironmentView> environment) {
        Optional<MultiblockDefinition> definition =
                api.multiblocks().get(UpstreamReactor.REACTOR_CORE);
        if (definition.isEmpty()) {
            return false;
        }
        Optional<BlockCoords> coords = blockCoords(origin);
        if (coords.isEmpty()) {
            return false;
        }
        Optional<StructureWorldView> world = worldView(environment);
        if (world.isEmpty()) {
            return false;
        }
        Optional<MatchedMultiblock> matched =
                MultiblockMatcher.match(
                        definition.get(),
                        world.get(),
                        coords.get().x(),
                        coords.get().y(),
                        coords.get().z());
        return matched.isPresent();
    }

    private static Optional<StructureWorldView> worldView(Optional<WorldEnvironmentView> environment) {
        if (environment.isEmpty()) {
            return Optional.empty();
        }
        WorldEnvironmentView view = environment.get();
        if (view instanceof LevelWorldEnvironmentView levelView) {
            return Optional.of(new LevelStructureWorldView(levelView.level()));
        }
        return Optional.empty();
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