package io.github.imazere.coloredenderchests.items;

import java.util.ArrayList;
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
 * Upstream ColoredEnderChests full 16^3 SMALL + BIG matrix
 * (COLORED_ENDER_CHEST_{SMALL|BIG}_c1_c2_c3) from
 * https://github.com/Slimefun-Addon-Community/ColoredEnderChests
 */
public final class UpstreamColoredChests {
    public static final int COLOR_COUNT = 16;
    public static final int COMBOS = COLOR_COUNT * COLOR_COUNT * COLOR_COUNT;
    public static final int ITEM_COUNT = COMBOS * 2;

    public static final String[] COLOR_NAMES = {
        "White",
        "Orange",
        "Magenta",
        "Light Blue",
        "Yellow",
        "Lime",
        "Pink",
        "Gray",
        "Light Gray",
        "Cyan",
        "Purple",
        "Blue",
        "Brown",
        "Green",
        "Red",
        "Black"
    };

    public static final SlimefunItemId SMALL_0_0_0 = small(0, 0, 0);
    public static final SlimefunItemId SMALL_1_1_1 = small(1, 1, 1);
    public static final SlimefunItemId SMALL_2_2_2 = small(2, 2, 2);
    public static final SlimefunItemId SMALL_3_3_3 = small(3, 3, 3);
    public static final SlimefunItemId SMALL_4_4_4 = small(4, 4, 4);
    public static final SlimefunItemId SMALL_5_5_5 = small(5, 5, 5);
    public static final SlimefunItemId SMALL_6_6_6 = small(6, 6, 6);
    public static final SlimefunItemId SMALL_7_7_7 = small(7, 7, 7);
    public static final SlimefunItemId SMALL_8_8_8 = small(8, 8, 8);
    public static final SlimefunItemId SMALL_9_9_9 = small(9, 9, 9);
    public static final SlimefunItemId SMALL_10_10_10 = small(10, 10, 10);
    public static final SlimefunItemId SMALL_11_11_11 = small(11, 11, 11);
    public static final SlimefunItemId SMALL_12_12_12 = small(12, 12, 12);
    public static final SlimefunItemId SMALL_13_13_13 = small(13, 13, 13);
    public static final SlimefunItemId SMALL_14_14_14 = small(14, 14, 14);
    public static final SlimefunItemId SMALL_15_15_15 = small(15, 15, 15);
    public static final SlimefunItemId BIG_0_0_0 = big(0, 0, 0);
    public static final SlimefunItemId BIG_15_15_15 = big(15, 15, 15);

    private UpstreamColoredChests() {}

    public static SlimefunItemId small(int c1, int c2, int c3) {
        return id("colored_ender_chest_small_" + c1 + "_" + c2 + "_" + c3);
    }

    public static SlimefunItemId big(int c1, int c2, int c3) {
        return id("colored_ender_chest_big_" + c1 + "_" + c2 + "_" + c3);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        for (int c1 = 0; c1 < COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < COLOR_COUNT; c3++) {
                    String label = COLOR_NAMES[c1] + "/" + COLOR_NAMES[c2] + "/" + COLOR_NAMES[c3];
                    // BoundMachine so place→BE attaches BlockMenuPreset (plain BoundBlock has no menu host).
                    bridge.registerBoundMachine(
                            items,
                            new SlimefunItem(small(c1, c2, c3), "Colored Ender Chest Small (" + label + ")"));
                    bridge.registerBoundMachine(
                            items,
                            new SlimefunItem(big(c1, c2, c3), "Colored Ender Chest Big (" + label + ")"));
                }
            }
        }
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        for (int c1 = 0; c1 < COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < COLOR_COUNT; c3++) {
                    recipes.register(SlimefunRecipe.ofIngredients(
                            small(c1, c2, c3),
                            RecipeType.ANCIENT_ALTAR,
                            List.of(RecipeIngredient.ofVanilla("minecraft:ender_chest"))));
                    recipes.register(SlimefunRecipe.ofIngredients(
                            big(c1, c2, c3),
                            RecipeType.ANCIENT_ALTAR,
                            List.of(RecipeIngredient.ofSlimefun(small(c1, c2, c3)))));
                }
            }
        }
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ColoredEnderChests.MOD_ID, path);
    }
}
