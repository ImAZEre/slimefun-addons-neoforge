package io.github.imazere.infinityexpansion.machines;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.network.StorageNetwork;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Syncs storage unit menu input/output slots with a {@link StorageNetwork} pool. */
public final class StorageUnitLogic implements TickingMachine {
    private final StorageNetwork network;
    private final Supplier<Optional<BlockMenu>> menu;
    private int operations;

    public StorageUnitLogic(StorageNetwork network, Supplier<Optional<BlockMenu>> menu) {
        this.network = Objects.requireNonNull(network, "network");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public int syncCycles() {
        return operations;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        boolean moved = pushInputs(live.get()) | pullOutputs(live.get());
        if (moved) {
            operations++;
        }
        return moved ? 1 : 0;
    }

    private boolean pushInputs(BlockMenu blockMenu) {
        boolean moved = false;
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            MenuSlotRole role =
                    blockMenu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = blockMenu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            int stored = network.insert(stack);
            if (stored <= 0) {
                continue;
            }
            moved = true;
            if (stored >= stack.count()) {
                blockMenu.clear(slot);
            } else {
                blockMenu.set(slot, stack.withCount(stack.count() - stored));
            }
        }
        return moved;
    }

    private boolean pullOutputs(BlockMenu blockMenu) {
        boolean moved = false;
        List<LogicalItemStack> contents = network.contents();
        if (contents.isEmpty()) {
            return false;
        }
        LogicalItemStack sample = contents.getFirst();
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            MenuSlotRole role =
                    blockMenu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.OUTPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            if (!blockMenu.get(slot).isEmpty()) {
                continue;
            }
            LogicalItemStack extracted = network.extract(sample, 1);
            if (extracted.isEmpty()) {
                continue;
            }
            blockMenu.set(slot, extracted);
            moved = true;
            break;
        }
        return moved;
    }
}