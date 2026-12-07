package io.github.imazere.advancedtech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Supplier;

import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;
import io.github.imazere.slimefun.api.persistence.NamedWorldStorage;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Command Hub ticker: scans adjacent engine (6-face) + horizontal Advanced Solar Gen, updates
 * hologram text and the Active Devices status menu. Mirrors upstream {@code command_hub}.
 */
public final class CommandHubLogic implements TickingMachine {
    public static final String HOLOGRAM_READY = "Ready to Use";
    public static final String HOLOGRAM_NO_ENGINE = "Engine NOT Found";

    private static final LogicalItemStack FILLER =
            LogicalItemStack.ofVanilla("minecraft:black_stained_glass_pane", 1);

    private final String name;
    private final Supplier<MachineLocation> location;
    private final WorldMachineTracker tracker;
    private final NamedWorldStorage storage;
    private final Supplier<Optional<BlockMenu>> menu;
    private boolean engineConnected;
    private boolean solarConnected;
    private int ticks;

    public CommandHubLogic(
            String name,
            Supplier<MachineLocation> location,
            WorldMachineTracker tracker,
            NamedWorldStorage storage) {
        this(name, location, tracker, storage, Optional::empty);
    }

    public CommandHubLogic(
            String name,
            Supplier<MachineLocation> location,
            WorldMachineTracker tracker,
            NamedWorldStorage storage,
            Supplier<Optional<BlockMenu>> menu) {
        this.name = Objects.requireNonNull(name, "name");
        this.location = Objects.requireNonNull(location, "location");
        this.tracker = Objects.requireNonNull(tracker, "tracker");
        this.storage = Objects.requireNonNull(storage, "storage");
        this.menu = Objects.requireNonNull(menu, "menu");
        refresh();
    }

    public String name() {
        return name;
    }

    public boolean engineConnected() {
        return engineConnected;
    }

    public boolean solarConnected() {
        return solarConnected;
    }

    public String hologramText() {
        return engineConnected ? HOLOGRAM_READY : HOLOGRAM_NO_ENGINE;
    }

    public int ticks() {
        return ticks;
    }

    @Override
    public int tick() {
        refresh();
        ticks++;
        return 1;
    }

    private void refresh() {
        MachineLocation loc = location.get();
        engineConnected = hasNeighbor(loc, UpstreamBaseItems.COMMAND_HUB_ENGINE, true);
        solarConnected = hasNeighbor(loc, UpstreamBaseItems.ADVANCED_SOLAR_GEN, false);
        storage.saveHologram(loc.key(), hologramText() + "|0.5");
        refreshActiveDevicesMenu();
    }

    /** Mirrors upstream {@code openGUI}: filler panes + CONNECTED device markers. */
    private void refreshActiveDevicesMenu() {
        Optional<BlockMenu> open = menu.get();
        if (open.isEmpty()) {
            return;
        }
        BlockMenu blockMenu = open.get();
        for (int i = 0; i < blockMenu.size(); i++) {
            blockMenu.set(i, FILLER);
        }
        if (!engineConnected) {
            return;
        }
        blockMenu.set(0, LogicalItemStack.ofSlimefun(UpstreamBaseItems.COMMAND_HUB_ENGINE, 1));
        if (solarConnected && blockMenu.size() > 1) {
            blockMenu.set(1, LogicalItemStack.ofSlimefun(UpstreamBaseItems.ADVANCED_SOLAR_GEN, 1));
        }
    }

    private boolean hasNeighbor(MachineLocation loc, SlimefunItemId wanted, boolean includeVertical) {
        for (MachineLocation neighbor : loc.cardinalNeighbors()) {
            if (!includeVertical) {
                OptionalInt ny = neighbor.y();
                OptionalInt oy = loc.y();
                if (ny.isPresent() && oy.isPresent() && ny.getAsInt() != oy.getAsInt()) {
                    continue;
                }
            }
            Optional<PlacedMachine> placed = tracker.get(neighbor);
            if (placed.isPresent() && wanted.equals(placed.get().itemId())) {
                return true;
            }
        }
        return false;
    }
}
