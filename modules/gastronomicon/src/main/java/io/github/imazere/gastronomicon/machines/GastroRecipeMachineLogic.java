package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.ProcessingConsumerLogic;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Menu-backed workstation using core {@link ProcessingConsumerLogic}. */
public final class GastroRecipeMachineLogic implements TickingMachine {
    private final ProcessingConsumerLogic delegate;

    public GastroRecipeMachineLogic(
            String key,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            RecipeRegistry recipes,
            RecipeType recipeType,
            Supplier<Optional<BlockMenu>> menu) {
        Objects.requireNonNull(key, "key");
        this.delegate =
                new ProcessingConsumerLogic(
                        key,
                        Objects.requireNonNull(energy, "energy"),
                        energyPerTick,
                        ticksPerCycle,
                        Objects.requireNonNull(recipes, "recipes"),
                        Objects.requireNonNull(recipeType, "recipeType"),
                        Objects.requireNonNull(menu, "menu"));
    }

    public EnergyNode energy() {
        return delegate.energy();
    }

    public int cycles() {
        return delegate.cycles();
    }

    public int crafted() {
        return delegate.crafted();
    }

    public RecipeType recipeType() {
        return delegate.recipeType();
    }

    @Override
    public int tick() {
        return delegate.tick();
    }
}