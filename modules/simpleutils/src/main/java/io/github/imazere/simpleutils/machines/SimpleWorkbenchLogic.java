package io.github.imazere.simpleutils.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** 9-slot Simple Workbench: ECT via {@link RecipeRegistry#findCrafting} plus vanilla 3×3. */
public final class SimpleWorkbenchLogic {
    public static final AtomicInteger CRAFTS = new AtomicInteger();
    public static final int[] INPUT_SLOTS = {10, 11, 12, 19, 20, 21, 28, 29, 30};
    public static final int OUTPUT_SLOT = 24;

    private SimpleWorkbenchLogic() {}

    public static boolean craftOnce(BlockMenu menu, RecipeRegistry recipes) {
        Objects.requireNonNull(menu, "menu");
        Objects.requireNonNull(recipes, "recipes");
        List<LogicalItemStack> grid = readGrid(menu);
        Optional<CraftHit> hit = match(recipes, grid);
        if (hit.isEmpty()) {
            return false;
        }
        if (!consumeForGrid(menu, hit.get())) {
            return false;
        }
        LogicalItemStack result = hit.get().result();
        if (MenuProcessing.insertOutput(menu, result) != 0) {
            return false;
        }
        CRAFTS.incrementAndGet();
        return true;
    }

    public static Optional<CraftHit> match(RecipeRegistry recipes, List<LogicalItemStack> grid) {
        Optional<SlimefunRecipe> ect =
                recipes.findCrafting(RecipeType.ENHANCED_CRAFTING_TABLE, normalize(grid));
        if (ect.isPresent()) {
            return Optional.of(CraftHit.slimefun(ect.get()));
        }
        return SimpleVanillaCrafting.findResult(grid).map(CraftHit::vanilla);
    }

    private static boolean consumeForGrid(BlockMenu menu, CraftHit hit) {
        int batches = maxBatchCount(menu);
        if (batches <= 0) {
            return false;
        }
        if (hit.slimefun().isPresent()) {
            return MenuProcessing.consumeIngredients(menu, hit.slimefun().get().ingredients());
        }
        return consumeVanillaColumn(menu, batches);
    }

    private static int maxBatchCount(BlockMenu menu) {
        int min = Integer.MAX_VALUE;
        for (int slot : INPUT_SLOTS) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            min = Math.min(min, stack.count());
        }
        return min == Integer.MAX_VALUE ? 0 : min;
    }

    private static boolean consumeVanillaColumn(BlockMenu menu, int count) {
        for (int slot : INPUT_SLOTS) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            int left = stack.count() - count;
            menu.set(slot, left <= 0 ? LogicalItemStack.EMPTY : stack.withCount(left));
        }
        return true;
    }

    public static List<LogicalItemStack> readGrid(BlockMenu menu) {
        List<LogicalItemStack> grid = new ArrayList<>(9);
        for (int slot : INPUT_SLOTS) {
            grid.add(menu.get(slot));
        }
        return grid;
    }

    private static List<LogicalItemStack> normalize(List<LogicalItemStack> grid) {
        List<LogicalItemStack> normalized = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            LogicalItemStack stack = i < grid.size() ? grid.get(i) : null;
            normalized.add(stack == null || stack.isEmpty() ? LogicalItemStack.EMPTY : stack);
        }
        return normalized;
    }

    public record CraftHit(Optional<SlimefunRecipe> slimefun, Optional<LogicalItemStack> vanilla) {
        static CraftHit slimefun(SlimefunRecipe recipe) {
            return new CraftHit(Optional.of(recipe), Optional.empty());
        }

        static CraftHit vanilla(LogicalItemStack stack) {
            return new CraftHit(Optional.empty(), Optional.of(stack));
        }

        public LogicalItemStack result() {
            if (slimefun.isPresent()) {
                return LogicalItemStack.ofSlimefun(slimefun.get().result(), 1);
            }
            return vanilla.orElseThrow();
        }
    }
}