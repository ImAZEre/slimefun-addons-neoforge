package io.github.imazere.slimefunwarfare.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Bullet press: 9-slot {@link Machines#BULLET_PRESS_TYPE} via {@link RecipeRegistry#findCrafting}. */
public final class BulletPressMachineLogic {
    public static final int[] INPUT_SLOTS = {10, 11, 12, 19, 20, 21, 28, 29, 30};
    public static final int OUTPUT_SLOT = 14;
    public static final long ENERGY_PER_CRAFT = 160L;

    private BulletPressMachineLogic() {}

    public static void refreshPreview(BlockMenu menu, RecipeRegistry recipes) {
        Optional<SlimefunRecipe> hit = match(recipes, readGrid(menu));
        menu.set(
                OUTPUT_SLOT,
                hit.map(r -> LogicalItemStack.ofSlimefun(r.result(), 1)).orElse(LogicalItemStack.EMPTY));
    }

    public static boolean craftOnce(BlockMenu menu, RecipeRegistry recipes, BulletPressLogic logic) {
        Optional<SlimefunRecipe> hit = match(recipes, readGrid(menu));
        if (hit.isEmpty()) {
            return false;
        }
        if (logic.energy().stored() < ENERGY_PER_CRAFT) {
            return false;
        }
        SlimefunRecipe recipe = hit.get();
        if (!MenuProcessing.consumeIngredients(menu, recipe.ingredients())) {
            return false;
        }
        logic.energy().extract(ENERGY_PER_CRAFT);
        logic.recordCraft(recipe.result());
        return MenuProcessing.insertOutput(menu, LogicalItemStack.ofSlimefun(recipe.result(), 1)) == 0;
    }

    private static Optional<SlimefunRecipe> match(RecipeRegistry recipes, List<LogicalItemStack> grid) {
        List<LogicalItemStack> normalized = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            LogicalItemStack stack = i < grid.size() ? grid.get(i) : LogicalItemStack.EMPTY;
            normalized.add(stack == null || stack.isEmpty() ? LogicalItemStack.EMPTY : stack);
        }
        return recipes.findCrafting(Machines.BULLET_PRESS_TYPE, normalized);
    }

    private static List<LogicalItemStack> readGrid(BlockMenu menu) {
        List<LogicalItemStack> grid = new ArrayList<>(9);
        for (int slot : INPUT_SLOTS) {
            grid.add(menu.get(slot));
        }
        return grid;
    }
}