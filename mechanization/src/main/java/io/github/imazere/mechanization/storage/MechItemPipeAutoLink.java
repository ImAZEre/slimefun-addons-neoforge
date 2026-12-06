package io.github.imazere.mechanization.storage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;
import io.github.imazere.slimefun.api.network.StorageNetwork;

/**
 * Links adjacent MSS / item-pipe machines so injectors can reach a shared {@link StorageNetwork}.
 *
 * <p>Item pipes themselves do not own a storage pool; reachability walks orthogonal neighbors until
 * a drive bay / terminal / unlimited unit is found.
 */
public final class MechItemPipeAutoLink {
    private static final int[][] OFFSETS = {
        {1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}
    };

    private final Map<MachineLocation, Set<MachineLocation>> adjacency = new HashMap<>();

    public static boolean isLogisticsNode(SlimefunItemId id) {
        Objects.requireNonNull(id, "id");
        return id.equals(Assembly.ITEM_PIPE)
                || id.equals(Assembly.ITEM_PIPE_X2)
                || id.equals(Assembly.ITEM_INJECTOR)
                || id.equals(Assembly.ITEM_EXTRACTOR)
                || id.equals(Assembly.MSS_DRIVE_BAY)
                || id.equals(Assembly.MSS_TERMINAL)
                || id.equals(Assembly.UNLIMITED_STORAGE_UNIT)
                || id.equals(Assembly.FAST_HOPPER)
                || id.equals(Assembly.ENDER_HOPPER);
    }

    public static boolean isStorageHost(SlimefunItemId id) {
        return id.equals(Assembly.MSS_DRIVE_BAY)
                || id.equals(Assembly.MSS_TERMINAL)
                || id.equals(Assembly.UNLIMITED_STORAGE_UNIT);
    }

    public int linkNeighbors(WorldMachineTracker tracker, MachineLocation location) {
        Objects.requireNonNull(tracker, "tracker");
        Objects.requireNonNull(location, "location");
        Optional<PlacedMachine> self = tracker.get(location);
        if (self.isEmpty() || !isLogisticsNode(self.get().itemId())) {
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
        int linked = 0;
        for (int[] offset : OFFSETS) {
            MachineLocation neighborLoc =
                    MachineLocation.of(dimension.get(), x + offset[0], y + offset[1], z + offset[2]);
            Optional<PlacedMachine> neighbor = tracker.get(neighborLoc);
            if (neighbor.isEmpty() || !isLogisticsNode(neighbor.get().itemId())) {
                continue;
            }
            adjacency.computeIfAbsent(location, k -> new HashSet<>()).add(neighborLoc);
            adjacency.computeIfAbsent(neighborLoc, k -> new HashSet<>()).add(location);
            linked++;
        }
        return linked;
    }

    public int linkAll(WorldMachineTracker tracker) {
        Objects.requireNonNull(tracker, "tracker");
        int total = 0;
        for (PlacedMachine machine : tracker.all()) {
            if (isLogisticsNode(machine.itemId())) {
                total += linkNeighbors(tracker, machine.location());
            }
        }
        return total;
    }

    public boolean areReachable(MachineLocation a, MachineLocation b) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        if (a.equals(b)) {
            return true;
        }
        Set<MachineLocation> seen = new HashSet<>();
        return dfsReach(a, b, seen);
    }

    /**
     * Finds the nearest storage host reachable from {@code from} and returns its network, if any.
     */
    public Optional<StorageNetwork> findStorage(WorldMachineTracker tracker, MachineLocation from) {
        Objects.requireNonNull(tracker, "tracker");
        Objects.requireNonNull(from, "from");
        Set<MachineLocation> seen = new HashSet<>();
        return dfsStorage(tracker, from, seen);
    }

    public int edgeCount() {
        int edges = 0;
        for (Set<MachineLocation> neighbors : adjacency.values()) {
            edges += neighbors.size();
        }
        return edges / 2;
    }

    private boolean dfsReach(MachineLocation at, MachineLocation target, Set<MachineLocation> seen) {
        if (!seen.add(at)) {
            return false;
        }
        if (at.equals(target)) {
            return true;
        }
        for (MachineLocation next : adjacency.getOrDefault(at, Set.of())) {
            if (dfsReach(next, target, seen)) {
                return true;
            }
        }
        return false;
    }

    private Optional<StorageNetwork> dfsStorage(
            WorldMachineTracker tracker, MachineLocation at, Set<MachineLocation> seen) {
        if (!seen.add(at)) {
            return Optional.empty();
        }
        Optional<PlacedMachine> machine = tracker.get(at);
        if (machine.isPresent()
                && isStorageHost(machine.get().itemId())
                && machine.get().storage().isPresent()) {
            return machine.get().storage();
        }
        for (MachineLocation next : adjacency.getOrDefault(at, Set.of())) {
            Optional<StorageNetwork> found = dfsStorage(tracker, next, seen);
            if (found.isPresent()) {
                return found;
            }
        }
        return Optional.empty();
    }
}
