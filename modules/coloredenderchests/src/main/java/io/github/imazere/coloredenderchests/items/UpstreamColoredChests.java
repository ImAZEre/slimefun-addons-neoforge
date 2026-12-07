package io.github.imazere.coloredenderchests.items;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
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

    /** Dye-index → vanilla wool id (matches upstream {@code ColoredMaterial.WOOL}). */
    public static final String[] WOOL_IDS = {
        "minecraft:white_wool",
        "minecraft:orange_wool",
        "minecraft:magenta_wool",
        "minecraft:light_blue_wool",
        "minecraft:yellow_wool",
        "minecraft:lime_wool",
        "minecraft:pink_wool",
        "minecraft:gray_wool",
        "minecraft:light_gray_wool",
        "minecraft:cyan_wool",
        "minecraft:purple_wool",
        "minecraft:blue_wool",
        "minecraft:brown_wool",
        "minecraft:green_wool",
        "minecraft:red_wool",
        "minecraft:black_wool"
    };

    public static final int SMALL_SIZE = 27;
    public static final int BIG_SIZE = 54;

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

    public static String channelKey(boolean big, int c1, int c2, int c3) {
        return (big ? "big" : "small") + ":" + c1 + "_" + c2 + "_" + c3;
    }

    public static String channelKey(SlimefunItemId chestId) {
        String path = chestId.path();
        if (path.startsWith("colored_ender_chest_small_")) {
            return "small:" + path.substring("colored_ender_chest_small_".length());
        }
        if (path.startsWith("colored_ender_chest_big_")) {
            return "big:" + path.substring("colored_ender_chest_big_".length());
        }
        throw new IllegalArgumentException("Not an upstream colored ender chest: " + chestId);
    }

    public static int sizeOf(SlimefunItemId chestId) {
        return chestId.path().contains("_big_") ? BIG_SIZE : SMALL_SIZE;
    }

    public static List<SlimefunItemId> allSmall() {
        List<SlimefunItemId> ids = new ArrayList<>(COMBOS);
        for (int c1 = 0; c1 < COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < COLOR_COUNT; c3++) {
                    ids.add(small(c1, c2, c3));
                }
            }
        }
        return ids;
    }

    public static List<SlimefunItemId> allBig() {
        List<SlimefunItemId> ids = new ArrayList<>(COMBOS);
        for (int c1 = 0; c1 < COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < COLOR_COUNT; c3++) {
                    ids.add(big(c1, c2, c3));
                }
            }
        }
        return ids;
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

    /**
     * Upstream Ancient Altar graphs: wool RGB + obsidian/chest/ender rune (small) or
     * wither-proof / small chest / ender rune / gold 24k (big).
     */
    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId enderRune = catalogId(catalog, "ancient_rune_ender");
        SlimefunItemId witherProof = catalogId(catalog, "wither_proof_obsidian");
        SlimefunItemId gold24k = catalogId(catalog, "gold_24k");

        for (int c1 = 0; c1 < COLOR_COUNT; c1++) {
            for (int c2 = 0; c2 < COLOR_COUNT; c2++) {
                for (int c3 = 0; c3 < COLOR_COUNT; c3++) {
                    recipes.register(SlimefunRecipe.ofIngredients(
                            small(c1, c2, c3),
                            RecipeType.ANCIENT_ALTAR,
                            RecipeIngredient.ofVanilla(WOOL_IDS[c1]),
                            RecipeIngredient.ofVanilla(WOOL_IDS[c2]),
                            RecipeIngredient.ofVanilla(WOOL_IDS[c3]),
                            RecipeIngredient.ofVanilla("minecraft:obsidian"),
                            RecipeIngredient.ofVanilla("minecraft:chest"),
                            RecipeIngredient.ofVanilla("minecraft:obsidian"),
                            RecipeIngredient.ofSlimefun(enderRune),
                            RecipeIngredient.ofVanilla("minecraft:obsidian"),
                            RecipeIngredient.ofSlimefun(enderRune)));

                    recipes.register(SlimefunRecipe.ofIngredients(
                            big(c1, c2, c3),
                            RecipeType.ANCIENT_ALTAR,
                            RecipeIngredient.ofVanilla(WOOL_IDS[c1]),
                            RecipeIngredient.ofVanilla(WOOL_IDS[c2]),
                            RecipeIngredient.ofVanilla(WOOL_IDS[c3]),
                            RecipeIngredient.ofSlimefun(witherProof),
                            RecipeIngredient.ofSlimefun(small(c1, c2, c3)),
                            RecipeIngredient.ofSlimefun(witherProof),
                            RecipeIngredient.ofSlimefun(enderRune),
                            RecipeIngredient.ofSlimefun(gold24k),
                            RecipeIngredient.ofSlimefun(enderRune)));
                }
            }
        }
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("Missing catalog ingredient: " + path))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ColoredEnderChests.MOD_ID, path);
    }
}
