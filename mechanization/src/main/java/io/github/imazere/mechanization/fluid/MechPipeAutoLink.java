package io.github.imazere.mechanization.fluid;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.slimefun.api.fluid.FluidNetwork;
import io.github.imazere.slimefun.api.fluid.FluidPipeProperties;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;

/**
 * Links adjacent placed Mechanization fluid tanks / pipes with typed
 * {@link FluidPipeProperties#PIPE} / {@link FluidPipeProperties#PRESSURIZED} edges.
 *
 * <p>Call after place (or on block interact) so in-world BE tanks participate in
 * {@link FluidNetwork#transferAlongPath} / {@link FluidNetwork#transferWithPressure}.
 */
public final class MechPipeAutoLink {
    private static final int[][] OFFSETS = {
        {1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}
    };

    private MechPipeAutoLink() {}

    /** True when this id is a Mechanization fluid network node. */
    public static boolean isFluidNode(SlimefunItemId id) {
        Objects.requireNonNull(id, "id");
        return id.equals(Machines.WOODEN_FLUID_TANK)
                || id.equals(Machines.HARDENED_FLUID_TANK)
                || id.equals(Machines.PRESSURIZED_FLUID_TANK)
                || id.equals(Machines.FLUID_PIPE)
                || id.equals(Machines.FLUID_PIPE_X2);
    }

    /**
     * Connects {@code location} to each orthogonal neighbor that is also a placed fluid node.
     *
     * @return number of new or refreshed edges
     */
    public static int linkNeighbors(WorldMachineTracker tracker, MachineLocation location) {
        Objects.requireNonNull(tracker, "tracker");
        Objects.requireNonNull(location, "location");
        Optional<PlacedMachine> self = tracker.get(location);
        if (self.isEmpty() || self.get().fluidTankId().isEmpty() || !isFluidNode(self.get().itemId())) {
            return 0;
        }
        Optional<String> dimension = location.dimension();
        if (dimension.isEmpty()
                || location.x().isEmpty()
                || location.y().isEmpty()
                || location.z().isEmpty()) {
            return 0;
        }
        int x = location.x().getAsInt();
        int y = location.y().getAsInt();
        int z = location.z().getAsInt();
        UUID selfTank = self.get().fluidTankId().orElseThrow();
        FluidNetwork fluids = tracker.fluids();
        int linked = 0;
        for (int[] offset : OFFSETS) {
            MachineLocation neighborLoc =
                    MachineLocation.of(dimension.get(), x + offset[0], y + offset[1], z + offset[2]);
            Optional<PlacedMachine> neighbor = tracker.get(neighborLoc);
            if (neighbor.isEmpty()
                    || neighbor.get().fluidTankId().isEmpty()
                    || !isFluidNode(neighbor.get().itemId())) {
                continue;
            }
            UUID neighborTank = neighbor.get().fluidTankId().orElseThrow();
            FluidPipeProperties props = propertiesFor(self.get().itemId(), neighbor.get().itemId());
            fluids.connect(selfTank, neighborTank, props);
            linked++;
        }
        return linked;
    }

    /** Rebuilds typed edges for every placed fluid node. */
    public static int linkAll(WorldMachineTracker tracker) {
        Objects.requireNonNull(tracker, "tracker");
        int total = 0;
        for (PlacedMachine machine : tracker.all()) {
            if (isFluidNode(machine.itemId()) && machine.fluidTankId().isPresent()) {
                total += linkNeighbors(tracker, machine.location());
            }
        }
        return total;
    }

    static FluidPipeProperties propertiesFor(SlimefunItemId a, SlimefunItemId b) {
        if (a.equals(Machines.PRESSURIZED_FLUID_TANK)
                || b.equals(Machines.PRESSURIZED_FLUID_TANK)
                || a.equals(Machines.FLUID_PIPE_X2)
                || b.equals(Machines.FLUID_PIPE_X2)) {
            return FluidPipeProperties.PRESSURIZED;
        }
        return FluidPipeProperties.PIPE;
    }
}
