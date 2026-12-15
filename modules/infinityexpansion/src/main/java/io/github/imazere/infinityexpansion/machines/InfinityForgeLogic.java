package io.github.imazere.infinityexpansion.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.infinityexpansion.recipe.InfinityForgeMatcher;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** 6×6 infinity forge crafting via {@link InfinityForgeMatcher}. */
public final class InfinityForgeLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 240L;
    public static final int TICKS_PER_CRAFT = 16;

    private final EnergyNode energy;
    private final InfinityForgeMatcher matcher;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int crafts;

    public InfinityForgeLogic(
            EnergyNode energy, InfinityForgeMatcher matcher, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.matcher = Objects.requireNonNull(matcher, "matcher");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public int crafts() {
        return crafts;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress < TICKS_PER_CRAFT) {
            return 1;
        }
        progress = 0;
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        if (tryCraft(live.get())) {
            crafts++;
        }
        return 1;
    }

    private boolean tryCraft(BlockMenu blockMenu) {
        List<LogicalItemStack> grid = readInputGrid(blockMenu);
        Optional<SlimefunRecipe> hit = matcher.findCrafting(grid);
        if (hit.isEmpty()) {
            return false;
        }
        SlimefunRecipe recipe = hit.get();
        if (!consumeIngredients(blockMenu, recipe)) {
            return false;
        }
        return MenuProcessing.insertOutput(
                        blockMenu, LogicalItemStack.ofSlimefun(recipe.result(), 1))
                == 0;
    }

    private static List<LogicalItemStack> readInputGrid(BlockMenu menu) {
        List<Integer> inputs = new ArrayList<>();
        for (int slot = 0; slot < menu.size(); slot++) {
            MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
            if (role == MenuSlotRole.INPUT) {
                inputs.add(slot);
            }
        }
        List<LogicalItemStack> grid = new ArrayList<>();
        for (int i = 0; i < InfinityForgeMatcher.GRID_SIZE; i++) {
            if (i >= inputs.size()) {
                grid.add(LogicalItemStack.EMPTY);
                continue;
            }
            grid.add(menu.get(inputs.get(i)));
        }
        return grid;
    }

    private static boolean consumeIngredients(BlockMenu menu, SlimefunRecipe recipe) {
        List<Integer> inputs = new ArrayList<>();
        for (int slot = 0; slot < menu.size(); slot++) {
            MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
            if (role == MenuSlotRole.INPUT) {
                inputs.add(slot);
            }
        }
        for (int i = 0; i < recipe.ingredients().size() && i < inputs.size(); i++) {
            RecipeIngredient need = recipe.ingredients().get(i);
            if (need.isEmptySlot()) {
                continue;
            }
            LogicalItemStack req = need.required();
            int slot = inputs.get(i);
            LogicalItemStack have = menu.get(slot);
            if (have.isEmpty() || !have.sameItem(req) || have.count() < req.count()) {
                return false;
            }
        }
        for (int i = 0; i < recipe.ingredients().size() && i < inputs.size(); i++) {
            RecipeIngredient need = recipe.ingredients().get(i);
            if (need.isEmptySlot()) {
                continue;
            }
            LogicalItemStack req = need.required();
            int slot = inputs.get(i);
            LogicalItemStack have = menu.get(slot);
            if (have.count() == req.count()) {
                menu.clear(slot);
            } else {
                menu.set(slot, have.withCount(have.count() - req.count()));
            }
        }
        return true;
    }
}