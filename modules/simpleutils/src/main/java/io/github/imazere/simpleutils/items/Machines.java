package io.github.imazere.simpleutils.items;

import java.util.List;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** SimpleUtils machines — first playable slice. */
public final class Machines {
    public static final RecipeType SIMPLE_CRAFT_TYPE = new RecipeType(SimpleUtils.MOD_ID, "simple_craft");

    public static final SlimefunItemId AUTO_CRAFTER = id("auto_crafter");
    public static final SlimefunItemId BLOCK_PLACER = id("block_placer");
    public static final SlimefunItemId BLOCK_BREAKER = id("block_breaker");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(SIMPLE_CRAFT_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(AUTO_CRAFTER, "Auto Crafter"));
        bridge.registerBoundMachine(items, item(BLOCK_PLACER, "Block Placer"));
        bridge.registerBoundMachine(items, item(BLOCK_BREAKER, "Block Breaker"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(AUTO_CRAFTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.UTILITY_CORE)));
        recipes.register(new SlimefunRecipe(BLOCK_PLACER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.PORTABLE_CRAFTER)));
        recipes.register(new SlimefunRecipe(BLOCK_BREAKER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ITEM_FILTER)));
        recipes.register(new SlimefunRecipe(Materials.ENDER_BACKPACK, Machines.SIMPLE_CRAFT_TYPE, List.of(Materials.UTILITY_CORE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SimpleUtils.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
