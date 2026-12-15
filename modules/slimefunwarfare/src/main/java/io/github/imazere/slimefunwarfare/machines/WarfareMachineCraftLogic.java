package io.github.imazere.slimefunwarfare.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** 9-slot machine menu crafting via {@link RecipeRegistry#findCrafting}. */
public final class WarfareMachineCraftLogic {
    public static final int[] INPUT_SLOTS = {10, 11, 12, 19, 20, 21, 28, 29, 30};
    public static final int OUTPUT_SLOT = 14;

    private WarfareMachineCraftLogic() {}

    public static void refreshPreview(BlockMenu menu, RecipeRegistry recipes, RecipeType machineType) {
        Optional<SlimefunRecipe> hit = match(recipes, machineType, readGrid(menu));
        menu.set(
                OUTPUT_SLOT,
                hit.map(r -> LogicalItemStack.ofSlimefun(r.result(), 1)).orElse(LogicalItemStack.EMPTY));
    }

    public static boolean craftOnce(
            BlockMenu menu,
            RecipeRegistry recipes,
            RecipeType machineType,
            EnergyNode energy,
            long energyCost,
            Consumer<SlimefunItemId> onCraft) {
        Optional<SlimefunRecipe> hit = match(recipes, machineType, readGrid(menu));
        if (hit.isEmpty()) {
            return false;
        }
        if (energy.stored() < energyCost) {
            return false;
        }
        SlimefunRecipe recipe = hit.get();
        if (!MenuProcessing.consumeIngredients(menu, recipe.ingredients())) {
            return false;
        }
        energy.extract(energyCost);
        onCraft.accept(recipe.result());
        return MenuProcessing.insertOutput(menu, LogicalItemStack.ofSlimefun(recipe.result(), 1)) == 0;
    }

    public static Optional<SlimefunRecipe> match(
            RecipeRegistry recipes, RecipeType machineType, List<LogicalItemStack> grid) {
        List<LogicalItemStack> normalized = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            LogicalItemStack stack = i < grid.size() ? grid.get(i) : LogicalItemStack.EMPTY;
            normalized.add(stack == null || stack.isEmpty() ? LogicalItemStack.EMPTY : stack);
        }
        return recipes.findCrafting(machineType, normalized);
    }

    public static List<LogicalItemStack> readGrid(BlockMenu menu) {
        List<LogicalItemStack> grid = new ArrayList<>(9);
        for (int slot : INPUT_SLOTS) {
            grid.add(menu.get(slot));
        }
        return grid;
    }

}