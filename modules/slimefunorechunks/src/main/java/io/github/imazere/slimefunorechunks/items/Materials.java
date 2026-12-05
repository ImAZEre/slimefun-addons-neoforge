package io.github.imazere.slimefunorechunks.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** SlimefunOreChunks materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId IRON_ORE_CHUNK = id("iron_ore_chunk");
    public static final SlimefunItemId GOLD_ORE_CHUNK = id("gold_ore_chunk");
    public static final SlimefunItemId COPPER_ORE_CHUNK = id("copper_ore_chunk");
    public static final SlimefunItemId TIN_ORE_CHUNK = id("tin_ore_chunk");
    public static final SlimefunItemId SILVER_ORE_CHUNK = id("silver_ore_chunk");
    public static final SlimefunItemId LEAD_ORE_CHUNK = id("lead_ore_chunk");
    public static final SlimefunItemId ALUMINUM_ORE_CHUNK = id("aluminum_ore_chunk");
    public static final SlimefunItemId WASHED_IRON_DUST = id("washed_iron_dust");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(IRON_ORE_CHUNK, "Iron Ore Chunk"));
        bridge.registerBoundItem(items, item(GOLD_ORE_CHUNK, "Gold Ore Chunk"));
        bridge.registerBoundItem(items, item(COPPER_ORE_CHUNK, "Copper Ore Chunk"));
        bridge.registerBoundItem(items, item(TIN_ORE_CHUNK, "Tin Ore Chunk"));
        bridge.registerBoundItem(items, item(SILVER_ORE_CHUNK, "Silver Ore Chunk"));
        bridge.registerBoundItem(items, item(LEAD_ORE_CHUNK, "Lead Ore Chunk"));
        bridge.registerBoundItem(items, item(ALUMINUM_ORE_CHUNK, "Aluminum Ore Chunk"));
        bridge.registerBoundItem(items, item(WASHED_IRON_DUST, "Washed Iron Dust"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(IRON_ORE_CHUNK, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GOLD_ORE_CHUNK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(IRON_ORE_CHUNK)));
        recipes.register(new SlimefunRecipe(COPPER_ORE_CHUNK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GOLD_ORE_CHUNK)));
        recipes.register(new SlimefunRecipe(TIN_ORE_CHUNK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COPPER_ORE_CHUNK)));
        recipes.register(new SlimefunRecipe(SILVER_ORE_CHUNK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TIN_ORE_CHUNK)));
        recipes.register(new SlimefunRecipe(LEAD_ORE_CHUNK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SILVER_ORE_CHUNK)));
        recipes.register(new SlimefunRecipe(ALUMINUM_ORE_CHUNK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_ORE_CHUNK)));
        recipes.register(new SlimefunRecipe(WASHED_IRON_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ALUMINUM_ORE_CHUNK)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunOreChunks.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
