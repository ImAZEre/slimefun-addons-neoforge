package io.github.imazere.gastronomicon.items;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Registers upstream ItemSetup 3×3 crafts as shapeless lists (non-empty cells only). */
public final class GastroCraftGrid {
    private GastroCraftGrid() {}

    public static void registerEct(RecipeRegistry recipes, SlimefunItemId result, RecipeIngredient... grid9) {
        if (grid9.length != 9) {
            throw new IllegalArgumentException("expected 9 grid slots");
        }
        List<RecipeIngredient> ingredients = new ArrayList<>();
        for (RecipeIngredient slot : grid9) {
            if (slot != null) {
                ingredients.add(slot);
            }
        }
        recipes.register(
                SlimefunRecipe.ofIngredients(result, RecipeType.ENHANCED_CRAFTING_TABLE, ingredients));
    }

    public static void registerArmorForge(RecipeRegistry recipes, SlimefunItemId result, RecipeIngredient... grid9) {
        if (grid9.length != 9) {
            throw new IllegalArgumentException("expected 9 grid slots");
        }
        List<RecipeIngredient> ingredients = new ArrayList<>();
        for (RecipeIngredient slot : grid9) {
            if (slot != null) {
                ingredients.add(slot);
            }
        }
        recipes.register(SlimefunRecipe.ofIngredients(result, RecipeType.ARMOR_FORGE, ingredients));
    }
}