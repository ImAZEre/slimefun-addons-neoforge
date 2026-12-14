package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Set;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Returns empty buckets after water-bucket recipe inputs are consumed. */
public final class GastroFluidIngredients {
    private static final String WATER_BUCKET = "minecraft:water_bucket";
    private static final String BUCKET = "minecraft:bucket";

    private GastroFluidIngredients() {}

    public static void refundBuckets(BlockMenu menu, SlimefunRecipe recipe, Set<Integer> preferSlots) {
        Objects.requireNonNull(menu, "menu");
        Objects.requireNonNull(recipe, "recipe");
        if (!usesWaterBucket(recipe)) {
            return;
        }
        LogicalItemStack empty = LogicalItemStack.ofVanilla(BUCKET, 1);
        for (int slot : preferSlots) {
            if (menu.get(slot).isEmpty()) {
                menu.set(slot, empty);
                return;
            }
        }
        MenuProcessing.insertOutput(menu, empty);
    }

    private static boolean usesWaterBucket(SlimefunRecipe recipe) {
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient.vanillaItemId().filter(WATER_BUCKET::equals).isPresent()) {
                return true;
            }
        }
        return false;
    }
}