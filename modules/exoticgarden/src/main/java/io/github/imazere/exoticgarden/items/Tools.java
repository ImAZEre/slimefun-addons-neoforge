package io.github.imazere.exoticgarden.items;

import java.util.Collections;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * ExoticGarden tools and the Kitchen multiblock placeholder.
 *
 * <p>Kitchen world multiblock interaction is TODO; {@code KitchenLogic} exercises tick processing.
 */
public final class Tools {
    public static final SlimefunItemId CROOK = EgIds.id("crook");
    public static final SlimefunItemId GRASS_SEEDS = EgIds.id("grass_seeds");
    public static final SlimefunItemId KITCHEN = EgIds.id("kitchen");

    private Tools() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, EgIds.item(CROOK, "Crook"));
        bridge.registerBoundItem(items, EgIds.item(GRASS_SEEDS, "Grass Seeds"));
        bridge.registerBoundMachine(items, EgIds.item(KITCHEN, "Kitchen"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                CROOK, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                GRASS_SEEDS, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                KITCHEN, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
    }
}
