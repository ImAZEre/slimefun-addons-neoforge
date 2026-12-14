package io.github.imazere.fluffymachines.machines;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Machine recipe maps + addon {@link RecipeType} registrations for FluffyMachines. */
public final class FluffyMachineRecipes {
    public static final RecipeType TABLE_SAW = new RecipeType("slimefun", "table_saw");

    private FluffyMachineRecipes() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(TABLE_SAW);
    }

    public static void registerSampleRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId copper = catalogId(catalog, "copper_ingot");
        recipes.register(SlimefunRecipe.ofIngredients(
                ToolsAndMisc.HELICOPTER_HAT,
                RecipeType.MAGIC_WORKBENCH,
                RecipeIngredient.ofSlimefun(copper, 1),
                RecipeIngredient.ofVanilla("minecraft:leather", 1)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ToolsAndMisc.FIREPROOF_RUNE,
                RecipeType.MAGIC_WORKBENCH,
                RecipeIngredient.ofSlimefun(copper, 4),
                RecipeIngredient.ofSlimefun(catalogId(catalog, "blistering_ingot"), 1)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ToolsAndMisc.ANCIENT_BOOK,
                RecipeType.ANCIENT_ALTAR,
                RecipeIngredient.ofSlimefun(catalogId(catalog, "steel_ingot"), 1),
                RecipeIngredient.ofSlimefun(motor, 1),
                RecipeIngredient.ofVanilla("minecraft:book", 1)));
        recipes.register(SlimefunRecipe.ofIngredients(
                SlimefunItemId.parse("slimefun:oak_wood"),
                TABLE_SAW,
                RecipeIngredient.ofVanilla("minecraft:oak_log")));
    }

    public static List<FluffyMachineRecipe> dustFabricatorRecipes(IngredientCatalog catalog) {
        SlimefunItemId ironDust = catalogId(catalog, "iron_dust");
        List<FluffyMachineRecipe> list = new ArrayList<>();
        for (String cobble :
                List.of(
                        "minecraft:cobblestone",
                        "minecraft:andesite",
                        "minecraft:diorite",
                        "minecraft:granite")) {
            list.add(recipe(
                    RecipeIngredient.ofVanilla(cobble, 1),
                    LogicalItemStack.ofSlimefun(ironDust, 1)));
        }
        return list;
    }

    public static List<FluffyMachineRecipe> dustRecyclerRecipes(IngredientCatalog catalog) {
        SlimefunItemId sifted = catalogId(catalog, "sifted_ore");
        List<FluffyMachineRecipe> list = new ArrayList<>();
        for (String dust : List.of("iron_dust", "copper_dust", "gold_dust", "zinc_dust")) {
            list.add(recipe(
                    RecipeIngredient.ofSlimefun(catalogId(catalog, dust), 8),
                    LogicalItemStack.ofSlimefun(sifted, 1)));
        }
        return list;
    }

    public static List<FluffyMachineRecipe> smartFactoryRecipes(IngredientCatalog catalog) {
        SlimefunItemId carbon = catalogId(catalog, "carbon");
        SlimefunItemId synthetic = catalogId(catalog, "synthetic_diamond");
        return List.of(
                recipe(
                        RecipeIngredient.ofSlimefun(carbon, 8),
                        LogicalItemStack.ofSlimefun(synthetic, 1)),
                recipe(
                        RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                        LogicalItemStack.ofVanilla("minecraft:stone", 64)));
    }

    public static List<FluffyMachineRecipe> disenchanterRecipes(IngredientCatalog catalog) {
        SlimefunItemId goldDust = catalogId(catalog, "gold_dust");
        return List.of(recipe(
                RecipeIngredient.ofSlimefun(ToolsAndMisc.ANCIENT_BOOK, 1),
                RecipeIngredient.ofVanilla("minecraft:enchanted_book", 1),
                LogicalItemStack.ofSlimefun(goldDust, 4)));
    }

    public static List<FluffyMachineRecipe> backpackLoaderRecipes() {
        return List.of(recipe(
                RecipeIngredient.ofVanilla("minecraft:chest", 1),
                RecipeIngredient.ofVanilla("minecraft:hopper", 1),
                LogicalItemStack.ofVanilla("minecraft:barrel", 1)));
    }

    public static List<FluffyMachineRecipe> backpackUnloaderRecipes() {
        return List.of(recipe(
                RecipeIngredient.ofVanilla("minecraft:barrel", 1),
                LogicalItemStack.ofVanilla("minecraft:chest", 1)));
    }

    public static List<FluffyMachineRecipe> superheatedFurnaceRecipes(IngredientCatalog catalog) {
        SlimefunItemId copperDust = catalogId(catalog, "copper_dust");
        SlimefunItemId copperIngot = catalogId(catalog, "copper_ingot");
        return List.of(recipe(
                RecipeIngredient.ofSlimefun(copperDust, 1), LogicalItemStack.ofSlimefun(copperIngot, 1)));
    }

    private static FluffyMachineRecipe recipe(RecipeIngredient input, LogicalItemStack output) {
        return new FluffyMachineRecipe(List.of(input), output);
    }

    private static FluffyMachineRecipe recipe(
            RecipeIngredient first, RecipeIngredient second, LogicalItemStack output) {
        return new FluffyMachineRecipe(List.of(first, second), output);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}