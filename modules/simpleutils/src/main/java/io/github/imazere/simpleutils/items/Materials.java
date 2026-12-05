package io.github.imazere.simpleutils.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.simpleutils.SimpleUtils;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** SimpleUtils materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId UTILITY_CORE = id("utility_core");
    public static final SlimefunItemId PORTABLE_CRAFTER = id("portable_crafter");
    public static final SlimefunItemId ITEM_FILTER = id("item_filter");
    public static final SlimefunItemId STACK_COMPRESSOR_ITEM = id("stack_compressor_item");
    public static final SlimefunItemId TRASH_CAN_ITEM = id("trash_can_item");
    public static final SlimefunItemId ENDER_BACKPACK = id("ender_backpack");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(UTILITY_CORE, "Utility Core"));
        bridge.registerBoundItem(items, item(PORTABLE_CRAFTER, "Portable Crafter"));
        bridge.registerBoundItem(items, item(ITEM_FILTER, "Item Filter"));
        bridge.registerBoundItem(items, item(STACK_COMPRESSOR_ITEM, "Stack Compressor"));
        bridge.registerBoundItem(items, item(TRASH_CAN_ITEM, "Trash Can"));
        bridge.registerBoundItem(items, item(ENDER_BACKPACK, "Ender Backpack"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(UTILITY_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PORTABLE_CRAFTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(UTILITY_CORE)));
        recipes.register(new SlimefunRecipe(ITEM_FILTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(PORTABLE_CRAFTER)));
        recipes.register(new SlimefunRecipe(STACK_COMPRESSOR_ITEM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ITEM_FILTER)));
        recipes.register(new SlimefunRecipe(TRASH_CAN_ITEM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STACK_COMPRESSOR_ITEM)));
        recipes.register(new SlimefunRecipe(ENDER_BACKPACK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TRASH_CAN_ITEM)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SimpleUtils.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
