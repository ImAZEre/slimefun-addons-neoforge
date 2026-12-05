package io.github.imazere.compressioncraft.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.compressioncraft.CompressionCraft;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** CompressionCraft materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId COMPRESSED_COBBLESTONE = id("compressed_cobblestone");
    public static final SlimefunItemId DOUBLE_COMPRESSED_COBBLESTONE = id("double_compressed_cobblestone");
    public static final SlimefunItemId COMPRESSED_DIRT = id("compressed_dirt");
    public static final SlimefunItemId COMPRESSION_PLATE = id("compression_plate");
    public static final SlimefunItemId DENSE_MATTER = id("dense_matter");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(COMPRESSED_COBBLESTONE, "Compressed Cobblestone"));
        bridge.registerBoundItem(items, item(DOUBLE_COMPRESSED_COBBLESTONE, "Double Compressed Cobblestone"));
        bridge.registerBoundItem(items, item(COMPRESSED_DIRT, "Compressed Dirt"));
        bridge.registerBoundItem(items, item(COMPRESSION_PLATE, "Compression Plate"));
        bridge.registerBoundItem(items, item(DENSE_MATTER, "Dense Matter"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(COMPRESSED_COBBLESTONE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DOUBLE_COMPRESSED_COBBLESTONE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COMPRESSED_COBBLESTONE)));
        recipes.register(new SlimefunRecipe(COMPRESSED_DIRT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(DOUBLE_COMPRESSED_COBBLESTONE)));
        recipes.register(new SlimefunRecipe(COMPRESSION_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COMPRESSED_DIRT)));
        recipes.register(new SlimefunRecipe(DENSE_MATTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COMPRESSION_PLATE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(CompressionCraft.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
