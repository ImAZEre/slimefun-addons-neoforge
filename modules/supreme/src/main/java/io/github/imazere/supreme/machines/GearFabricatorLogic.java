package io.github.imazere.supreme.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Gear fabricator multiblock analogue ({@link Machines#GEAR_FABRICATOR_TYPE} shaped crafts). */
public final class GearFabricatorLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final RecipeRegistry recipes;
    private final Supplier<Optional<BlockMenu>> menu;
    private int produced;

    public GearFabricatorLogic(
            EnergyNode energy, long energyPerTick, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public int produced() {
        return produced;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        Optional<SlimefunRecipe> hit = MenuProcessing.findRecipe(recipes, Machines.GEAR_FABRICATOR_TYPE, live.get());
        if (hit.isEmpty()) {
            return 0;
        }
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        if (MenuProcessing.consumeAndProduce(live.get(), hit.get(), 1)) {
            produced++;
            return 1;
        }
        return 0;
    }
}