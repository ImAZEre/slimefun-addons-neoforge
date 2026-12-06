package io.github.imazere.mechanization.energy;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;

/**
 * Links adjacent placed Mechanization energy machines / cables with typed
 * {@link EnergyCableProperties} edges via {@link MechEnergyWiring}.
 */
public final class MechCableAutoLink {
    private static final int[][] OFFSETS = {
        {1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}
    };

    private MechCableAutoLink() {}

    /** True when this id is a Mechanization energy cable. */
    public static boolean isCable(SlimefunItemId id) {
        Objects.requireNonNull(id, "id");
        return id.equals(Machines.COPPER_CABLE)
                || id.equals(Machines.CONDUCTIVE_CABLE)
                || id.equals(Machines.SUPER_CONDUCTIVE_CABLE);
    }

    /** True when a placed machine participates in the energy cable graph. */
    public static boolean isEnergyNode(PlacedMachine machine) {
        Objects.requireNonNull(machine, "machine");
        if (machine.energyId().isEmpty()) {
            return false;
        }
        return isCable(machine.itemId())
                || machine.energy()
                        .map(n -> n.type() == EnergyNodeType.GENERATOR
                                || n.type() == EnergyNodeType.CAPACITOR
                                || n.type() == EnergyNodeType.CONSUMER
                                || n.type() == EnergyNodeType.CONNECTOR)
                        .orElse(false);
    }

    /**
     * Connects {@code location} to each orthogonal energy neighbor.
     *
     * @return number of new or refreshed edges
     */
    public static int linkNeighbors(
            WorldMachineTracker tracker, MechEnergyWiring wiring, MachineLocation location) {
        Objects.requireNonNull(tracker, "tracker");
        Objects.requireNonNull(wiring, "wiring");
        Objects.requireNonNull(location, "location");
        Optional<PlacedMachine> self = tracker.get(location);
        if (self.isEmpty() || !isEnergyNode(self.get())) {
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
        UUID selfEnergy = self.get().energyId().orElseThrow();
        int linked = 0;
        for (int[] offset : OFFSETS) {
            MachineLocation neighborLoc =
                    MachineLocation.of(dimension.get(), x + offset[0], y + offset[1], z + offset[2]);
            Optional<PlacedMachine> neighbor = tracker.get(neighborLoc);
            if (neighbor.isEmpty() || !isEnergyNode(neighbor.get())) {
                continue;
            }
            UUID neighborEnergy = neighbor.get().energyId().orElseThrow();
            EnergyCableProperties props = propertiesFor(self.get().itemId(), neighbor.get().itemId());
            wiring.connect(selfEnergy, neighborEnergy, props);
            linked++;
        }
        return linked;
    }

    /** Rebuilds typed edges for every placed energy node. */
    public static int linkAll(WorldMachineTracker tracker, MechEnergyWiring wiring) {
        Objects.requireNonNull(tracker, "tracker");
        Objects.requireNonNull(wiring, "wiring");
        int total = 0;
        for (PlacedMachine machine : tracker.all()) {
            if (isEnergyNode(machine)) {
                total += linkNeighbors(tracker, wiring, machine.location());
            }
        }
        return total;
    }

    static EnergyCableProperties propertiesFor(SlimefunItemId a, SlimefunItemId b) {
        if (a.equals(Machines.SUPER_CONDUCTIVE_CABLE) || b.equals(Machines.SUPER_CONDUCTIVE_CABLE)) {
            return EnergyCableProperties.SUPER;
        }
        if (a.equals(Machines.CONDUCTIVE_CABLE) || b.equals(Machines.CONDUCTIVE_CABLE)) {
            return EnergyCableProperties.CONDUCTIVE;
        }
        if (a.equals(Machines.COPPER_CABLE) || b.equals(Machines.COPPER_CABLE)) {
            return EnergyCableProperties.COPPER;
        }
        return EnergyCableProperties.DIRECT;
    }
}
