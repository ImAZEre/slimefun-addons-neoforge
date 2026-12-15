package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Menu-backed workstation with upstream container catalyst slots. */
public final class GastroRecipeMachineLogic implements TickingMachine {
    private final GastroStationConsumerLogic delegate;

    public GastroRecipeMachineLogic(
            String key,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            RecipeRegistry recipes,
            RecipeType recipeType,
            Set<Integer> recipeInputSlots,
            Set<Integer> containerSlots,
            Set<Integer> toolSlots,
            Set<Integer> waterCatalystSlots,
            Supplier<Optional<BlockMenu>> menu,
            java.util.function.Supplier<java.util.UUID> attributedPlayer) {
        Objects.requireNonNull(key, "key");
        this.delegate =
                new GastroStationConsumerLogic(
                        key,
                        Objects.requireNonNull(energy, "energy"),
                        energyPerTick,
                        ticksPerCycle,
                        Objects.requireNonNull(recipes, "recipes"),
                        Objects.requireNonNull(recipeType, "recipeType"),
                        Objects.requireNonNull(recipeInputSlots, "recipeInputSlots"),
                        containerSlots,
                        toolSlots,
                        Objects.requireNonNull(waterCatalystSlots, "waterCatalystSlots"),
                        Objects.requireNonNull(menu, "menu"),
                        Objects.requireNonNull(attributedPlayer, "attributedPlayer"));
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