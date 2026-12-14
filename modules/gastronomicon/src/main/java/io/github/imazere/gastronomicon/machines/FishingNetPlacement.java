package io.github.imazere.gastronomicon.machines;

import java.util.Optional;

import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.world.FluidKind;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Upstream fishing nets require water adjacent to the placed block. */
public final class FishingNetPlacement {
    private FishingNetPlacement() {}

    public static boolean canProduce(MachineLocation location, Optional<WorldEnvironmentView> environment) {
        if (location.dimension().filter("prototype"::equals).isPresent()) {
            return true;
        }
        if (location.x().isEmpty() || location.y().isEmpty() || location.z().isEmpty()) {
            return false;
        }
        int x = location.x().getAsInt();
        int y = location.y().getAsInt();
        int z = location.z().getAsInt();
        return environment.map(env -> env.countAdjacentFluid(x, y, z, FluidKind.WATER) > 0).orElse(false);
    }
}