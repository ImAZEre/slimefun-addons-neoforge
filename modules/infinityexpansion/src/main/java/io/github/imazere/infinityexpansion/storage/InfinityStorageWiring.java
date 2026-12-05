package io.github.imazere.infinityexpansion.storage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinition;
import io.github.imazere.slimefun.api.network.StorageNetwork;

/**
 * Binds InfinityExpansion storage forge / unit tiers onto core {@link StorageNetwork} demo pools
 * and place→BE {@link MachineDefinition#storage} per-placement capacity.
 */
public final class InfinityStorageWiring {
    public static final long BASIC_CAPACITY = 1_024L;
    public static final long ADVANCED_CAPACITY = 4_096L;
    public static final long REINFORCED_CAPACITY = 16_384L;
    public static final long VOID_CAPACITY = 65_536L;
    public static final long INFINITY_CAPACITY = 1_048_576L;

    private final Map<SlimefunItemId, StorageNetwork> networks = new LinkedHashMap<>();

    private InfinityStorageWiring() {}

    public static InfinityStorageWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        InfinityStorageWiring wiring = new InfinityStorageWiring();
        wiring.networks.put(Storage.BASIC_STORAGE, api.storage().create(BASIC_CAPACITY));
        wiring.networks.put(Storage.ADVANCED_STORAGE, api.storage().create(ADVANCED_CAPACITY));
        wiring.networks.put(Storage.REINFORCED_STORAGE, api.storage().create(REINFORCED_CAPACITY));
        wiring.networks.put(Storage.VOID_STORAGE, api.storage().create(VOID_CAPACITY));
        wiring.networks.put(Storage.INFINITY_STORAGE, api.storage().create(INFINITY_CAPACITY));

        api.machineDefinitions()
                .register(MachineDefinition.builder(Storage.BASIC_STORAGE).storage(BASIC_CAPACITY).build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Storage.ADVANCED_STORAGE)
                                .storage(ADVANCED_CAPACITY)
                                .build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Storage.REINFORCED_STORAGE)
                                .storage(REINFORCED_CAPACITY)
                                .build());
        api.machineDefinitions()
                .register(MachineDefinition.builder(Storage.VOID_STORAGE).storage(VOID_CAPACITY).build());
        api.machineDefinitions()
                .register(
                        MachineDefinition.builder(Storage.INFINITY_STORAGE)
                                .storage(INFINITY_CAPACITY)
                                .build());

        // Storage forge is the crafting station — no pool, but keep the id referenced.
        Objects.requireNonNull(Storage.STORAGE_FORGE);
        return wiring;
    }

    public StorageNetwork network(SlimefunItemId unitId) {
        StorageNetwork network = networks.get(Objects.requireNonNull(unitId, "unitId"));
        if (network == null) {
            throw new IllegalArgumentException("No storage network for " + unitId);
        }
        return network;
    }

    public Map<SlimefunItemId, StorageNetwork> networks() {
        return Map.copyOf(networks);
    }

    public int insert(SlimefunItemId unitId, LogicalItemStack stack) {
        return network(unitId).insert(stack);
    }
}
