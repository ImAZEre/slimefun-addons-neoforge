package io.github.imazere.coloredenderchests.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.coloredenderchests.persistence.ColoredEnderNamedStorageWiring;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.BlockMenuPreset;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Runtime mechanics for a colored ender chest: shared color-channel inventory mirrored into the
 * live {@link BlockMenu} (upstream universal BlockMenuPreset).
 */
public final class ColoredEnderChestLogic implements TickingMachine {
    private final SlimefunItemId chestId;
    private final String name;
    private final int size;
    private final ColoredEnderNamedStorageWiring wiring;
    private final Supplier<Optional<BlockMenu>> menu;
    private boolean loaded;
    private int syncs;

    public ColoredEnderChestLogic(
            SlimefunItemId chestId,
            ColoredEnderNamedStorageWiring wiring,
            Supplier<Optional<BlockMenu>> menu) {
        this(chestId, menuSize(chestId), wiring, menu);
    }

    public ColoredEnderChestLogic(
            SlimefunItemId chestId,
            int size,
            ColoredEnderNamedStorageWiring wiring,
            Supplier<Optional<BlockMenu>> menu) {
        this.chestId = Objects.requireNonNull(chestId, "chestId");
        this.name = chestId.path();
        if (size < 9 || size > 54 || size % 9 != 0) {
            throw new IllegalArgumentException("size must be 9..54 multiple of 9");
        }
        this.size = size;
        this.wiring = Objects.requireNonNull(wiring, "wiring");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    private static int menuSize(SlimefunItemId chestId) {
        String path = chestId.path();
        if (path.contains("colored_ender_chest_big_")) {
            return UpstreamColoredChests.BIG_SIZE;
        }
        if (path.contains("colored_ender_chest_small_")) {
            return UpstreamColoredChests.SMALL_SIZE;
        }
        // PORT_ONLY first-slice chests use 3-row menus.
        return UpstreamColoredChests.SMALL_SIZE;
    }

    public String name() {
        return name;
    }

    public SlimefunItemId chestId() {
        return chestId;
    }

    public int size() {
        return size;
    }

    public int syncs() {
        return syncs;
    }

    public boolean loaded() {
        return loaded;
    }

    /** Puts a stack into the shared channel (and live menu when present). */
    public void deposit(int slot, LogicalItemStack stack) {
        Optional<BlockMenu> live = menu.get();
        if (live.isPresent()) {
            ensureLoaded(live.get());
            live.get().set(slot, stack);
            wiring.saveMenu(chestId, live.get());
        } else {
            BlockMenu channel = channelSnapshot();
            channel.set(slot, stack);
            wiring.saveMenu(chestId, channel);
        }
        syncs++;
    }

    public LogicalItemStack peek(int slot) {
        Optional<BlockMenu> live = menu.get();
        if (live.isPresent()) {
            ensureLoaded(live.get());
            return live.get().get(slot);
        }
        return channelSnapshot().get(slot);
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        BlockMenu blockMenu = live.get();
        if (!loaded) {
            wiring.loadMenu(chestId, blockMenu);
            loaded = true;
            syncs++;
            return 1;
        }
        wiring.saveMenu(chestId, blockMenu);
        syncs++;
        return 1;
    }

    private void ensureLoaded(BlockMenu blockMenu) {
        if (!loaded) {
            wiring.loadMenu(chestId, blockMenu);
            loaded = true;
        }
    }

    private BlockMenu channelSnapshot() {
        BlockMenuPreset preset =
                BlockMenuPreset.builder(chestId)
                        .title("Colored Ender Chest")
                        .size(size)
                        .build();
        BlockMenu snapshot = new BlockMenu(preset);
        wiring.loadMenu(chestId, snapshot);
        return snapshot;
    }
}
