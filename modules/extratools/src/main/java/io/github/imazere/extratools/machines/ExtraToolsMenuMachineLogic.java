package io.github.imazere.extratools.machines;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Electric consumer that matches {@link ExtraToolsMachineRecipe}s against menu inputs and pushes
 * logical outputs (vanilla or Slimefun).
 */
public final class ExtraToolsMenuMachineLogic implements TickingMachine {
    private final String name;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final List<ExtraToolsMachineRecipe> recipes;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int cycles;
    private int crafted;

    public ExtraToolsMenuMachineLogic(
            String name,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            List<ExtraToolsMachineRecipe> recipes,
            Supplier<Optional<BlockMenu>> menu) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.recipes = List.copyOf(Objects.requireNonNull(recipes, "recipes"));
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public String name() {
        return name;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int cycles() {
        return cycles;
    }

    public int crafted() {
        return crafted;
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
        cycles++;
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        findRecipe(live.get()).ifPresent(recipe -> {
            if (consumeAndProduce(live.get(), recipe)) {
                crafted++;
            }
        });
        return 1;
    }

    private Optional<ExtraToolsMachineRecipe> findRecipe(BlockMenu blockMenu) {
        for (ExtraToolsMachineRecipe recipe : recipes) {
            if (matches(blockMenu, recipe.inputs())) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    private static boolean matches(BlockMenu menu, List<RecipeIngredient> ingredients) {
        for (RecipeIngredient ingredient : ingredients) {
            if (countMatching(menu, ingredient) < ingredient.count()) {
                return false;
            }
        }
        return true;
    }

    private static boolean consumeAndProduce(BlockMenu menu, ExtraToolsMachineRecipe recipe) {
        if (!canFitAll(menu, recipe.outputs())) {
            return false;
        }
        if (!MenuProcessing.consumeIngredients(menu, recipe.inputs())) {
            return false;
        }
        for (LogicalItemStack output : recipe.outputs()) {
            if (MenuProcessing.insertOutput(menu, output) != 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean canFitAll(BlockMenu menu, List<LogicalItemStack> outputs) {
        for (LogicalItemStack output : outputs) {
            if (!canFit(menu, output)) {
                return false;
            }
        }
        return !outputs.isEmpty();
    }

    private static boolean canFit(BlockMenu menu, LogicalItemStack output) {
        if (output.isEmpty()) {
            return false;
        }
        int remaining = output.count();
        for (int slot = 0; slot < menu.size(); slot++) {
            if (!isOutputSlot(menu, slot)) {
                continue;
            }
            LogicalItemStack current = menu.get(slot);
            if (current.isEmpty()) {
                return true;
            }
            if (current.sameItem(output)) {
                remaining -= Math.min(remaining, 64 - current.count());
                if (remaining <= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int countMatching(BlockMenu menu, RecipeIngredient ingredient) {
        int total = 0;
        for (int slot = 0; slot < menu.size(); slot++) {
            if (!isInputSlot(menu, slot)) {
                continue;
            }
            LogicalItemStack stack = menu.get(slot);
            if (ingredient.matches(stack)) {
                total += stack.count();
            }
        }
        return total;
    }

    private static boolean isInputSlot(BlockMenu menu, int slot) {
        MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
        return role == MenuSlotRole.INPUT || role == MenuSlotRole.BOTH;
    }

    private static boolean isOutputSlot(BlockMenu menu, int slot) {
        MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
        return role == MenuSlotRole.OUTPUT || role == MenuSlotRole.BOTH;
    }
}