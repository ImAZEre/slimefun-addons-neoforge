package io.github.imazere.coloredenderchests.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** ColoredEnderChests materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId ENDER_CHEST_FRAME = id("ender_chest_frame");
    public static final SlimefunItemId COLOR_MATRIX = id("color_matrix");
    public static final SlimefunItemId LINKED_PEARL = id("linked_pearl");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ENDER_CHEST_FRAME, "Ender Chest Frame"));
        bridge.registerBoundItem(items, item(COLOR_MATRIX, "Color Matrix"));
        bridge.registerBoundItem(items, item(LINKED_PEARL, "Linked Pearl"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ENDER_CHEST_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COLOR_MATRIX, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ENDER_CHEST_FRAME)));
        recipes.register(new SlimefunRecipe(LINKED_PEARL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COLOR_MATRIX)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ColoredEnderChests.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
