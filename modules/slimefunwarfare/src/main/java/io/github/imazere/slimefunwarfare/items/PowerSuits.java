package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class PowerSuits {
    public static final SlimefunItemId UNPATENTABLIUM = id("unpatentablium");
    public static final SlimefunItemId POWER_SUIT_GENERATOR = id("power_suit_generator");
    public static final SlimefunItemId POWER_SUIT_HELMET = id("power_suit_helmet");
    public static final SlimefunItemId POWER_SUIT_CHESTPLATE = id("power_suit_chestplate");
    public static final SlimefunItemId POWER_SUIT_LEGGINGS = id("power_suit_leggings");
    public static final SlimefunItemId POWER_SUIT_BOOTS = id("power_suit_boots");
    public static final SlimefunItemId MODULE_CASE = id("module_case");

    private PowerSuits() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(UNPATENTABLIUM, "Unpatentablium"));
        bridge.registerBoundItem(items, item(POWER_SUIT_GENERATOR, "Power Suit Generator"));
        bridge.registerBoundItem(items, item(POWER_SUIT_HELMET, "Power Suit Helmet"));
        bridge.registerBoundItem(items, item(POWER_SUIT_CHESTPLATE, "Power Suit Chestplate"));
        bridge.registerBoundItem(items, item(POWER_SUIT_LEGGINGS, "Power Suit Leggings"));
        bridge.registerBoundItem(items, item(POWER_SUIT_BOOTS, "Power Suit Boots"));
        bridge.registerBoundItem(items, item(MODULE_CASE, "Module Case"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(UNPATENTABLIUM, Machines.ELEMENT_FORGE_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(POWER_SUIT_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(UNPATENTABLIUM)));
        recipes.register(new SlimefunRecipe(POWER_SUIT_HELMET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(POWER_SUIT_GENERATOR)));
        recipes.register(new SlimefunRecipe(POWER_SUIT_CHESTPLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(POWER_SUIT_GENERATOR)));
        recipes.register(new SlimefunRecipe(POWER_SUIT_LEGGINGS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(POWER_SUIT_GENERATOR)));
        recipes.register(new SlimefunRecipe(POWER_SUIT_BOOTS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(POWER_SUIT_GENERATOR)));
        recipes.register(new SlimefunRecipe(MODULE_CASE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(POWER_SUIT_GENERATOR)));
    }
}
