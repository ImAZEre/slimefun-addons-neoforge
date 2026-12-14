package io.github.imazere.gastronomicon.items;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Gastronomicon workstation tools and sickles (upstream ItemSetup recipes). */
public final class Tools {
    public static final SlimefunItemId ROLLING_PIN = GastroIds.id("rolling_pin");
    public static final SlimefunItemId BLENDER = GastroIds.id("blender");
    public static final SlimefunItemId MORTAR_AND_PESTLE = GastroIds.id("mortar_and_pestle");
    public static final SlimefunItemId PEELER = GastroIds.id("peeler");
    public static final SlimefunItemId WHISK = GastroIds.id("whisk");
    public static final SlimefunItemId DISTILLATION_CHAMBER = GastroIds.id("distillation_chamber");
    public static final SlimefunItemId BAKING_TRAY = GastroIds.id("baking_tray");
    public static final SlimefunItemId FRYING_PAN = GastroIds.id("frying_pan");
    public static final SlimefunItemId STEEL_POT = GastroIds.id("steel_pot");
    public static final SlimefunItemId STEEL_BOWL = GastroIds.id("steel_bowl");
    public static final SlimefunItemId STEEL_WIRE = GastroIds.id("steel_wire");
    public static final SlimefunItemId STEEL_SPRING = GastroIds.id("steel_spring");
    public static final SlimefunItemId CRAB_TRAP = GastroIds.id("crab_trap");
    public static final SlimefunItemId CHEFS_HAT = GastroIds.id("chefs_hat");
    public static final SlimefunItemId WOODEN_SICKLE = GastroIds.id("wooden_sickle");
    public static final SlimefunItemId STEEL_SICKLE = GastroIds.id("steel_sickle");
    public static final SlimefunItemId REINFORCED_SICKLE = GastroIds.id("reinforced_sickle");

    private Tools() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, GastroIds.item(ROLLING_PIN, "Rolling Pin"));
        bridge.registerBoundItem(items, GastroIds.item(BLENDER, "Blender"));
        bridge.registerBoundItem(items, GastroIds.item(MORTAR_AND_PESTLE, "Mortar and Pestle"));
        bridge.registerBoundItem(items, GastroIds.item(PEELER, "Peeler"));
        bridge.registerBoundItem(items, GastroIds.item(WHISK, "Whisk"));
        bridge.registerBoundItem(items, GastroIds.item(DISTILLATION_CHAMBER, "Distillation Chamber"));
        bridge.registerBoundItem(items, GastroIds.item(BAKING_TRAY, "Baking Tray"));
        bridge.registerBoundItem(items, GastroIds.item(FRYING_PAN, "Frying Pan"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_POT, "Steel Pot"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_BOWL, "Steel Bowl"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_WIRE, "Steel Wire"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_SPRING, "Steel Spring"));
        bridge.registerBoundItem(items, GastroIds.item(CRAB_TRAP, "Crab Trap"));
        bridge.registerBoundItem(items, GastroIds.item(CHEFS_HAT, "Chef's Hat"));
        bridge.registerBoundItem(items, GastroIds.item(WOODEN_SICKLE, "Wooden Sickle"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_SICKLE, "Steel Sickle"));
        bridge.registerBoundItem(items, GastroIds.item(REINFORCED_SICKLE, "Reinforced Sickle"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        ROLLING_PIN,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:stick")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        BLENDER,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.ELECTRIC_MOTOR),
                        RecipeIngredient.ofVanilla("minecraft:iron_bars"),
                        RecipeIngredient.ofVanilla("minecraft:bucket")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        MORTAR_AND_PESTLE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofVanilla("minecraft:bowl")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        PEELER,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:iron_nugget"),
                        RecipeIngredient.ofVanilla("minecraft:iron_nugget"),
                        RecipeIngredient.ofVanilla("minecraft:stick")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        WHISK,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(STEEL_WIRE),
                        RecipeIngredient.ofSlimefun(STEEL_WIRE),
                        RecipeIngredient.ofVanilla("minecraft:stick")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        DISTILLATION_CHAMBER,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        BAKING_TRAY,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        FRYING_PAN,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        STEEL_POT,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        STEEL_BOWL,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        STEEL_WIRE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        STEEL_SPRING,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(STEEL_WIRE),
                        RecipeIngredient.ofSlimefun(STEEL_WIRE),
                        RecipeIngredient.ofSlimefun(STEEL_WIRE),
                        RecipeIngredient.ofSlimefun(STEEL_WIRE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        CRAB_TRAP,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofSlimefun(STEEL_WIRE),
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                        RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                        RecipeIngredient.ofVanilla("minecraft:oak_slab")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        CHEFS_HAT,
                        RecipeType.ARMOR_FORGE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CLOTH),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CLOTH),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CLOTH),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CLOTH),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CLOTH),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CLOTH),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CLOTH),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CLOTH)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        WOODEN_SICKLE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:oak_planks"),
                        RecipeIngredient.ofVanilla("minecraft:oak_planks"),
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:stick")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        STEEL_SICKLE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:stick")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        REINFORCED_SICKLE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_PLATE),
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_PLATE),
                        RecipeIngredient.ofVanilla("minecraft:stick"),
                        RecipeIngredient.ofVanilla("minecraft:stick")));
    }
}