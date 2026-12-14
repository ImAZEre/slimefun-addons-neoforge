package io.github.imazere.foxymachines.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Upstream FoxyMachines menu machine recipe maps (GallowsDove/FoxyMachines). */
public final class FoxyMachineRecipes {
    private FoxyMachineRecipes() {}

    public static List<FoxyMachineRecipe> electricGoldRefineryRecipes(IngredientCatalog catalog) {
        List<FoxyMachineRecipe> list = new ArrayList<>();
        optionalCatalog(catalog, "gold_dust")
                .ifPresent(
                        dust ->
                                list.add(
                                        recipe(
                                                RecipeIngredient.ofSlimefun(dust, 1),
                                                LogicalItemStack.ofVanilla("minecraft:gold_ingot", 1))));
        optionalCatalog(catalog, "gold_24k")
                .ifPresent(
                        gold ->
                                list.add(
                                        recipe(
                                                RecipeIngredient.ofSlimefun(gold, 1),
                                                LogicalItemStack.ofVanilla("minecraft:gold_ingot", 1))));
        list.add(
                recipe(
                        RecipeIngredient.ofVanilla("minecraft:gold_nugget", 9),
                        LogicalItemStack.ofVanilla("minecraft:gold_ingot", 1)));
        return list;
    }

    public static List<FoxyMachineRecipe> potionMixerRecipes() {
        return List.of(
                recipe(
                        RecipeIngredient.ofSlimefun(Materials.PIXIE_QUEEN_HEART, 1),
                        LogicalItemStack.ofSlimefun(Materials.PIXIE_DUST, 1)),
                recipe(
                        RecipeIngredient.ofSlimefun(Materials.VILE_PUMPKIN, 1),
                        LogicalItemStack.ofSlimefun(Materials.VILE_SEEDS, 1)));
    }

    public static List<FoxyMachineRecipe> improvementForgeRecipes() {
        List<FoxyMachineRecipe> list = new ArrayList<>();
        list.add(
                forgeUpgrade(
                        Gear.HELMET_FRAME,
                        Gear.AQUATIC_HELMET));
        list.add(
                forgeUpgrade(
                        Gear.RESISTANT_CHESTPLATE_FRAME,
                        Gear.RESISTANT_CHESTPLATE));
        list.add(
                forgeUpgrade(
                        Gear.FIERY_LEGGINGS_FRAME,
                        Gear.FIERY_LEGGINGS));
        list.add(
                forgeUpgrade(
                        Gear.LIGHT_BOOTS_FRAME,
                        Gear.LIGHT_BOOTS));
        list.add(
                recipe(
                        List.of(
                                RecipeIngredient.ofSlimefun(Materials.IMPROVEMENT_CORE, 1),
                                RecipeIngredient.ofSlimefun(Gear.CURSED_SWORD, 1),
                                RecipeIngredient.ofSlimefun(Gear.CELESTIAL_SWORD, 1)),
                        LogicalItemStack.ofSlimefun(Gear.ELUCIDATOR, 1)));
        return list;
    }

    private static FoxyMachineRecipe forgeUpgrade(SlimefunItemId frame, SlimefunItemId upgraded) {
        return recipe(
                List.of(
                        RecipeIngredient.ofSlimefun(Materials.IMPROVEMENT_CORE, 1),
                        RecipeIngredient.ofSlimefun(frame, 1)),
                LogicalItemStack.ofSlimefun(upgraded, 1));
    }

    private static FoxyMachineRecipe recipe(RecipeIngredient input, LogicalItemStack output) {
        return new FoxyMachineRecipe(List.of(input), output);
    }

    private static FoxyMachineRecipe recipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
        return new FoxyMachineRecipe(inputs, output);
    }

    private static Optional<SlimefunItemId> optionalCatalog(IngredientCatalog catalog, String path) {
        return catalog.get(SlimefunItemId.parse("slimefun:" + path)).map(entry -> entry.id());
    }
}