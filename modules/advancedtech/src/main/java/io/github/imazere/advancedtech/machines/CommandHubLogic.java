package io.github.imazere.advancedtech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Supplier;

import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;
import io.github.imazere.slimefun.api.persistence.NamedWorldStorage;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Command Hub ticker: scans adjacent engine (6-face) + horizontal Advanced Solar Gen, updates
 * hologram text. Mirrors upstream {@code command_hub} BlockTicker.
 */
public final class CommandHubLogic implements TickingMachine {
    public static final String HOLOGRAM_READY = "Ready to Use";
    public static final String HOLOGRAM_NO_ENGINE = "Engine NOT Found";

    private final String name;
    private final Supplier<MachineLocation> location;
    private final WorldMachineTracker tracker;
    private final NamedWorldStorage storage;
    private boolean engineConnected;
    private boolean solarConnected;
    private int ticks;

    public CommandHubLogic(
            String name,
            Supplier<MachineLocation> location,
            WorldMachineTracker tracker,
            NamedWorldStorage storage) {
        this.name = Objects.requireNonNull(name, "name");
        this.location = Objects.requireNonNull(location, "location");
        this.tracker = Objects.requireNonNull(tracker, "tracker");
        this.storage = Objects.requireNonNull(storage, "storage");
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
