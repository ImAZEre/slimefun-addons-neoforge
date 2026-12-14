package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Supplier;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Electric kitchen that follows a programmed chef android's gastro recipe. */
public final class ElectricKitchenChefLogic implements TickingMachine {
    private static final int ANDROID_SLOT = 17;
    public static final Set<Integer> RECIPE_INPUT_SLOTS = Set.of(10, 11, 12, 19, 20, 21);

    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final RecipeRegistry recipes;
    private final RecipeType recipeType;
    private final Supplier<Optional<BlockMenu>> menu;
    private final Supplier<UUID> attributedPlayer;
    private int progress;
    private int crafted;

    public ElectricKitchenChefLogic(
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            RecipeRegistry recipes,
            RecipeType recipeType,
            Supplier<Optional<BlockMenu>> menu,
            Supplier<UUID> attributedPlayer) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.recipes = Objects.requireNonNull(recipes, "recipes");
        this.recipeType = Objects.requireNonNull(recipeType, "recipeType");
        this.menu = Objects.requireNonNull(menu, "menu");
        this.attributedPlayer = Objects.requireNonNull(attributedPlayer, "attributedPlayer");
    }

    public int crafted() {
        return crafted;
    }

    public EnergyNode energy() {
        return energy;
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
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        BlockMenu blockMenu = live.get();
        var androidStack = LogicalItemStackBridge.toItemStack(blockMenu.get(ANDROID_SLOT));
        Optional<SlimefunItemId> foodId = GastroChefAndroidData.readFood(androidStack);
        if (foodId.isEmpty()) {
            return 1;
        }
        Optional<SlimefunRecipe> matched = Optional.empty();
        for (RecipeType stationType : Machines.kitchenStationTypes()) {
            Optional<SlimefunRecipe> candidate =
                    GastroFilteredMenuProcessing.findRecipe(recipes, stationType, blockMenu, RECIPE_INPUT_SLOTS);
            if (candidate.isPresent()
                    && candidate.get().result().equals(foodId.get())
                    && GastroStationContainers.hasRequiredContainer(
                            blockMenu, GastroStationContainerSlots.WORKBENCH, candidate.get().result())
                    && GastroStationTools.hasRequiredTools(
                            blockMenu, candidate.get().result(), GastroStationToolSlots.WORKBENCH)) {
                matched = candidate;
                break;
            }
        }
        if (matched.isEmpty()) {
            return 1;
        }
        final Optional<SlimefunRecipe> toCraft = matched;
        Runnable produce =
                () -> {
                    if (GastroStationRecipeProcessing.consumeAndProduce(
                            blockMenu, toCraft.get(), 1, GastroStationContainerSlots.WORKBENCH)) {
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