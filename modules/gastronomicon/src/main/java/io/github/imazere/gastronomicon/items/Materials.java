package io.github.imazere.gastronomicon.items;

import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Gastronomicon base ingredients (upstream ItemSetup + first-slice compat ids). */
public final class Materials {
    public static final SlimefunItemId FLOUR = GastroIds.id("flour");
    public static final SlimefunItemId DOUGH = GastroIds.id("dough");
    public static final SlimefunItemId CHEESE = GastroIds.id("cheese");
    public static final SlimefunItemId TOMATO = GastroIds.id("tomato");
    public static final SlimefunItemId KITCHEN_KNIFE = GastroIds.id("kitchen_knife");
    public static final SlimefunItemId YEAST = GastroIds.id("yeast");
    public static final SlimefunItemId BUTTER = GastroIds.id("butter");
    public static final SlimefunItemId BREAD_LOAF = GastroIds.id("bread_loaf");
    public static final SlimefunItemId FERMENTED_MASH = GastroIds.id("fermented_mash");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, GastroIds.item(FLOUR, "Flour"));
        bridge.registerBoundItem(items, GastroIds.item(DOUGH, "Dough"));
        bridge.registerBoundItem(items, GastroIds.item(CHEESE, "Cheese"));
        bridge.registerBoundItem(items, GastroIds.item(TOMATO, "Tomato"));
        bridge.registerBoundItem(items, GastroIds.item(KITCHEN_KNIFE, "Kitchen Knife"));
        bridge.registerBoundItem(items, GastroIds.item(YEAST, "Yeast"));
        bridge.registerBoundItem(items, GastroIds.item(BUTTER, "Butter"));
        bridge.registerBoundItem(items, GastroIds.item(BREAD_LOAF, "Bread Loaf"));
        bridge.registerBoundItem(items, GastroIds.item(FERMENTED_MASH, "Fermented Mash"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        GastroRecipeRegistration.register(recipes, 
                SlimefunRecipe.ofIngredients(
                        FLOUR,
                        RecipeType.GRIND_STONE,
                        RecipeIngredient.ofVanilla("minecraft:wheat", 2)));
        GastroRecipeRegistration.register(recipes, 
                SlimefunRecipe.ofIngredients(
                        DOUGH,
                        Machines.CULINARY_WORKBENCH_TYPE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.WHEAT_FLOUR),
                        RecipeIngredient.ofVanilla("minecraft:glass_bottle")));
        GastroRecipeRegistration.register(recipes, 
                SlimefunRecipe.ofIngredients(
                        YEAST,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:wheat"),
                        RecipeIngredient.ofVanilla("minecraft:sugar"),
                        RecipeIngredient.ofVanilla("minecraft:glass_bottle")));
        GastroRecipeRegistration.register(recipes, 
                SlimefunRecipe.ofIngredients(
                        BUTTER,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, 
                SlimefunRecipe.ofIngredients(
                        CHEESE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.BUTTER)));
        GastroRecipeRegistration.register(recipes, 
                SlimefunRecipe.ofIngredients(TOMATO, RecipeType.ENHANCED_CRAFTING_TABLE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.EG_TOMATO)));
        GastroRecipeRegistration.register(recipes, 
                SlimefunRecipe.ofIngredients(
                        KITCHEN_KNIFE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                        RecipeIngredient.ofVanilla("minecraft:stick")));
        GastroRecipeRegistration.register(recipes, 
                new SlimefunRecipe(BREAD_LOAF, Machines.ELECTRIC_STOVE_TYPE, List.of(DOUGH, YEAST)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(FERMENTED_MASH, Machines.FERMENTER_TYPE, List.of(FLOUR, YEAST)));
    }
}