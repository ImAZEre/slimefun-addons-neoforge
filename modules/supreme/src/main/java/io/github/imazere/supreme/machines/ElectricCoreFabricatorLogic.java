package io.github.imazere.supreme.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Electric core fabricators I–III — processes {@link SupremeElectricCoreFabricatorRecipes}. */
public final class ElectricCoreFabricatorLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final RecipeRegistry recipes;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int produced;

    public ElectricCoreFabricatorLogic(
            EnergyNode energy,
            long energyPerTick,
            int speed,
            RecipeRegistry recipes,
            Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, 20 / Math.max(1, speed));
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public int produced() {
        return produced;
    }

    public EnergyNode energy() {
        return energy;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        Optional<SlimefunRecipe> hit =
                MenuProcessing.findRecipe(recipes, SupremeElectricCoreFabricatorRecipes.TYPE, live.get());
        if (hit.isEmpty()) {
            return 1;
        }
        if (MenuProcessing.consumeAndProduce(live.get(), hit.get(), 1)) {
            produced++;
        }
        return 1;
    }
}