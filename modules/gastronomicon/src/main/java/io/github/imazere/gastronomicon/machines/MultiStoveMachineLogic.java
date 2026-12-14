package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import java.util.Set;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Multi-stove consumer that only completes crafts when heat matches the recipe. */
public final class MultiStoveMachineLogic implements TickingMachine {
    public static final Set<Integer> RECIPE_INPUT_SLOTS = Set.of(11, 12);

    private final String name;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final RecipeRegistry recipes;
    private final RecipeType recipeType;
    private final Supplier<Optional<BlockMenu>> menu;
    private final Supplier<MachineLocation> location;
    private final Supplier<java.util.UUID> attributedPlayer;
    private int progress;
    private int cycles;
    private int crafted;

    public MultiStoveMachineLogic(
            String name,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            RecipeRegistry recipes,
            RecipeType recipeType,
            Supplier<Optional<BlockMenu>> menu,
            Supplier<MachineLocation> location,
            Supplier<java.util.UUID> attributedPlayer) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.recipeType = Objects.requireNonNull(recipeType, "recipeType");
        this.menu = Objects.requireNonNull(menu, "menu");
        this.location = Objects.requireNonNull(location, "location");
        this.attributedPlayer = Objects.requireNonNull(attributedPlayer, "attributedPlayer");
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
        MultiStoveTemperature heat = MultiStoveTemperatureStore.get(location.get());
        Optional<SlimefunRecipe> recipe = findStoveRecipe(recipes, recipeType, live.get(), heat);
        final Optional<SlimefunRecipe> match = recipe;
        java.util.UUID playerId = attributedPlayer.get();
        Runnable craft =
                () -> {
                    if (match.isPresent()
                            && MultiStoveToolRequirements.hasRequiredTool(live.get(), match.get().result())
                            && GastroStationContainers.hasRequiredContainer(
                                    live.get(), GastroStationContainerSlots.COMPACT, match.get().result())
                            && GastroStationRecipeProcessing.consumeAndProduce(
                                    live.get(), match.get(), 1, GastroStationContainerSlots.COMPACT)) {
                        crafted++;
                    }
                };
        if (playerId != null) {
            GastroStationCrafterContext.runAs(playerId, craft);
        } else {
            craft.run();
        }
        return 1;
    }

    static Optional<SlimefunRecipe> findStoveRecipe(
            RecipeRegistry recipes, RecipeType type, BlockMenu menu, MultiStoveTemperature heat) {
        Optional<SlimefunRecipe> match =
                GastroFilteredMenuProcessing.findRecipe(recipes, type, menu, RECIPE_INPUT_SLOTS);
        if (match.isEmpty()) {
            return Optional.empty();
        }
        MultiStoveTemperature required = MultiStoveRecipeTemperatures.required(match.get().result());
        return required == heat ? match : Optional.empty();
    }
}