package io.github.imazere.dynatech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.slimefun.api.catalog.gameplay.ProcessingConsumerLogic;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Menu-backed electric machine (coke oven, orechid, kitchen, petal, seed plucker, crafter).
 */
public final class RecipeMachineLogic implements TickingMachine {
    public static final RecipeType COKE_OVEN = new RecipeType(DynaTech.MOD_ID, "coal_coke_oven");
    public static final RecipeType AUTO_KITCHEN = new RecipeType(DynaTech.MOD_ID, "auto_kitchen");
    public static final RecipeType KITCHEN_CRAFTER = new RecipeType(DynaTech.MOD_ID, "kitchen_auto_crafter");
    public static final RecipeType PETAL_APOTHECARY = new RecipeType(DynaTech.MOD_ID, "petal_apothecary");
    public static final RecipeType SEED_PLUCKER = new RecipeType(DynaTech.MOD_ID, "seed_plucker");

    private final String key;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final ProcessingConsumerLogic delegate;

    public RecipeMachineLogic(
            String key,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            RecipeRegistry recipes,
            RecipeType recipeType,
            Supplier<Optional<BlockMenu>> menu) {
        this.key = Objects.requireNonNull(key, "key");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.delegate =
                new ProcessingConsumerLogic(
                        key,
                        energy,
                        energyPerTick,
                        ticksPerCycle,
                        recipes,
                        recipeType,
                        menu);
    }

    public String key() {
        return key;
    }

    public EnergyNode energy() {
        return delegate.energy();
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public int ticksPerCycle() {
        return ticksPerCycle;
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

    public static void registerRecipeTypes(RecipeRegistry recipes) {
        recipes.registerType(COKE_OVEN);
        recipes.registerType(AUTO_KITCHEN);
        recipes.registerType(KITCHEN_CRAFTER);
        recipes.registerType(PETAL_APOTHECARY);
        recipes.registerType(SEED_PLUCKER);
    }

    public static void registerDefaultRecipes(RecipeRegistry recipes) {
        registerRecipeTypes(recipes);
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.COAL_COKE, COKE_OVEN, RecipeIngredient.ofVanilla("minecraft:coal")));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.LIVINGROCK,
                AUTO_KITCHEN,
                RecipeIngredient.ofVanilla("minecraft:calcite")));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.LIVINGWOOD,
                AUTO_KITCHEN,
                RecipeIngredient.ofVanilla("minecraft:dark_oak_log")));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.COAL_COKE,
                KITCHEN_CRAFTER,
                RecipeIngredient.ofVanilla("minecraft:coal"),
                RecipeIngredient.ofVanilla("minecraft:coal")));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.LIVINGROCK,
                PETAL_APOTHECARY,
                RecipeIngredient.ofVanilla("minecraft:poppy")));
        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.STAINLESS_STEEL_INGOT,
                SEED_PLUCKER,
                RecipeIngredient.ofVanilla("minecraft:wheat_seeds")));
    }
}