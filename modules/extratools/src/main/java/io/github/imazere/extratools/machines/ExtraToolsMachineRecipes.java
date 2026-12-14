package io.github.imazere.extratools.machines;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;

/** Upstream ExtraTools machine recipes (Alessio-Colombo/ExtraTools implementation/). */
public final class ExtraToolsMachineRecipes {
    public static final RecipeType PULVERIZER = new RecipeType(ExtraTools.MOD_ID, "pulverizer");
    public static final RecipeType GOLD_TRANSMUTER = new RecipeType(ExtraTools.MOD_ID, "gold_transmuter");
    public static final RecipeType ELECTRIC_COMPOSTER = new RecipeType(ExtraTools.MOD_ID, "electric_composter");
    public static final RecipeType ELECTRIC_COMPOSTER_2 = new RecipeType(ExtraTools.MOD_ID, "electric_composter_2");
    public static final RecipeType VAPORIZER = new RecipeType(ExtraTools.MOD_ID, "vaporizer");
    public static final RecipeType CONCRETE_FACTORY = new RecipeType(ExtraTools.MOD_ID, "concrete_factory");

    private ExtraToolsMachineRecipes() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(PULVERIZER);
        recipes.registerType(GOLD_TRANSMUTER);
        recipes.registerType(ELECTRIC_COMPOSTER);
        recipes.registerType(ELECTRIC_COMPOSTER_2);
        recipes.registerType(VAPORIZER);
        recipes.registerType(CONCRETE_FACTORY);
    }

    public static List<ExtraToolsMachineRecipe> pulverizerRecipes() {
        List<ExtraToolsMachineRecipe> list = new ArrayList<>();
        for (String stone :
                List.of("minecraft:stone", "minecraft:granite", "minecraft:diorite", "minecraft:andesite")) {
            list.add(recipe(
                    RecipeIngredient.ofVanilla(stone, 4),
                    LogicalItemStack.ofVanilla("minecraft:sand", 1)));
        }
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:cobblestone", 4),
                LogicalItemStack.ofVanilla("minecraft:sand", 1)));
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:gravel", 4),
                LogicalItemStack.ofVanilla("minecraft:sand", 1)));
        for (String soil :
                List.of(
                        "minecraft:grass_block",
                        "minecraft:dirt",
                        "minecraft:coarse_dirt",
                        "minecraft:podzol")) {
            list.add(recipe(
                    RecipeIngredient.ofVanilla(soil, 4),
                    LogicalItemStack.ofVanilla("minecraft:sand", 1)));
        }
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:netherrack", 4),
                LogicalItemStack.ofVanilla("minecraft:soul_sand", 1)));
        return list;
    }

    public static List<ExtraToolsMachineRecipe> goldTransmuterRecipes(IngredientCatalog catalog) {
        SlimefunItemId goldDust = catalogId(catalog, "gold_dust");
        List<ExtraToolsMachineRecipe> list = new ArrayList<>();
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:gold_block", 1),
                LogicalItemStack.ofVanilla("minecraft:gold_block", 1)));
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:gold_ingot", 1),
                LogicalItemStack.ofSlimefun(goldDust, 1)));
        return list;
    }

    public static List<ExtraToolsMachineRecipe> electricComposterRecipes() {
        List<ExtraToolsMachineRecipe> list = new ArrayList<>();
        for (String leaf :
                List.of(
                        "minecraft:oak_leaves",
                        "minecraft:spruce_leaves",
                        "minecraft:birch_leaves",
                        "minecraft:jungle_leaves")) {
            list.add(recipe(
                    RecipeIngredient.ofVanilla(leaf, 8),
                    LogicalItemStack.ofVanilla("minecraft:dirt", 1)));
        }
        for (String sapling :
                List.of("minecraft:oak_sapling", "minecraft:birch_sapling", "minecraft:spruce_sapling")) {
            list.add(recipe(
                    RecipeIngredient.ofVanilla(sapling, 8),
                    LogicalItemStack.ofVanilla("minecraft:dirt", 1)));
        }
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:stone", 4),
                LogicalItemStack.ofVanilla("minecraft:netherrack", 1)));
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:sand", 2),
                LogicalItemStack.ofVanilla("minecraft:soul_sand", 1)));
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:wheat", 4),
                LogicalItemStack.ofVanilla("minecraft:nether_wart", 1)));
        return list;
    }

    public static List<ExtraToolsMachineRecipe> vaporizerRecipes(IngredientCatalog catalog) {
        SlimefunItemId salt = catalogId(catalog, "salt");
        SlimefunItemId sulfate = catalogId(catalog, "sulfate");
        return List.of(
                recipe(
                        RecipeIngredient.ofVanilla("minecraft:water_bucket", 1),
                        LogicalItemStack.ofSlimefun(salt, 4)),
                recipe(
                        RecipeIngredient.ofVanilla("minecraft:lava_bucket", 1),
                        LogicalItemStack.ofSlimefun(sulfate, 16)),
                recipe(
                        RecipeIngredient.ofVanilla("minecraft:magma_block", 1),
                        LogicalItemStack.ofSlimefun(sulfate, 1)));
    }

    public static List<ExtraToolsMachineRecipe> concreteFactoryRecipes() {
        List<ExtraToolsMachineRecipe> list = new ArrayList<>();
        for (String color :
                List.of(
                        "white",
                        "orange",
                        "magenta",
                        "light_blue",
                        "yellow",
                        "lime",
                        "pink",
                        "gray",
                        "light_gray",
                        "cyan",
                        "purple",
                        "blue",
                        "brown",
                        "green",
                        "red",
                        "black")) {
            list.add(recipe(
                    RecipeIngredient.ofVanilla("minecraft:" + color + "_concrete_powder", 8),
                    LogicalItemStack.ofVanilla("minecraft:" + color + "_concrete", 8)));
        }
        return list;
    }

    private static ExtraToolsMachineRecipe recipe(RecipeIngredient input, LogicalItemStack output) {
        return new ExtraToolsMachineRecipe(List.of(input), output);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}