package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Menu-backed workstation: shapeless match on the 3×3 grid, tools excluded, upstream output counts. */
public final class GastroRecipeMachineLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final RecipeRegistry recipes;
    private final RecipeType recipeType;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int cycles;
    private int crafted;

    public GastroRecipeMachineLogic(
            String key,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            RecipeRegistry recipes,
            RecipeType recipeType,
            Supplier<Optional<BlockMenu>> menu) {
        Objects.requireNonNull(key, "key");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.recipeType = Objects.requireNonNull(recipeType, "recipeType");
        this.menu = Objects.requireNonNull(menu, "menu");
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

    public RecipeType recipeType() {
        return recipeType;
    }

    @Override
    public int tick() {
        if (energyPerTick > 0 && energy.extract(energyPerTick) < energyPerTick) {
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
        Optional<SlimefunRecipe> recipe =
                GastroFilteredMenuProcessing.findRecipe(
                        recipes, recipeType, live.get(), GastroWorkstationSlots.INGREDIENTS);
        if (recipe.isEmpty()) {
            return 1;
        }
        if (!GastroRecipeMeta.hasRequiredTools(live.get(), recipe.get().result())) {
            return 1;
        }
        int amount = GastroRecipeMeta.outputAmount(recipe.get().result());
        if (MenuProcessing.consumeAndProduce(live.get(), recipe.get(), amount)) {
            crafted++;
        }
        return 1;
    }
}
