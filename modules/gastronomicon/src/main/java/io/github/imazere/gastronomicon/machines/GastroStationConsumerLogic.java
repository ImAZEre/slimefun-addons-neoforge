package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Electric/manual workstation consumer with upstream container gating. */
public final class GastroStationConsumerLogic implements TickingMachine {
    private final String name;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final RecipeRegistry recipes;
    private final RecipeType recipeType;
    private final Set<Integer> recipeInputSlots;
    private final Set<Integer> containerSlots;
    private final Set<Integer> toolSlots;
    private final Set<Integer> waterCatalystSlots;
    private final Supplier<Optional<BlockMenu>> menu;
    private final Supplier<UUID> attributedPlayer;
    private int progress;
    private int cycles;
    private int crafted;

    public GastroStationConsumerLogic(
            String name,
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
            Supplier<UUID> attributedPlayer) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.recipeType = Objects.requireNonNull(recipeType, "recipeType");
        this.recipeInputSlots = Set.copyOf(Objects.requireNonNull(recipeInputSlots, "recipeInputSlots"));
        this.containerSlots = Set.copyOf(Objects.requireNonNull(containerSlots, "containerSlots"));
        this.toolSlots = Set.copyOf(Objects.requireNonNull(toolSlots, "toolSlots"));
        this.waterCatalystSlots =
                Set.copyOf(Objects.requireNonNull(waterCatalystSlots, "waterCatalystSlots"));
        this.menu = Objects.requireNonNull(menu, "menu");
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
        BlockMenu blockMenu = live.get();
        Optional<SlimefunRecipe> recipe =
                GastroFilteredMenuProcessing.findRecipe(recipes, recipeType, blockMenu, recipeInputSlots);
        if (recipe.isPresent()
                && !GastroStationContainers.hasRequiredContainer(
                        blockMenu, containerSlots, recipe.get().result())) {
            recipe = Optional.empty();
        }
        if (recipe.isPresent()
                && !GastroStationTools.hasRequiredTools(blockMenu, recipe.get().result(), toolSlots)) {
            recipe = Optional.empty();
        }
        if (recipe.isPresent()
                && GastroFermenterWater.requiresCatalyst(recipeType)
                && !GastroFermenterWater.hasCatalyst(blockMenu, waterCatalystSlots)) {
            recipe = Optional.empty();
        }
        final Optional<SlimefunRecipe> match = recipe;
        Runnable produce =
                () -> {
                    if (match.isPresent()
                            && GastroStationRecipeProcessing.consumeAndProduce(
                                    blockMenu, match.get(), 1, containerSlots)) {
                        crafted++;
                    }
                };
        UUID playerId = attributedPlayer.get();
        if (playerId != null) {
            GastroStationCrafterContext.runAs(playerId, produce);
        } else {
            produce.run();
        }
        return 1;
    }
}