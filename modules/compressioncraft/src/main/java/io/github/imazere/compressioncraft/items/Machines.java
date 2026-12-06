package io.github.imazere.compressioncraft.items;

import java.util.List;

import io.github.imazere.compressioncraft.CompressionCraft;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** CompressionCraft machines — first playable slice. */
public final class Machines {
    public static final RecipeType COMPACTOR_TYPE = new RecipeType(CompressionCraft.MOD_ID, "compactor");
    public static final RecipeType DECOMPRESSOR_TYPE = new RecipeType(CompressionCraft.MOD_ID, "decompressor");

    public static final SlimefunItemId COMPACTOR = id("compactor");
    public static final SlimefunItemId DECOMPRESSOR = id("decompressor");
    public static final SlimefunItemId AUTO_COMPRESSOR = id("auto_compressor");
    /** Inventory soft-id {@code ITEMCOMPRESSION} (upstream class / family marker). */
    public static final SlimefunItemId ITEMCOMPRESSION = id("itemcompression");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(COMPACTOR_TYPE);
        recipes.registerType(DECOMPRESSOR_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(COMPACTOR, "Compactor"));
        bridge.registerBoundMachine(items, item(DECOMPRESSOR, "Decompressor"));
        bridge.registerBoundMachine(items, item(AUTO_COMPRESSOR, "Auto Compressor"));
        bridge.registerBoundMachine(items, item(ITEMCOMPRESSION, "Item Compression"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(COMPACTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.COMPRESSED_COBBLESTONE)));
        recipes.register(new SlimefunRecipe(DECOMPRESSOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.DOUBLE_COMPRESSED_COBBLESTONE)));
        recipes.register(new SlimefunRecipe(AUTO_COMPRESSOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.COMPRESSED_DIRT)));
        recipes.register(new SlimefunRecipe(ITEMCOMPRESSION, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.COMPRESSION_PLATE)));
        recipes.register(new SlimefunRecipe(Materials.DENSE_MATTER, Machines.COMPACTOR_TYPE, List.of(Materials.COMPRESSED_COBBLESTONE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(CompressionCraft.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
