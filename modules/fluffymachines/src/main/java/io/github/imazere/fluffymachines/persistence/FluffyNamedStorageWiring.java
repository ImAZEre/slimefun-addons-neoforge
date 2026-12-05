package io.github.imazere.fluffymachines.persistence;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.persistence.NamedWorldStorage;

/**
 * Barrel / warp persistence via core {@link NamedWorldStorage} ({@code api.namedStorage()}).
 */
public final class FluffyNamedStorageWiring {
    private final NamedWorldStorage storage;
    private final Map<SlimefunItemId, Long> barrelCapacities = new LinkedHashMap<>();

    private FluffyNamedStorageWiring(NamedWorldStorage storage) {
        this.storage = storage;
    }

    public static FluffyNamedStorageWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        FluffyNamedStorageWiring wiring = new FluffyNamedStorageWiring(api.namedStorage());
        wiring.barrelCapacities.put(Machines.MINI_FLUFFY_BARREL, 64L);
        wiring.barrelCapacities.put(Machines.SMALL_FLUFFY_BARREL, 256L);
        wiring.barrelCapacities.put(Machines.MEDIUM_FLUFFY_BARREL, 1_024L);
        wiring.barrelCapacities.put(Machines.BIG_FLUFFY_BARREL, 4_096L);
        wiring.barrelCapacities.put(Machines.LARGE_FLUFFY_BARREL, 16_384L);
        wiring.barrelCapacities.put(Machines.MASSIVE_FLUFFY_BARREL, 65_536L);
        wiring.barrelCapacities.put(Machines.BOTTOMLESS_FLUFFY_BARREL, Long.MAX_VALUE / 4);
        Objects.requireNonNull(Machines.WARP_PAD);
        return wiring;
    }

    public void saveBarrel(String locationKey, String contentsJson) {
        storage.saveBarrel(locationKey, contentsJson);
    }

    public Optional<String> loadBarrel(String locationKey) {
        return storage.loadBarrel(locationKey);
    }

    public boolean removeBarrel(String locationKey) {
        return storage.removeBarrel(locationKey);
    }

    public void saveWarp(String name, String destination) {
        storage.saveWarp(name, destination);
    }

    public Optional<String> loadWarp(String name) {
        return storage.loadWarp(name);
    }

    public boolean removeWarp(String name) {
        return storage.removeWarp(name);
    }

    public Optional<Long> capacityOf(SlimefunItemId barrelId) {
        return Optional.ofNullable(barrelCapacities.get(barrelId));
    }

    public Map<SlimefunItemId, Long> barrelCapacities() {
        return Map.copyOf(barrelCapacities);
    }

    public NamedWorldStorage storage() {
        return storage;
    }
}
