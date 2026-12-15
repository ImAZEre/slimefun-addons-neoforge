package io.github.imazere.simpleutils.recipe;

import java.util.List;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** 9-slot shaped grids for {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry#findCrafting}. */
public final class SimpleUtilsRecipeShapes {
    private SimpleUtilsRecipeShapes() {}

    public static List<RecipeIngredient> wrenchGrid(SlimefunItemId aluminum, SlimefunItemId silver) {
        return List.of(
                RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(silver),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.EMPTY_SLOT);
    }

    public static List<RecipeIngredient> elevatorGrid() {
        RecipeIngredient quartz = RecipeIngredient.ofVanilla("minecraft:quartz_block", 1);
        RecipeIngredient pearl = RecipeIngredient.ofVanilla("minecraft:ender_pearl", 1);
        return List.of(
                quartz, quartz, quartz,
                quartz, pearl, quartz,
                quartz, quartz, quartz);
    }

    public static List<RecipeIngredient> workbenchGrid() {
        return List.of(
                RecipeIngredient.ofVanilla("minecraft:crafting_table", 1),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT);
    }

    public static List<RecipeIngredient> sieveStructureGrid() {
        return List.of(
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:oak_trapdoor", 1),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:composter", 1),
                RecipeIngredient.EMPTY_SLOT);
    }
}