package io.github.imazere.simpleutils.machines;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;

/**
 * Minimal vanilla 3×3 shaped table for Simple Workbench (logical tests + offline craft matching).
 */
public final class SimpleVanillaCrafting {
    private SimpleVanillaCrafting() {}

    public static Optional<LogicalItemStack> findResult(List<LogicalItemStack> grid) {
        Objects.requireNonNull(grid, "grid");
        List<LogicalItemStack> normalized = normalize(grid);
        if (matches(normalized, stickRecipe())) {
            return Optional.of(LogicalItemStack.ofVanilla("minecraft:stick", 4));
        }
        if (matches(normalized, craftingTableRecipe())) {
            return Optional.of(LogicalItemStack.ofVanilla("minecraft:crafting_table", 1));
        }
        return Optional.empty();
    }

    private static List<LogicalItemStack> stickRecipe() {
        LogicalItemStack plank = LogicalItemStack.ofVanilla("minecraft:oak_planks", 1);
        return List.of(
                LogicalItemStack.EMPTY,
                plank,
                LogicalItemStack.EMPTY,
                LogicalItemStack.EMPTY,
                plank,
                LogicalItemStack.EMPTY,
                LogicalItemStack.EMPTY,
                LogicalItemStack.EMPTY,
                LogicalItemStack.EMPTY);
    }

    private static List<LogicalItemStack> craftingTableRecipe() {
        LogicalItemStack plank = LogicalItemStack.ofVanilla("minecraft:oak_planks", 1);
        return List.of(
                plank, plank, LogicalItemStack.EMPTY,
                plank, plank, LogicalItemStack.EMPTY,
                LogicalItemStack.EMPTY, LogicalItemStack.EMPTY, LogicalItemStack.EMPTY);
    }

    private static boolean matches(List<LogicalItemStack> offered, List<LogicalItemStack> pattern) {
        for (int i = 0; i < 9; i++) {
            LogicalItemStack a = i < offered.size() ? offered.get(i) : LogicalItemStack.EMPTY;
            LogicalItemStack b = pattern.get(i);
            if (a == null) {
                a = LogicalItemStack.EMPTY;
            }
            if (a.isEmpty() != b.isEmpty()) {
                return false;
            }
            if (!a.isEmpty() && !a.sameItem(b)) {
                return false;
            }
        }
        return true;
    }

    private static List<LogicalItemStack> normalize(List<LogicalItemStack> grid) {
        java.util.ArrayList<LogicalItemStack> out = new java.util.ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            LogicalItemStack stack = i < grid.size() ? grid.get(i) : null;
            out.add(stack == null ? LogicalItemStack.EMPTY : stack);
        }
        return List.copyOf(out);
    }
}