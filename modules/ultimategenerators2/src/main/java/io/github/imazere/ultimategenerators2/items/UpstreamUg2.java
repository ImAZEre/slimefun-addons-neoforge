package io.github.imazere.ultimategenerators2.items;

import java.util.List;

import io.github.imazere.ultimategenerators2.UltimateGenerators2;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream UltimateGenerators2 items from
 * https://github.com/GuizhanCraft/UltimateGenerators2 UGItems.kt.
 */
public final class UpstreamUg2 {
    public static final int ITEM_COUNT = 16;

    public static final SlimefunItemId ENDLESS_GENERATOR = id("endless_generator");
    public static final SlimefunItemId DIESEL_REFINERY = id("diesel_refinery");
    public static final SlimefunItemId DIESEL_BUCKET = id("diesel_bucket");
    public static final SlimefunItemId DIESEL_GENERATOR = id("diesel_generator");
    public static final SlimefunItemId BIOMASS_EXTRACTION_MACHINE = id("biomass_extraction_machine");
    public static final SlimefunItemId BIOMASS_BUCKET = id("biomass_bucket");
    public static final SlimefunItemId BIOFUEL_REFINERY = id("biofuel_refinery");
    public static final SlimefunItemId BIOFUEL_BUCKET = id("biofuel_bucket");
    public static final SlimefunItemId BIOFUEL_GENERATOR = id("biofuel_generator");
    public static final SlimefunItemId DRAGON_BREATH_GENERATOR = id("dragon_breath_generator");
    public static final SlimefunItemId REACTION_GENERATOR = id("reaction_generator");
    public static final SlimefunItemId ENDER_CRYSTAL_GENERATOR = id("ender_crystal_generator");
    public static final SlimefunItemId ENDER_CRYSTAL_GENERATOR_BASE = id("ender_crystal_generator_base");
    public static final SlimefunItemId ENDER_CRYSTAL_GENERATOR_STABILIZER = id("ender_crystal_generator_stabilizer");
    public static final SlimefunItemId ADVANCED_BATTERY = id("advanced_battery");
    public static final SlimefunItemId BASIC_ELECTRICITY_STORAGE = id("basic_electricity_storage");

    private UpstreamUg2() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(DIESEL_BUCKET, "Diesel Bucket"));
        bridge.registerBoundItem(items, new SlimefunItem(BIOMASS_BUCKET, "Biomass Bucket"));
        bridge.registerBoundItem(items, new SlimefunItem(BIOFUEL_BUCKET, "Biofuel Bucket"));
        bridge.registerBoundItem(items, new SlimefunItem(ADVANCED_BATTERY, "Advanced Battery"));
        bridge.registerBoundBlock(items, new SlimefunItem(ENDER_CRYSTAL_GENERATOR_BASE, "Ender Crystal Generator Base"));
        bridge.registerBoundBlock(items, new SlimefunItem(ENDER_CRYSTAL_GENERATOR_STABILIZER, "Ender Crystal Generator Stabilizer"));
        bridge.registerBoundBlock(items, new SlimefunItem(BASIC_ELECTRICITY_STORAGE, "Basic Electricity Storage"));
        bridge.registerBoundMachine(items, new SlimefunItem(DIESEL_REFINERY, "Diesel Refinery"));
        bridge.registerBoundMachine(items, new SlimefunItem(BIOMASS_EXTRACTION_MACHINE, "Biomass Extraction Machine"));
        bridge.registerBoundMachine(items, new SlimefunItem(BIOFUEL_REFINERY, "Biofuel Refinery"));
        bridge.registerBoundMachine(items, new SlimefunItem(ENDLESS_GENERATOR, "Endless Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(DIESEL_GENERATOR, "Diesel Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(BIOFUEL_GENERATOR, "Biofuel Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(DRAGON_BREATH_GENERATOR, "Dragon Breath Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(REACTION_GENERATOR, "Reaction Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(ENDER_CRYSTAL_GENERATOR, "Ender Crystal Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");
        SlimefunItemId reinforced = catalogId(catalog, "reinforced_alloy_ingot");

        recipes.register(new SlimefunRecipe(DIESEL_BUCKET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(DIESEL_REFINERY)));
        recipes.register(new SlimefunRecipe(BIOMASS_BUCKET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BIOMASS_EXTRACTION_MACHINE)));
        recipes.register(new SlimefunRecipe(BIOFUEL_BUCKET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BIOFUEL_REFINERY)));
        recipes.register(new SlimefunRecipe(DIESEL_REFINERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor)));
        recipes.register(new SlimefunRecipe(BIOMASS_EXTRACTION_MACHINE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor)));
        recipes.register(new SlimefunRecipe(BIOFUEL_REFINERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BIOMASS_BUCKET, motor)));
        recipes.register(new SlimefunRecipe(DIESEL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(DIESEL_BUCKET, motor)));
        recipes.register(new SlimefunRecipe(BIOFUEL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BIOFUEL_BUCKET, motor)));
        recipes.register(new SlimefunRecipe(DRAGON_BREATH_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(reinforced, largeCap)));
        recipes.register(new SlimefunRecipe(REACTION_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(reinforced, motor)));
        recipes.register(new SlimefunRecipe(ENDER_CRYSTAL_GENERATOR_BASE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(reinforced)));
        recipes.register(new SlimefunRecipe(ENDER_CRYSTAL_GENERATOR_STABILIZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ENDER_CRYSTAL_GENERATOR_BASE)));
        recipes.register(new SlimefunRecipe(ENDER_CRYSTAL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ENDER_CRYSTAL_GENERATOR_BASE, largeCap)));
        recipes.register(new SlimefunRecipe(ENDLESS_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(REACTION_GENERATOR, largeCap)));
        recipes.register(new SlimefunRecipe(ADVANCED_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(largeCap)));
        recipes.register(new SlimefunRecipe(BASIC_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ADVANCED_BATTERY)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(UltimateGenerators2.MOD_ID, path);
    }
}
