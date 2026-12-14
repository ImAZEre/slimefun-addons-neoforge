package io.github.imazere.extratools.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
        optionalCatalog(catalog, "gold_24k_block")
                .ifPresent(id -> list.add(recipe(
                        RecipeIngredient.ofSlimefun(id, 1),
                        LogicalItemStack.ofVanilla("minecraft:gold_block", 1))));
        addGoldKarat(list, catalog, "gold_4k", 4);
        addGoldKarat(list, catalog, "gold_6k", 9);
        addGoldKarat(list, catalog, "gold_8k", 13);
        addGoldKarat(list, catalog, "gold_10k", 18);
        addGoldKarat(list, catalog, "gold_12k", 22);
        addGoldKarat(list, catalog, "gold_14k", 27);
        addGoldKarat(list, catalog, "gold_16k", 31);
        addGoldKarat(list, catalog, "gold_18k", 36);
        addGoldKarat(list, catalog, "gold_20k", 40);
        addGoldKarat(list, catalog, "gold_22k", 45);
        addGoldKarat(list, catalog, "gold_24k", 49);
        list.add(recipe(
                RecipeIngredient.ofVanilla("minecraft:gold_ingot", 1),
                LogicalItemStack.ofSlimefun(goldDust, 1)));
        return list;
    }

    public static List<ExtraToolsMachineRecipe> electricComposterRecipes() {
        List<ExtraToolsMachineRecipe> list = new ArrayList<>();
        for (String leaf : VANILLA_LEAVES) {
            list.add(recipe(
                    RecipeIngredient.ofVanilla(leaf, 8),
                    LogicalItemStack.ofVanilla("minecraft:dirt", 1)));
        }
        for (String sapling : VANILLA_SAPLINGS) {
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
                multiOutput(
                        RecipeIngredient.ofVanilla("minecraft:water_bucket", 1),
                        LogicalItemStack.ofVanilla("minecraft:bucket", 1),
                        LogicalItemStack.ofSlimefun(salt, 4)),
                multiOutput(
                        RecipeIngredient.ofVanilla("minecraft:lava_bucket", 1),
                        LogicalItemStack.ofVanilla("minecraft:bucket", 1),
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

    private static final List<String> VANILLA_LEAVES = List.of(
            "minecraft:oak_leaves",
            "minecraft:spruce_leaves",
            "minecraft:birch_leaves",
            "minecraft:jungle_leaves",
            "minecraft:acacia_leaves",
            "minecraft:dark_oak_leaves",
            "minecraft:mangrove_leaves",
            "minecraft:cherry_leaves",
            "minecraft:azalea_leaves",
            "minecraft:flowering_azalea_leaves");

    private static final List<String> VANILLA_SAPLINGS = List.of(
            "minecraft:oak_sapling",
            "minecraft:spruce_sapling",
            "minecraft:birch_sapling",
            "minecraft:jungle_sapling",
            "minecraft:acacia_sapling",
            "minecraft:dark_oak_sapling",
            "minecraft:mangrove_propagule",
            "minecraft:cherry_sapling");

    private static ExtraToolsMachineRecipe recipe(RecipeIngredient input, LogicalItemStack output) {
        return new ExtraToolsMachineRecipe(List.of(input), output);
    }

    private static ExtraToolsMachineRecipe multiOutput(
            RecipeIngredient input, LogicalItemStack first, LogicalItemStack second) {
        return new ExtraToolsMachineRecipe(List.of(input), List.of(first, second));
    }

    private static void addGoldKarat(
            List<ExtraToolsMachineRecipe> list, IngredientCatalog catalog, String path, int nuggets) {
        optionalCatalog(catalog, path)
                .ifPresent(id -> list.add(recipe(
                        RecipeIngredient.ofSlimefun(id, 1),
                        LogicalItemStack.ofVanilla("minecraft:gold_nugget", nuggets))));
    }

    private static Optional<SlimefunItemId> optionalCatalog(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id).map(entry -> entry.id());
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}