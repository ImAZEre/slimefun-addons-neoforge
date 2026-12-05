package io.github.imazere.mechanization.storage;

import java.util.Objects;

import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.network.StorageNetwork;

/**
 * Binds Mechanization MSS drive bay / terminal onto a shared demo {@link StorageNetwork}.
 *
 * <p>Per-placement MSS pools are declared on {@code MachineDefinition.storage(...)} in
 * {@code MachineBehaviors} (drive bay / terminal / unlimited unit).
 */
public final class MechStorageWiring {
    public static final long MSS_CAPACITY = 65_536L;

    private final StorageNetwork network;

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
        return new MechStorageWiring(network);
    }

    public StorageNetwork network() {
        return network;
    }

    public int insert(LogicalItemStack stack) {
        return network.insert(stack);
    }

    public LogicalItemStack extract(LogicalItemStack probe, int amount) {
        return network.extract(probe, amount);
    }
}
