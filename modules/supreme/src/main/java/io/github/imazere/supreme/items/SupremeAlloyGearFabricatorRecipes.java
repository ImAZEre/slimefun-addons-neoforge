package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Alloy tools on {@link Machines#GEAR_FABRICATOR_TYPE} (shapeless menu match — {@link
 * io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing#findRecipe} is shapeless).
 */
public final class SupremeAlloyGearFabricatorRecipes {
    private SupremeAlloyGearFabricatorRecipes() {}

    public static void register(RecipeRegistry recipes) {
        axe(recipes, BasicTools.ADAMANTIUM_AXE);
        shovel(recipes, BasicTools.ADAMANTIUM_SHOVEL);
    }

    private static void axe(RecipeRegistry recipes, io.github.imazere.slimefun.api.item.SlimefunItemId result) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        Machines.GEAR_FABRICATOR_TYPE,
                        List.of(
                                RecipeIngredient.ofSlimefun(Materials.ADAMANTIUM_PLATE, 3),
                                RecipeIngredient.ofVanilla("minecraft:stick", 2))));
    }

    private static void shovel(RecipeRegistry recipes, io.github.imazere.slimefun.api.item.SlimefunItemId result) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        Machines.GEAR_FABRICATOR_TYPE,
                        List.of(
                                RecipeIngredient.ofSlimefun(Materials.ADAMANTIUM_PLATE, 1),
                                RecipeIngredient.ofVanilla("minecraft:stick", 2))));
    }
}