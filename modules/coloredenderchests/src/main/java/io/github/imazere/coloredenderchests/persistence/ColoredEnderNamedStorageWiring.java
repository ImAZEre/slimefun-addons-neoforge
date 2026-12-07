package io.github.imazere.coloredenderchests.persistence;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;

import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.persistence.NamedWorldStorage;

/**
 * Color-keyed shared inventories for ColoredEnderChests via core {@link NamedWorldStorage}
 * ({@code api.namedStorage()}).
 *
 * <p>Upstream universal menus share one inventory per Slimefun id (RGB channel). Here each channel
 * is a barrel key {@code coloredenderchests:small|big:c1_c2_c3} (plus PORT_ONLY first-slice colors).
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

        // PORT_ONLY first-slice demo colors
        wiring.colorKeys.put(Machines.WHITE_ENDER_CHEST, "demo:white");
        wiring.colorKeys.put(Machines.RED_ENDER_CHEST, "demo:red");
        wiring.colorKeys.put(Machines.BLUE_ENDER_CHEST, "demo:blue");
        wiring.colorKeys.put(Machines.GREEN_ENDER_CHEST, "demo:green");

        for (int c1 = 0; c1 < UpstreamColoredChests.COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < UpstreamColoredChests.COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < UpstreamColoredChests.COLOR_COUNT; c3++) {
                    wiring.colorKeys.put(
                            UpstreamColoredChests.small(c1, c2, c3),
                            UpstreamColoredChests.channelKey(false, c1, c2, c3));
                    wiring.colorKeys.put(
                            UpstreamColoredChests.big(c1, c2, c3),
                            UpstreamColoredChests.channelKey(true, c1, c2, c3));
                }
            }
        }

        Objects.requireNonNull(Machines.ENDER_CHEST_LINKER);
        return wiring;
    }

    public void saveColorInventory(SlimefunItemId chestId, String contentsJson) {
        storage.saveBarrel(storageKey(chestId), contentsJson);
    }

    public Optional<String> loadColorInventory(SlimefunItemId chestId) {
        return storage.loadBarrel(storageKey(chestId));
    }

    public boolean removeColorInventory(SlimefunItemId chestId) {
        return storage.removeBarrel(storageKey(chestId));
    }

    /** Serializes menu slots into the shared color channel. */
    public void saveMenu(SlimefunItemId chestId, BlockMenu menu) {
        Objects.requireNonNull(menu, "menu");
        storage.saveBarrel(storageKey(chestId), encodeMenu(menu));
    }

    /** Loads shared channel contents into {@code menu} (clears first). */
    public void loadMenu(SlimefunItemId chestId, BlockMenu menu) {
        Objects.requireNonNull(menu, "menu");
        menu.clearAll();
        Optional<String> raw = storage.loadBarrel(storageKey(chestId));
        raw.ifPresent(blob -> decodeMenu(blob, menu));
    }

    public Optional<String> colorOf(SlimefunItemId chestId) {
        return Optional.ofNullable(colorKeys.get(chestId));
    }

    public Map<SlimefunItemId, String> colorKeys() {
        return Map.copyOf(colorKeys);
    }

    public int channelCount() {
        return colorKeys.size();
    }

    public NamedWorldStorage storage() {
        return storage;
    }

    public static String encodeMenu(BlockMenu menu) {
        StringJoiner joiner = new StringJoiner(";");
        for (int i = 0; i < menu.size(); i++) {
            LogicalItemStack stack = menu.get(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (stack.slimefunId().isPresent()) {
                joiner.add(i + "|sf:" + stack.slimefunId().get() + "|" + stack.count());
            } else {
                joiner.add(i + "|van:" + stack.vanillaItemId().orElseThrow() + "|" + stack.count());
            }
        }
        return joiner.toString();
    }

    public static void decodeMenu(String blob, BlockMenu menu) {
        if (blob == null || blob.isBlank()) {
            return;
        }
        for (String part : blob.split(";")) {
            if (part.isBlank()) {
                continue;
            }
            String[] bits = part.split("\\|", 3);
            if (bits.length != 3) {
                continue;
            }
            int slot = Integer.parseInt(bits[0]);
            if (slot < 0 || slot >= menu.size()) {
                continue;
            }
            int count = Integer.parseInt(bits[2]);
            String id = bits[1];
            if (id.startsWith("sf:")) {
                menu.set(slot, LogicalItemStack.ofSlimefun(SlimefunItemId.parse(id.substring(3)), count));
            } else if (id.startsWith("van:")) {
                menu.set(slot, LogicalItemStack.ofVanilla(id.substring(4), count));
            }
        }
    }

    private String storageKey(SlimefunItemId chestId) {
        String color = colorKeys.get(Objects.requireNonNull(chestId, "chestId"));
        if (color == null) {
            throw new IllegalArgumentException("Unknown colored ender chest: " + chestId);
        }
        return "coloredenderchests:" + color;
    }
}
