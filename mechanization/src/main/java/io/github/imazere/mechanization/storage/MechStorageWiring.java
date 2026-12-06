package io.github.imazere.mechanization.storage;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;
import io.github.imazere.slimefun.api.network.StorageNetwork;

/**
 * Binds Mechanization MSS drive bay / terminal onto a shared {@link StorageNetwork}, with item-filter
 * gating and item-pipe reachability via {@link MechItemPipeAutoLink}.
 *
 * <p>Per-placement MSS pools are also declared on {@code MachineDefinition.storage(...)} in
 * {@code MachineBehaviors} (drive bay / terminal / unlimited unit).
 */
public final class MechStorageWiring {
    public static final long MSS_CAPACITY = 65_536L;
    /** Per-drive capacity contribution when a storage drive is "mounted" on the bay. */
    public static final long DRIVE_CAPACITY = 8_192L;

    private final StorageNetwork network;
    private final MechItemPipeAutoLink pipes = new MechItemPipeAutoLink();
    private final Set<String> filterAllow = new LinkedHashSet<>();
    private int mountedDrives;

    private MechStorageWiring(StorageNetwork network) {
        this.network = network;
    }

    public static MechStorageWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        StorageNetwork network = api.storage().create(MSS_CAPACITY);
        Objects.requireNonNull(Assembly.MSS_DRIVE_BAY);
        Objects.requireNonNull(Assembly.MSS_STORAGE_DRIVE);
        Objects.requireNonNull(Assembly.MSS_TERMINAL);
        Objects.requireNonNull(Assembly.ITEM_PIPE);
        Objects.requireNonNull(Assembly.ITEM_PIPE_X2);
        Objects.requireNonNull(Assembly.ITEM_FILTER);

        // Item pipes are logistics nodes without their own pool — placeable markers for auto-link.
        api.machineDefinitions()
                .register(MachineDefinition.builder(Assembly.ITEM_PIPE).storage(0L).build());
        api.machineDefinitions()
                .register(MachineDefinition.builder(Assembly.ITEM_PIPE_X2).storage(0L).build());

        return new MechStorageWiring(network);
    }

    public StorageNetwork network() {
        return network;
    }

    public MechItemPipeAutoLink pipes() {
        return pipes;
    }

    public int mountedDrives() {
        return mountedDrives;
    }

    /** Mounts an MSS storage drive, expanding effective capacity bookkeeping. */
    public int mountDrive() {
        mountedDrives++;
        return mountedDrives;
    }

    public long effectiveCapacity() {
        return MSS_CAPACITY + (long) mountedDrives * DRIVE_CAPACITY;
    }

    /** Whitelists an item identity for filtered insert (empty filter = allow all). */
    public void allowFilter(SlimefunItemId id) {
        filterAllow.add("sf:" + Objects.requireNonNull(id, "id"));
    }

    public void allowFilterVanilla(String vanillaId) {
        filterAllow.add("van:" + Objects.requireNonNull(vanillaId, "vanillaId"));
    }

    public void clearFilter() {
        filterAllow.clear();
    }

    public Set<String> filterAllow() {
        return Collections.unmodifiableSet(filterAllow);
    }

    public boolean accepts(LogicalItemStack stack) {
        Objects.requireNonNull(stack, "stack");
        if (stack.isEmpty()) {
            return false;
        }
        if (filterAllow.isEmpty()) {
            return true;
        }
        if (stack.slimefunId().isPresent() && filterAllow.contains("sf:" + stack.slimefunId().get())) {
            return true;
        }
        return stack.vanillaItemId().isPresent()
                && filterAllow.contains("van:" + stack.vanillaItemId().get());
    }

    public int insert(LogicalItemStack stack) {
        if (!accepts(stack)) {
            return 0;
        }
        return network.insert(stack);
    }

    public LogicalItemStack extract(LogicalItemStack probe, int amount) {
        return network.extract(probe, amount);
    }

    /**
     * Inserts into the nearest MSS host reachable from an injector/pipe location, falling back to
     * the shared demo network.
     */
    public int insertViaPipes(
            WorldMachineTracker tracker, MachineLocation from, LogicalItemStack stack) {
        Objects.requireNonNull(tracker, "tracker");
        Objects.requireNonNull(from, "from");
        if (!accepts(stack)) {
            return 0;
        }
        pipes.linkNeighbors(tracker, from);
        Optional<StorageNetwork> remote = pipes.findStorage(tracker, from);
        if (remote.isPresent()) {
            return remote.get().insert(stack);
        }
        return network.insert(stack);
    }

    /**
     * Extracts from the nearest MSS host reachable from an extractor/pipe location.
     */
    public LogicalItemStack extractViaPipes(
            WorldMachineTracker tracker, MachineLocation from, LogicalItemStack probe, int amount) {
        Objects.requireNonNull(tracker, "tracker");
        Objects.requireNonNull(from, "from");
        pipes.linkNeighbors(tracker, from);
        Optional<StorageNetwork> remote = pipes.findStorage(tracker, from);
        StorageNetwork target = remote.orElse(network);
        return target.extract(probe, amount);
    }
}
