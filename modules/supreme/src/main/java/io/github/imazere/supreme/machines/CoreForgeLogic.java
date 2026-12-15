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

/**
 * Core Forge multiblock logic: drains energy and crafts {@link Machines#CORE_FORGE_TYPE} recipes into
 * the output buffer (upstream core forge analogue).
 */
public final class CoreForgeLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 128L;
    public static final int TICKS_PER_CYCLE = 20;

    private final EnergyNode energy;
    private final RecipeRegistry recipes;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int produced;

    public CoreForgeLogic(EnergyNode energy, RecipeRegistry recipes, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public CoreForgeLogic(EnergyNode energy) {
        this(energy, null, Optional::empty);
    }

    public EnergyNode energy() {
        return energy;
    }

    public int produced() {
        return produced;
    }

    public int progress() {
        return progress;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty() || recipes == null) {
            return 0;
        }
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress < TICKS_PER_CYCLE) {
            return 1;
        }
        progress = 0;
        Optional<SlimefunRecipe> hit = MenuProcessing.findRecipe(recipes, Machines.CORE_FORGE_TYPE, live.get());
        if (hit.isEmpty()) {
            return 1;
        }
        if (MenuProcessing.consumeAndProduce(live.get(), hit.get(), 1)) {
            produced++;
        }
        return 1;
    }
}