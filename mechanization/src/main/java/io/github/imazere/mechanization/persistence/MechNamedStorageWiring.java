package io.github.imazere.mechanization.persistence;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.persistence.NamedWorldStorage;

/**
 * Teleporter warp persistence via core {@link NamedWorldStorage} ({@code api.namedStorage()}).
 */
public final class MechNamedStorageWiring {
    private final NamedWorldStorage storage;

    private MechNamedStorageWiring(NamedWorldStorage storage) {
        this.storage = storage;
    }

    public static MechNamedStorageWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        return new MechNamedStorageWiring(api.namedStorage());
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

    public NamedWorldStorage storage() {
        return storage;
    }
}
