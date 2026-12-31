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
        axe(recipes, BasicTools.AURUM_AXE);
        axe(recipes, BasicTools.TITANIUM_AXE);
    }

    private static void axe(RecipeRegistry recipes, io.github.imazere.slimefun.api.item.SlimefunItemId result) {
        io.github.imazere.slimefun.api.item.SlimefunItemId plate = plateForAxe(result);
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        Machines.GEAR_FABRICATOR_TYPE,
                        List.of(
                                RecipeIngredient.ofSlimefun(plate, 3),
                                RecipeIngredient.ofVanilla("minecraft:stick", 2))));
    }

    private static io.github.imazere.slimefun.api.item.SlimefunItemId plateForAxe(
            io.github.imazere.slimefun.api.item.SlimefunItemId result) {
        if (BasicTools.AURUM_AXE.equals(result)) {
            return Materials.AURUM_PLATE;
        }
        if (BasicTools.TITANIUM_AXE.equals(result)) {
            return Materials.TITANIUM_PLATE;
        }
        return Materials.ADAMANTIUM_PLATE;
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