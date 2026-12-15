package io.github.imazere.slimefunorechunks.items;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.geo.GeoResourceRegistry;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream SlimefunOreChunks GEO ore chunks from
 * https://github.com/Slimefun-Addon-Community/SlimefunOreChunks OreChunks.java / OreResource.java.
 */
public final class UpstreamOreChunks {
    public static final int ITEM_COUNT = 11;

    /** Core {@code slimefun:geo_miner} (seeded in slimefun4-neoforge). */
    public static final RecipeType GEO_MINER = new RecipeType("slimefun", "geo_miner");

    public static final SlimefunItemId IRON_ORE_CHUNK = id("iron_ore_chunk");
    public static final SlimefunItemId GOLD_ORE_CHUNK = id("gold_ore_chunk");
    public static final SlimefunItemId COPPER_ORE_CHUNK = id("copper_ore_chunk");
    public static final SlimefunItemId TIN_ORE_CHUNK = id("tin_ore_chunk");
    public static final SlimefunItemId SILVER_ORE_CHUNK = id("silver_ore_chunk");
    public static final SlimefunItemId ALUMINUM_ORE_CHUNK = id("aluminum_ore_chunk");
    public static final SlimefunItemId LEAD_ORE_CHUNK = id("lead_ore_chunk");
    public static final SlimefunItemId ZINC_ORE_CHUNK = id("zinc_ore_chunk");
    public static final SlimefunItemId MAGNESIUM_ORE_CHUNK = id("magnesium_ore_chunk");
    public static final SlimefunItemId NICKEL_ORE_CHUNK = id("nickel_ore_chunk");
    public static final SlimefunItemId COBALT_ORE_CHUNK = id("cobalt_ore_chunk");

    public static final List<SlimefunItemId> ALL = List.of(
            IRON_ORE_CHUNK,
            GOLD_ORE_CHUNK,
            COPPER_ORE_CHUNK,
            TIN_ORE_CHUNK,
            SILVER_ORE_CHUNK,
            ALUMINUM_ORE_CHUNK,
            LEAD_ORE_CHUNK,
            ZINC_ORE_CHUNK,
            MAGNESIUM_ORE_CHUNK,
            NICKEL_ORE_CHUNK,
            COBALT_ORE_CHUNK);

    private UpstreamOreChunks() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, IRON_ORE_CHUNK, "Iron Ore Chunk");
        registerItem(bridge, items, GOLD_ORE_CHUNK, "Gold Ore Chunk");
        registerItem(bridge, items, COPPER_ORE_CHUNK, "Copper Ore Chunk");
        registerItem(bridge, items, TIN_ORE_CHUNK, "Tin Ore Chunk");
        registerItem(bridge, items, SILVER_ORE_CHUNK, "Silver Ore Chunk");
        registerItem(bridge, items, ALUMINUM_ORE_CHUNK, "Aluminum Ore Chunk");
        registerItem(bridge, items, LEAD_ORE_CHUNK, "Lead Ore Chunk");
        registerItem(bridge, items, ZINC_ORE_CHUNK, "Zinc Ore Chunk");
        registerItem(bridge, items, MAGNESIUM_ORE_CHUNK, "Magnesium Ore Chunk");
        registerItem(bridge, items, NICKEL_ORE_CHUNK, "Nickel Ore Chunk");
        registerItem(bridge, items, COBALT_ORE_CHUNK, "Cobalt Ore Chunk");
    }

    /**
     * Representative overworld supply: midpoint of upstream {@code nextInt(amplifier * 2, 18 +
     * amplifier * 4)} (exclusive upper bound). Nether/end default 0.
     */
    public static void registerGeo(GeoResourceRegistry geo) {
        for (ChunkDef def : ChunkDef.values()) {
            int supply = representativeOverworldSupply(def.amplifier);
            geo.register(new GeoResource(
                    def.geoKey,
                    def.displayName,
                    def.itemId,
                    6,
                    true,
                    supply,
                    0,
                    0));
        }
    }

    public static int representativeOverworldSupply(int amplifier) {
        int lower = amplifier * 2;
        int upperExclusive = 18 + amplifier * 4;
        return lower + (upperExclusive - lower) / 2;
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        for (ChunkDef def : ChunkDef.values()) {
            recipes.register(SlimefunRecipe.ofIngredients(
                    def.itemId, GEO_MINER, emptyGeoMinerGrid()));
            switch (def.process) {
                case ORE_CRUSHER -> recipes.register(new SlimefunRecipe(
                        catalogId(catalog, def.outputPath),
                        RecipeType.ORE_CRUSHER,
                        List.of(def.itemId)));
                case SMELTERY -> recipes.register(new SlimefunRecipe(
                        catalogId(catalog, def.outputPath),
                        RecipeType.SMELTERY,
                        List.of(def.itemId)));
            }
        }
    }

    static List<RecipeIngredient> emptyGeoMinerGrid() {
        List<RecipeIngredient> grid = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            grid.add(RecipeIngredient.EMPTY_SLOT);
        }
        return grid;
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(itemId, name));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId slimefunId = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(slimefunId)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + slimefunId))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunOreChunks.MOD_ID, path);
    }

    private enum Process {
        ORE_CRUSHER,
        SMELTERY
    }

    private enum ChunkDef {
        IRON(IRON_ORE_CHUNK, "iron_ore_chunk", "Iron Ore Chunk", 4, Process.ORE_CRUSHER, "iron_dust"),
        GOLD(GOLD_ORE_CHUNK, "gold_ore_chunk", "Gold Ore Chunk", 2, Process.ORE_CRUSHER, "gold_dust"),
        COPPER(COPPER_ORE_CHUNK, "copper_ore_chunk", "Copper Ore Chunk", 5, Process.ORE_CRUSHER, "copper_dust"),
        TIN(TIN_ORE_CHUNK, "tin_ore_chunk", "Tin Ore Chunk", 3, Process.ORE_CRUSHER, "tin_dust"),
        SILVER(SILVER_ORE_CHUNK, "silver_ore_chunk", "Silver Ore Chunk", 2, Process.ORE_CRUSHER, "silver_dust"),
        ALUMINUM(
                ALUMINUM_ORE_CHUNK,
                "aluminum_ore_chunk",
                "Aluminum Ore Chunk",
                4,
                Process.ORE_CRUSHER,
                "aluminum_dust"),
        LEAD(LEAD_ORE_CHUNK, "lead_ore_chunk", "Lead Ore Chunk", 2, Process.ORE_CRUSHER, "lead_dust"),
        ZINC(ZINC_ORE_CHUNK, "zinc_ore_chunk", "Zinc Ore Chunk", 3, Process.ORE_CRUSHER, "zinc_dust"),
        MAGNESIUM(
                MAGNESIUM_ORE_CHUNK,
                "magnesium_ore_chunk",
                "Magnesium Ore Chunk",
                4,
                Process.ORE_CRUSHER,
                "magnesium_dust"),
        NICKEL(NICKEL_ORE_CHUNK, "nickel_ore_chunk", "Nickel Ore Chunk", 2, Process.SMELTERY, "nickel_ingot"),
        COBALT(COBALT_ORE_CHUNK, "cobalt_ore_chunk", "Cobalt Ore Chunk", 1, Process.SMELTERY, "cobalt_ingot");

        final SlimefunItemId itemId;
        final String geoKey;
        final String displayName;
        final int amplifier;
        final Process process;
        final String outputPath;

        ChunkDef(
                SlimefunItemId itemId,
                String geoKey,
                String displayName,
                int amplifier,
                Process process,
                String outputPath) {
            this.itemId = itemId;
            this.geoKey = geoKey;
            this.displayName = displayName;
            this.amplifier = amplifier;
            this.process = process;
            this.outputPath = outputPath;
        }
    }
}