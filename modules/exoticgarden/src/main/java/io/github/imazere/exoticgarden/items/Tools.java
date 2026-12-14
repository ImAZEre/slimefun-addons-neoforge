package io.github.imazere.exoticgarden.items;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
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
        // Crook, grass seeds, and kitchen shaped recipes: {@link EgUpstreamRecipes} + {@link EgUpstreamRecipeExtras}.
    }
}