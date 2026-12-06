package io.github.imazere.slimefunorechunks.items;

import java.util.Collections;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Remaining upstream SlimefunOreChunks GEO ore chunks from
 * https://github.com/Slimefun-Addon-Community/SlimefunOreChunks OreChunks.java.
 *
 * <p>Existing Materials already covers iron/gold/copper/tin/silver/lead/aluminum.
 * Upstream registration uses GEO_MINER with empty inputs (ported as RecipeType.NULL).
 */
public final class UpstreamOreChunks {
    public static final int ITEM_COUNT = 4;

    public static final SlimefunItemId ZINC_ORE_CHUNK = id("zinc_ore_chunk");
    public static final SlimefunItemId MAGNESIUM_ORE_CHUNK = id("magnesium_ore_chunk");
    public static final SlimefunItemId NICKEL_ORE_CHUNK = id("nickel_ore_chunk");
    public static final SlimefunItemId COBALT_ORE_CHUNK = id("cobalt_ore_chunk");

    private UpstreamOreChunks() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, ZINC_ORE_CHUNK, "Zinc Ore Chunk");
        registerItem(bridge, items, MAGNESIUM_ORE_CHUNK, "Magnesium Ore Chunk");
        registerItem(bridge, items, NICKEL_ORE_CHUNK, "Nickel Ore Chunk");
        registerItem(bridge, items, COBALT_ORE_CHUNK, "Cobalt Ore Chunk");
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ZINC_ORE_CHUNK, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MAGNESIUM_ORE_CHUNK, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(NICKEL_ORE_CHUNK, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COBALT_ORE_CHUNK, RecipeType.NULL, Collections.emptyList()));
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(itemId, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunOreChunks.MOD_ID, path);
    }
}
