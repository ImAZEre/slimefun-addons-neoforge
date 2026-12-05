package io.github.imazere.gastronomicon.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** First-slice Gastronomicon materials (kept for deepen compatibility). */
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
        recipes.register(new SlimefunRecipe(FLOUR, RecipeType.GRIND_STONE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DOUGH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FLOUR, FLOUR)));
        recipes.register(new SlimefunRecipe(YEAST, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BUTTER, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CHEESE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BUTTER)));
        recipes.register(new SlimefunRecipe(TOMATO, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(KITCHEN_KNIFE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BREAD_LOAF, Machines.ELECTRIC_STOVE_TYPE, List.of(DOUGH, YEAST)));
        recipes.register(new SlimefunRecipe(FERMENTED_MASH, Machines.FERMENTER_TYPE, List.of(FLOUR, YEAST)));
    }
}
