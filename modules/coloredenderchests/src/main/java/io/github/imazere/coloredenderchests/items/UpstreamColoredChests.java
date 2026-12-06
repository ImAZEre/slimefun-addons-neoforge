package io.github.imazere.coloredenderchests.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream ColoredEnderChests solid-color small chests (c1=c2=c3).
 * Full 16^3 combo space deferred; IDs match COLORED_ENDER_CHEST_SMALL_c_c_c
 * https://github.com/Slimefun-Addon-Community/ColoredEnderChests
 */
public final class UpstreamColoredChests {
    public static final int ITEM_COUNT = 16;

    public static final SlimefunItemId SMALL_0_0_0 = id("colored_ender_chest_small_0_0_0");
    public static final SlimefunItemId SMALL_1_1_1 = id("colored_ender_chest_small_1_1_1");
    public static final SlimefunItemId SMALL_2_2_2 = id("colored_ender_chest_small_2_2_2");
    public static final SlimefunItemId SMALL_3_3_3 = id("colored_ender_chest_small_3_3_3");
    public static final SlimefunItemId SMALL_4_4_4 = id("colored_ender_chest_small_4_4_4");
    public static final SlimefunItemId SMALL_5_5_5 = id("colored_ender_chest_small_5_5_5");
    public static final SlimefunItemId SMALL_6_6_6 = id("colored_ender_chest_small_6_6_6");
    public static final SlimefunItemId SMALL_7_7_7 = id("colored_ender_chest_small_7_7_7");
    public static final SlimefunItemId SMALL_8_8_8 = id("colored_ender_chest_small_8_8_8");
    public static final SlimefunItemId SMALL_9_9_9 = id("colored_ender_chest_small_9_9_9");
    public static final SlimefunItemId SMALL_10_10_10 = id("colored_ender_chest_small_10_10_10");
    public static final SlimefunItemId SMALL_11_11_11 = id("colored_ender_chest_small_11_11_11");
    public static final SlimefunItemId SMALL_12_12_12 = id("colored_ender_chest_small_12_12_12");
    public static final SlimefunItemId SMALL_13_13_13 = id("colored_ender_chest_small_13_13_13");
    public static final SlimefunItemId SMALL_14_14_14 = id("colored_ender_chest_small_14_14_14");
    public static final SlimefunItemId SMALL_15_15_15 = id("colored_ender_chest_small_15_15_15");

    private UpstreamColoredChests() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_0_0_0, "Colored Ender Chest Small (White)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_1_1_1, "Colored Ender Chest Small (Orange)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_2_2_2, "Colored Ender Chest Small (Magenta)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_3_3_3, "Colored Ender Chest Small (Light Blue)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_4_4_4, "Colored Ender Chest Small (Yellow)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_5_5_5, "Colored Ender Chest Small (Lime)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_6_6_6, "Colored Ender Chest Small (Pink)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_7_7_7, "Colored Ender Chest Small (Gray)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_8_8_8, "Colored Ender Chest Small (Light Gray)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_9_9_9, "Colored Ender Chest Small (Cyan)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_10_10_10, "Colored Ender Chest Small (Purple)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_11_11_11, "Colored Ender Chest Small (Blue)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_12_12_12, "Colored Ender Chest Small (Brown)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_13_13_13, "Colored Ender Chest Small (Green)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_14_14_14, "Colored Ender Chest Small (Red)"));
        bridge.registerBoundBlock(items, new SlimefunItem(SMALL_15_15_15, "Colored Ender Chest Small (Black)"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_0_0_0, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_1_1_1, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_2_2_2, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_3_3_3, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_4_4_4, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_5_5_5, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_6_6_6, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_7_7_7, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_8_8_8, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_9_9_9, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_10_10_10, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_11_11_11, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_12_12_12, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_13_13_13, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_14_14_14, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
        recipes.register(SlimefunRecipe.ofIngredients(SMALL_15_15_15, RecipeType.ANCIENT_ALTAR, List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ColoredEnderChests.MOD_ID, path);
    }
}
