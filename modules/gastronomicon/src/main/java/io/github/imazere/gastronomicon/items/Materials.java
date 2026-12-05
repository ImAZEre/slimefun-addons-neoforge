package io.github.imazere.gastronomicon.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice Gastronomicon materials.
 *
 * <p>Full craft trees need Slimefun core alloys — stubbed for now.
 */
public final class Materials {
    public static final SlimefunItemId FLOUR = id("flour");
    public static final SlimefunItemId DOUGH = id("dough");
    public static final SlimefunItemId CHEESE = id("cheese");
    public static final SlimefunItemId TOMATO = id("tomato");
    public static final SlimefunItemId KITCHEN_KNIFE = id("kitchen_knife");
    public static final SlimefunItemId YEAST = id("yeast");
    public static final SlimefunItemId BUTTER = id("butter");
    public static final SlimefunItemId BREAD_LOAF = id("bread_loaf");
    public static final SlimefunItemId FERMENTED_MASH = id("fermented_mash");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(FLOUR, "Flour"));
        bridge.registerBoundItem(items, item(DOUGH, "Dough"));
        bridge.registerBoundItem(items, item(CHEESE, "Cheese"));
        bridge.registerBoundItem(items, item(TOMATO, "Tomato"));
        bridge.registerBoundItem(items, item(KITCHEN_KNIFE, "Kitchen Knife"));
        bridge.registerBoundItem(items, item(YEAST, "Yeast"));
        bridge.registerBoundItem(items, item(BUTTER, "Butter"));
        bridge.registerBoundItem(items, item(BREAD_LOAF, "Bread Loaf"));
        bridge.registerBoundItem(items, item(FERMENTED_MASH, "Fermented Mash"));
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

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Gastronomicon.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
