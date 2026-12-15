package io.github.imazere.infinityexpansion.recipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Addon-local 6×6 shaped matching for {@link Blocks#INFINITY_FORGE_TYPE}. */
public final class InfinityForgeMatcher {
    public static final int GRID_SIZE = 36;

    private final List<SlimefunRecipe> recipes = new ArrayList<>();

    private InfinityForgeMatcher() {}

    public static InfinityForgeMatcher create() {
        return new InfinityForgeMatcher();
    }

    public void register(SlimefunRecipe recipe) {
        Objects.requireNonNull(recipe, "recipe");
        if (!recipe.type().equals(Blocks.INFINITY_FORGE_TYPE)) {
            throw new IllegalArgumentException("wrong type: " + recipe.type());
        }
        if (recipe.ingredients().size() != GRID_SIZE) {
            throw new IllegalArgumentException(
                    "forge recipe needs " + GRID_SIZE + " slots, got " + recipe.ingredients().size());
        }
        recipes.add(recipe);
    }

    public List<SlimefunRecipe> recipes() {
        return List.copyOf(recipes);
    }

    public Optional<SlimefunRecipe> findCrafting(List<LogicalItemStack> offered) {
        if (offered.size() != GRID_SIZE) {
            return Optional.empty();
        }
        for (SlimefunRecipe recipe : recipes) {
            if (RecipeMatcher.matchesShaped(recipe, offered)) {
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    public static List<LogicalItemStack> toGrid(List<RecipeIngredient> ingredients) {
        List<LogicalItemStack> grid = new ArrayList<>(GRID_SIZE);
        for (RecipeIngredient ing : ingredients) {
            grid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
        }
        return grid;
    }

    public static boolean isForgeType(RecipeType type) {
        return Blocks.INFINITY_FORGE_TYPE.equals(type);
    }
}