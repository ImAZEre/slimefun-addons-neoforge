package io.github.imazere.infinityexpansion.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Shared energy cadence + menu I/O for InfinityExpansion machines. */
public abstract class IeMenuProcessing implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int operations;

    protected IeMenuProcessing(
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = ticksPerCycle;
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public EnergyNode energy() {
        return energy;
    }

    public int operations() {
        return operations;
    }

    public int progress() {
        return progress;
    }

    protected Supplier<Optional<BlockMenu>> menuSupplier() {
        return menu;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        if (runCycle(live.get())) {
            operations++;
        }
        return 1;
    }

    protected abstract boolean runCycle(BlockMenu menu);

    protected static boolean consumeInput(BlockMenu menu, SlimefunItemId id, int count) {
        return consumeInput(menu, LogicalItemStack.ofSlimefun(id, count));
    }

    protected static boolean consumeInput(BlockMenu menu, String vanillaId, int count) {
        return consumeInput(menu, LogicalItemStack.ofVanilla(vanillaId, count));
    }

    protected static boolean consumeInput(BlockMenu menu, LogicalItemStack needed) {
        for (int slot = 0; slot < menu.size(); slot++) {
            MenuSlotRole role =
                    menu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty() || !stack.sameItem(needed)) {
                continue;
            }
            if (stack.count() < needed.count()) {
                continue;
            }
            if (stack.count() == needed.count()) {
                menu.clear(slot);
            } else {
                menu.set(slot, stack.withCount(stack.count() - needed.count()));
            }
            return true;
        }
        return false;
    }

    protected static boolean emitOutput(BlockMenu menu, LogicalItemStack output) {
        return MenuProcessing.insertOutput(menu, output) == 0;
    }

    protected static boolean emitOutput(BlockMenu menu, SlimefunItemId id, int count) {
        return emitOutput(menu, LogicalItemStack.ofSlimefun(id, count));
    }

    protected static boolean emitOutput(BlockMenu menu, String vanillaId, int count) {
        return emitOutput(menu, LogicalItemStack.ofVanilla(vanillaId, count));
    }

    protected static Optional<SlimefunItemId> firstInputSlimefun(BlockMenu menu) {
        for (int slot = 0; slot < menu.size(); slot++) {
            MenuSlotRole role =
                    menu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = menu.get(slot);
            if (!stack.isEmpty()) {
                return stack.slimefunId();
            }
        }
        return Optional.empty();
    }
}