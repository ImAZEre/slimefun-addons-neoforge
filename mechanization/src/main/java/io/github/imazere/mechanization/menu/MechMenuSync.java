package io.github.imazere.mechanization.menu;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotSpec;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Logical GUI inventory sync helpers for Mechanization machine menus.
 *
 * <p>Core {@code MachineInventory} keeps Minecraft chest slots ↔ {@link BlockMenu} in sync on the
 * live BE path. This helper exercises the same slot push/pull contract in unit tests and addon
 * tickers without requiring a world BE.
 */
public final class MechMenuSync {
    private MechMenuSync() {}

    public static BlockMenu open(
            BlockMenuRegistry menus, MachineLocation location, SlimefunItemId machineId) {
        Objects.requireNonNull(menus, "menus");
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(machineId, "machineId");
        Optional<BlockMenu> existing = menus.get(location);
        if (existing.isPresent()) {
            return existing.get();
        }
        return menus.create(location, machineId);
    }

    /** Pushes a logical stack into the first free input slot. */
    public static int insertInput(BlockMenu menu, LogicalItemStack stack) {
        Objects.requireNonNull(menu, "menu");
        Objects.requireNonNull(stack, "stack");
        for (MenuSlotSpec spec : menu.preset().slots()) {
            if (!spec.allowsInsert()) {
                continue;
            }
            int slot = spec.index();
            LogicalItemStack current = menu.get(slot);
            if (current.isEmpty()) {
                menu.set(slot, stack);
                return slot;
            }
            if (current.sameItem(stack)) {
                menu.set(slot, current.withCount(current.count() + stack.count()));
                return slot;
            }
        }
        return -1;
    }

    /** Pulls one stack from the first non-empty output slot. */
    public static LogicalItemStack extractOutput(BlockMenu menu) {
        Objects.requireNonNull(menu, "menu");
        for (MenuSlotSpec spec : menu.preset().slots()) {
            if (!spec.allowsExtract()) {
                continue;
            }
            int slot = spec.index();
            LogicalItemStack current = menu.get(slot);
            if (!current.isEmpty()) {
                menu.clear(slot);
                return current;
            }
        }
        return LogicalItemStack.EMPTY;
    }

    /** Copies every slot from {@code source} into {@code target} (same preset size). */
    public static int syncSlots(BlockMenu source, BlockMenu target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        int n = Math.min(source.size(), target.size());
        for (int i = 0; i < n; i++) {
            target.set(i, source.get(i));
        }
        return n;
    }
}
