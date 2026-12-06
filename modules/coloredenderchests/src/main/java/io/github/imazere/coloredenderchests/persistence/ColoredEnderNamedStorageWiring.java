package io.github.imazere.coloredenderchests.persistence;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.persistence.NamedWorldStorage;

/**
 * Color-keyed shared inventories for ColoredEnderChests via core {@link NamedWorldStorage}
 * ({@code api.namedStorage()}).
 */
public final class ColoredEnderNamedStorageWiring {
    private final NamedWorldStorage storage;
    private final Map<SlimefunItemId, String> colorKeys = new LinkedHashMap<>();

    private ColoredEnderNamedStorageWiring(NamedWorldStorage storage) {
        this.storage = storage;
    }

    public static ColoredEnderNamedStorageWiring register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        ColoredEnderNamedStorageWiring wiring = new ColoredEnderNamedStorageWiring(api.namedStorage());
        wiring.colorKeys.put(Machines.WHITE_ENDER_CHEST, "white");
        wiring.colorKeys.put(Machines.RED_ENDER_CHEST, "red");
        wiring.colorKeys.put(Machines.BLUE_ENDER_CHEST, "blue");
        wiring.colorKeys.put(Machines.GREEN_ENDER_CHEST, "green");
        Objects.requireNonNull(Machines.ENDER_CHEST_LINKER);
        return wiring;
    }

    public void saveColorInventory(SlimefunItemId chestId, String contentsJson) {
        storage.saveBarrel(colorKey(chestId), contentsJson);
    }

    public Optional<String> loadColorInventory(SlimefunItemId chestId) {
        return storage.loadBarrel(colorKey(chestId));
    }

    public boolean removeColorInventory(SlimefunItemId chestId) {
        return storage.removeBarrel(colorKey(chestId));
    }

    public Optional<String> colorOf(SlimefunItemId chestId) {
        return Optional.ofNullable(colorKeys.get(chestId));
    }

    public Map<SlimefunItemId, String> colorKeys() {
        return Map.copyOf(colorKeys);
    }

    public NamedWorldStorage storage() {
        return storage;
    }

    private String colorKey(SlimefunItemId chestId) {
        String color = colorKeys.get(Objects.requireNonNull(chestId, "chestId"));
        if (color == null) {
            throw new IllegalArgumentException("Unknown colored ender chest: " + chestId);
        }
        return "coloredenderchests:" + color;
    }
}
