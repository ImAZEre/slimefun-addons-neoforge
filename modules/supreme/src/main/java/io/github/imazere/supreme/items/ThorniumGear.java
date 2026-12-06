package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Base Thornium armor + sword (upstream ArmorThornium / WeaponsThornium base tier only).
 *
 * <p>Magic/Rare/Epic/Legendary/Supreme enchant tiers skipped (product-shaped combat polish).
 * Bow/shield already registered as Materials.BOW_THORNIUM / SHIELD_THORNIUM.
 */
public final class ThorniumGear {
    public static final int ITEM_COUNT = 5;

    public static final SlimefunItemId THORNIUM_HELMET = id("thornium_helmet");
    public static final SlimefunItemId THORNIUM_CHESTPLATE = id("thornium_chestplate");
    public static final SlimefunItemId THORNIUM_LEGGINGS = id("thornium_leggings");
    public static final SlimefunItemId THORNIUM_BOOTS = id("thornium_boots");
    public static final SlimefunItemId THORNIUM_SWORD = id("thornium_sword");

    private ThorniumGear() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, THORNIUM_HELMET, "Thornium Helmet");
        registerItem(bridge, items, THORNIUM_CHESTPLATE, "Thornium Chestplate");
        registerItem(bridge, items, THORNIUM_LEGGINGS, "Thornium Leggings");
        registerItem(bridge, items, THORNIUM_BOOTS, "Thornium Boots");
        registerItem(bridge, items, THORNIUM_SWORD, "Thornium Sword");
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        SlimefunItemId t = Materials.THORNIUM_INGOT;
        recipes.register(new SlimefunRecipe(
                THORNIUM_HELMET, RecipeType.ARMOR_FORGE,
                List.of(t, Materials.CETRUS_AQUA, t, t, t)));
        recipes.register(new SlimefunRecipe(
                THORNIUM_CHESTPLATE, RecipeType.ARMOR_FORGE,
                List.of(t, t, t, t, Materials.CETRUS_LUMIUM, t, t, t, t)));
        recipes.register(new SlimefunRecipe(
                THORNIUM_LEGGINGS, RecipeType.ARMOR_FORGE,
                List.of(Materials.CETRUS_VENTUS, t, Materials.CETRUS_VENTUS, t, t, t)));
        recipes.register(new SlimefunRecipe(
                THORNIUM_BOOTS, RecipeType.ARMOR_FORGE,
                List.of(Materials.CETRUS_IGNIS, Materials.CETRUS_IGNIS, t, t)));
        recipes.register(new SlimefunRecipe(
                THORNIUM_SWORD, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(t, t, Materials.CETRUS_LUMIUM)));
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }
}
