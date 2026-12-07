package io.github.imazere.betternucleargenerator.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Upstream Reactor Input / Output cargo bridges: link to an adjacent Reactor Core and transfer
 * coolant/uranium in or heated-coolant/plutonium out.
 */
public final class ReactorCargoLogic implements TickingMachine {
    public enum Mode {
        INPUT,
        OUTPUT
    }

    private final String name;
    private final Mode mode;
    private final Supplier<MachineLocation> location;
    private final WorldMachineTracker tracker;
    private final Supplier<Optional<BlockMenu>> localMenu;
    private final java.util.function.Function<MachineLocation, Optional<BlockMenu>> coreMenu;
    private MachineLocation linkedCore;
    private int transfers;
    private int ticks;

    public ReactorCargoLogic(
            String name,
            Mode mode,
            Supplier<MachineLocation> location,
            WorldMachineTracker tracker,
            Supplier<Optional<BlockMenu>> localMenu,
            java.util.function.Function<MachineLocation, Optional<BlockMenu>> coreMenu) {
        this.name = Objects.requireNonNull(name, "name");
        this.mode = Objects.requireNonNull(mode, "mode");
        this.location = Objects.requireNonNull(location, "location");
        this.tracker = Objects.requireNonNull(tracker, "tracker");
        this.localMenu = Objects.requireNonNull(localMenu, "localMenu");
        this.coreMenu = Objects.requireNonNull(coreMenu, "coreMenu");
    }

    public String name() {
        return name;
    }

    public Mode mode() {
        return mode;
    }

    public Optional<MachineLocation> linkedCore() {
        return Optional.ofNullable(linkedCore);
    }

    public int transfers() {
        return transfers;
    }

    public int ticks() {
        return ticks;
    }

    /** Relink to a cardinal-adjacent reactor core (place handler). */
    public boolean relink() {
        MachineLocation loc = location.get();
        for (MachineLocation neighbor : loc.cardinalNeighbors()) {
            Optional<PlacedMachine> placed = tracker.get(neighbor);
            if (placed.isPresent()
                    && UpstreamReactor.REACTOR_CORE.equals(placed.get().itemId())) {
                linkedCore = neighbor;
                return true;
            }
        }
        linkedCore = null;
        return false;
    }

    @Override
    public int tick() {
        ticks++;
        if (linkedCore == null) {
            relink();
        }
        if (linkedCore == null) {
            return 0;
        }
        Optional<PlacedMachine> core = tracker.get(linkedCore);
        if (core.isEmpty() || !UpstreamReactor.REACTOR_CORE.equals(core.get().itemId())) {
            linkedCore = null;
            return 0;
        }
        Optional<BlockMenu> local = localMenu.get();
        Optional<BlockMenu> remote = coreMenu.apply(linkedCore);
        if (local.isEmpty() || remote.isEmpty()) {
            return 0;
        }
        if (mode == Mode.INPUT) {
            return transferIn(local.get(), remote.get());
        }
        return transferOut(local.get(), remote.get());
    }

    private int transferIn(BlockMenu from, BlockMenu to) {
        int moved = 0;
        for (int i = 0; i < from.size(); i++) {
            if (!from.preset().slot(i).orElseThrow().allowsExtract()
                    && !from.preset().slot(i).orElseThrow().allowsInsert()) {
                continue;
            }
            LogicalItemStack stack = from.get(i);
            if (stack.isEmpty()) {
                continue;
            }
            Optional<SlimefunItemId> id = stack.slimefunId();
            if (id.isEmpty()) {
                continue;
            }
            boolean coolant =
                    id.get().equals(ReactorCoreLogic.COOLANT_CELL)
                            || id.get().path().contains("coolant");
            boolean uranium = id.get().equals(ReactorCoreLogic.URANIUM);
            if (!coolant && !uranium) {
                continue;
            }
            int leftover = to.insert(stack);
            int accepted = stack.count() - leftover;
            if (accepted > 0) {
                from.set(i, leftover <= 0 ? LogicalItemStack.EMPTY : stack.withCount(leftover));
                moved += accepted;
            }
        }
        if (moved > 0) {
            transfers++;
            return 1;
        }
        return 0;
    }

    private int transferOut(BlockMenu local, BlockMenu core) {
        int moved = 0;
        for (int i = 0; i < core.size(); i++) {
            if (!core.preset().slot(i).orElseThrow().allowsExtract()) {
                continue;
            }
            LogicalItemStack stack = core.get(i);
            if (stack.isEmpty()) {
                continue;
            }
            Optional<SlimefunItemId> id = stack.slimefunId();
            if (id.isEmpty()) {
                continue;
            }
            boolean heated = id.get().equals(UpstreamReactor.HEATED_COOLANT);
            boolean plutonium = id.get().equals(ReactorCoreLogic.PLUTONIUM);
            if (!heated && !plutonium) {
                continue;
            }
            int leftover = local.pushOutput(stack);
            int accepted = stack.count() - leftover;
            if (accepted > 0) {
                core.set(i, leftover <= 0 ? LogicalItemStack.EMPTY : stack.withCount(leftover));
                moved += accepted;
            }
        }
        if (moved > 0) {
            transfers++;
            return 1;
        }
        return 0;
    }
}
