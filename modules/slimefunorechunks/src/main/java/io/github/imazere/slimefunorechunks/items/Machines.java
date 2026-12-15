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

/** SlimefunOreChunks machines — first playable slice. */
public final class Machines {
    public static final RecipeType CHUNK_PROCESS_TYPE = new RecipeType(SlimefunOreChunks.MOD_ID, "chunk_process");
    /** Inventory recipe_family soft-id {@code ORE_CRUSHER_CHUNKS}. */
    public static final SlimefunItemId ORE_CRUSHER_CHUNKS = id("ore_crusher_chunks");
    public static final RecipeType ORE_CRUSHER_CHUNKS_TYPE =
            new RecipeType(SlimefunOreChunks.MOD_ID, "ore_crusher_chunks");

    public static final SlimefunItemId CHUNK_GRINDER = id("chunk_grinder");
    public static final SlimefunItemId ORE_WASHER = id("ore_washer");
    public static final SlimefunItemId CHUNK_SIEVE = id("chunk_sieve");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(CHUNK_PROCESS_TYPE);
        recipes.registerType(ORE_CRUSHER_CHUNKS_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(CHUNK_GRINDER, "Chunk Grinder"));
        bridge.registerBoundMachine(items, item(ORE_WASHER, "Ore Washer"));
        bridge.registerBoundMachine(items, item(CHUNK_SIEVE, "Chunk Sieve"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(CHUNK_GRINDER, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ORE_WASHER, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CHUNK_SIEVE, RecipeType.NULL, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunOreChunks.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
