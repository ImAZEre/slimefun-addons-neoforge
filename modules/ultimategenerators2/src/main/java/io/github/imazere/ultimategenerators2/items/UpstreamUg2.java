package io.github.imazere.ultimategenerators2.items;


import io.github.imazere.ultimategenerators2.UltimateGenerators2;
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
 * Upstream UltimateGenerators2 items from
 * https://github.com/GuizhanCraft/UltimateGenerators2 {@code UGItems.kt} /
 * {@code UGItemSetup.kt}.
 *
 * <p>Skips modular stacks defined in {@code UGItems} but never {@code .register()}ed upstream
 * (thermal neutron reactor, rainbow reactor/alloy/glass, modular regulator). Includes legacy
 * ender crystal generator parts for catalog parity with the prior slice.
 */
public final class UpstreamUg2 {
    public static final int ITEM_COUNT = 38;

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
    public static final SlimefunItemId SOLID_STORAGE_EXPANSION = id("solid_storage_expansion");
    public static final SlimefunItemId LIQUID_STORAGE_EXPANSION = id("liquid_storage_expansion");
    public static final SlimefunItemId ENDER_LUMP_4 = id("ender_lump_4");
    public static final SlimefunItemId RUNE_COMPLEX_ENDER = id("rune_complex_ender");
    public static final SlimefunItemId ENDER_CRYSTAL_ENHANCER = id("ender_crystal_enhancer");
    public static final SlimefunItemId HEAVY_WATER_BUCKET = id("heavy_water_bucket");
    public static final SlimefunItemId NEUTRON_MODERATOR = id("neutron_moderator");
    public static final SlimefunItemId THERMAL_NEUTRON_REACTOR_COOLANT_CELL = id("thermal_neutron_reactor_coolant_cell");
    public static final SlimefunItemId HEAVY_WATER_REFINING_MACHINE = id("heavy_water_refining_machine");
    public static final SlimefunItemId ELECTRICITY_STORAGE_UNIT = id("electricity_storage_unit");
    public static final SlimefunItemId ADVANCED_BATTERY = id("advanced_battery");
    public static final SlimefunItemId ALPHA_BATTERY = id("alpha_battery");
    public static final SlimefunItemId BETA_BATTERY = id("beta_battery");
    public static final SlimefunItemId GAMMA_BATTERY = id("gamma_battery");
    public static final SlimefunItemId GLASS_ELECTRICITY_TRANSMITTER = id("glass_electricity_transmitter");
    public static final SlimefunItemId BASIC_ELECTRICITY_STORAGE = id("basic_electricity_storage");
    public static final SlimefunItemId ADVANCED_ELECTRICITY_STORAGE = id("advanced_electricity_storage");
    public static final SlimefunItemId ALPHA_ELECTRICITY_STORAGE = id("alpha_electricity_storage");
    public static final SlimefunItemId BETA_ELECTRICITY_STORAGE = id("beta_electricity_storage");
    public static final SlimefunItemId GAMMA_ELECTRICITY_STORAGE = id("gamma_electricity_storage");
    public static final SlimefunItemId LAMBDA_ELECTRICITY_STORAGE = id("lambda_electricity_storage");
    public static final SlimefunItemId KAPA_ELECTRICITY_STORAGE = id("kapa_electricity_storage");
    public static final SlimefunItemId PHI_ELECTRICITY_STORAGE = id("phi_electricity_storage");
    public static final SlimefunItemId QUANTUM_SOLAR_GENERATOR = id("quantum_solar_generator");

    private UpstreamUg2() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, new SlimefunItem(ENDLESS_GENERATOR, "Endless Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(DIESEL_REFINERY, "Diesel Refinery"));
        bridge.registerBoundItem(items, new SlimefunItem(DIESEL_BUCKET, "Diesel Bucket"));
        bridge.registerBoundMachine(items, new SlimefunItem(DIESEL_GENERATOR, "Diesel Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(BIOMASS_EXTRACTION_MACHINE, "Biomass Extraction Machine"));
        bridge.registerBoundItem(items, new SlimefunItem(BIOMASS_BUCKET, "Biomass Bucket"));
        bridge.registerBoundMachine(items, new SlimefunItem(BIOFUEL_REFINERY, "Biofuel Refinery"));
        bridge.registerBoundItem(items, new SlimefunItem(BIOFUEL_BUCKET, "Biofuel Bucket"));
        bridge.registerBoundMachine(items, new SlimefunItem(BIOFUEL_GENERATOR, "Biofuel Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(DRAGON_BREATH_GENERATOR, "Dragon Breath Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(REACTION_GENERATOR, "Reaction Generator"));
        bridge.registerBoundMachine(items, new SlimefunItem(ENDER_CRYSTAL_GENERATOR, "Ender Crystal Generator"));
        bridge.registerBoundBlock(items, new SlimefunItem(ENDER_CRYSTAL_GENERATOR_BASE, "Ender Crystal Generator Base"));
        bridge.registerBoundBlock(items, new SlimefunItem(ENDER_CRYSTAL_GENERATOR_STABILIZER, "Ender Crystal Generator Stabilizer"));
        bridge.registerBoundItem(items, new SlimefunItem(SOLID_STORAGE_EXPANSION, "Solid Storage Expansion"));
        bridge.registerBoundItem(items, new SlimefunItem(LIQUID_STORAGE_EXPANSION, "Liquid Storage Expansion"));
        bridge.registerBoundItem(items, new SlimefunItem(ENDER_LUMP_4, "Ender Lump IV"));
        bridge.registerBoundItem(items, new SlimefunItem(RUNE_COMPLEX_ENDER, "Complex Ender Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(ENDER_CRYSTAL_ENHANCER, "Ender Crystal Enhancer"));
        bridge.registerBoundItem(items, new SlimefunItem(HEAVY_WATER_BUCKET, "Heavy Water Bucket"));
        bridge.registerBoundItem(items, new SlimefunItem(NEUTRON_MODERATOR, "Neutron Moderator"));
        bridge.registerBoundItem(items, new SlimefunItem(THERMAL_NEUTRON_REACTOR_COOLANT_CELL, "Thermal Neutron Reactor Coolant Cell"));
        bridge.registerBoundMachine(items, new SlimefunItem(HEAVY_WATER_REFINING_MACHINE, "Heavy Water Refining Machine"));
        bridge.registerBoundItem(items, new SlimefunItem(ELECTRICITY_STORAGE_UNIT, "Electricity Storage Unit"));
        bridge.registerBoundItem(items, new SlimefunItem(ADVANCED_BATTERY, "Advanced Battery"));
        bridge.registerBoundItem(items, new SlimefunItem(ALPHA_BATTERY, "Alpha Battery"));
        bridge.registerBoundItem(items, new SlimefunItem(BETA_BATTERY, "Beta Battery"));
        bridge.registerBoundItem(items, new SlimefunItem(GAMMA_BATTERY, "Gamma Battery"));
        bridge.registerBoundBlock(items, new SlimefunItem(GLASS_ELECTRICITY_TRANSMITTER, "Glass Electricity Transmitter"));
        bridge.registerBoundBlock(items, new SlimefunItem(BASIC_ELECTRICITY_STORAGE, "Basic Electricity Storage"));
        bridge.registerBoundBlock(items, new SlimefunItem(ADVANCED_ELECTRICITY_STORAGE, "Advanced Electricity Storage"));
        bridge.registerBoundBlock(items, new SlimefunItem(ALPHA_ELECTRICITY_STORAGE, "Alpha Electricity Storage"));
        bridge.registerBoundBlock(items, new SlimefunItem(BETA_ELECTRICITY_STORAGE, "Beta Electricity Storage"));
        bridge.registerBoundBlock(items, new SlimefunItem(GAMMA_ELECTRICITY_STORAGE, "Gamma Electricity Storage"));
        bridge.registerBoundBlock(items, new SlimefunItem(LAMBDA_ELECTRICITY_STORAGE, "Lambda Electricity Storage"));
        bridge.registerBoundBlock(items, new SlimefunItem(KAPA_ELECTRICITY_STORAGE, "Kapa Electricity Storage"));
        bridge.registerBoundBlock(items, new SlimefunItem(PHI_ELECTRICITY_STORAGE, "Phi Electricity Storage"));
        bridge.registerBoundMachine(items, new SlimefunItem(QUANTUM_SOLAR_GENERATOR, "Quantum Solar Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId heatingCoil = catalogId(catalog, "heating_coil");
        SlimefunItemId hardenedGlass = catalogId(catalog, "hardened_glass");
        SlimefunItemId redstoneAlloy = catalogId(catalog, "redstone_alloy");
        SlimefunItemId aluminum = catalogId(catalog, "aluminum_ingot");
        SlimefunItemId plastic = catalogId(catalog, "plastic_sheet");
        SlimefunItemId oilBucket = catalogId(catalog, "bucket_of_oil");
        SlimefunItemId battery = catalogId(catalog, "battery");
        SlimefunItemId basicCircuit = catalogId(catalog, "basic_circuit_board");
        SlimefunItemId advancedCircuit = catalogId(catalog, "advanced_circuit_board");
        SlimefunItemId copper = catalogId(catalog, "copper_ingot");
        SlimefunItemId mediumCap = catalogId(catalog, "medium_capacitor");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");
        SlimefunItemId reinforced = catalogId(catalog, "reinforced_alloy_ingot");
        SlimefunItemId cargoOut = catalogId(catalog, "cargo_node_output");
        SlimefunItemId androidItems = catalogId(catalog, "android_interface_items");
        SlimefunItemId androidFuel = catalogId(catalog, "android_interface_fuel");
        SlimefunItemId enderLump3 = catalogId(catalog, "ender_lump_3");
        SlimefunItemId enderRune = catalogId(catalog, "ancient_rune_ender");
        SlimefunItemId gold24k = catalogId(catalog, "gold_24k");
        SlimefunItemId stoneChunk = catalogId(catalog, "stone_chunk");
        SlimefunItemId carbonChunk = catalogId(catalog, "carbon_chunk");
        SlimefunItemId reactorCoolant = catalogId(catalog, "nether_ice_coolant_cell");
        SlimefunItemId dustWasher2 = catalogId(catalog, "electric_dust_washer_2");
        SlimefunItemId duralumin = catalogId(catalog, "duralumin_ingot");
        SlimefunItemId billon = catalogId(catalog, "billon_ingot");
        SlimefunItemId lead = catalogId(catalog, "lead_ingot");
        SlimefunItemId solar4 = catalogId(catalog, "solar_generator_4");

        recipes.register(SlimefunRecipe.ofIngredients(
                SOLID_STORAGE_EXPANSION, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(cargoOut),
                RecipeIngredient.ofSlimefun(aluminum), RecipeIngredient.ofSlimefun(androidItems), RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.ofSlimefun(aluminum), RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofSlimefun(aluminum)));

        recipes.register(SlimefunRecipe.ofIngredients(
                LIQUID_STORAGE_EXPANSION, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(cargoOut),
                RecipeIngredient.ofSlimefun(aluminum), RecipeIngredient.ofSlimefun(androidFuel), RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.ofSlimefun(aluminum), RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofSlimefun(aluminum)));

        recipes.register(SlimefunRecipe.ofIngredients(
                DIESEL_BUCKET, RecipeType.ENHANCED_CRAFTING_TABLE, RecipeIngredient.ofSlimefun(oilBucket)));
        recipes.register(SlimefunRecipe.ofIngredients(BIOMASS_BUCKET, RecipeType.ENHANCED_CRAFTING_TABLE));
        recipes.register(SlimefunRecipe.ofIngredients(BIOFUEL_BUCKET, RecipeType.ENHANCED_CRAFTING_TABLE, RecipeIngredient.ofSlimefun(BIOMASS_BUCKET)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ENDER_LUMP_4, RecipeType.ANCIENT_ALTAR,
                RecipeIngredient.ofSlimefun(enderLump3), RecipeIngredient.ofSlimefun(enderLump3), RecipeIngredient.ofSlimefun(enderLump3),
                RecipeIngredient.ofSlimefun(enderLump3), RecipeIngredient.ofSlimefun(enderLump3), RecipeIngredient.ofSlimefun(enderLump3),
                RecipeIngredient.ofSlimefun(enderLump3), RecipeIngredient.ofSlimefun(enderLump3), RecipeIngredient.ofSlimefun(enderLump3)));

        recipes.register(SlimefunRecipe.ofIngredients(
                RUNE_COMPLEX_ENDER, RecipeType.ANCIENT_ALTAR,
                RecipeIngredient.ofSlimefun(enderRune), RecipeIngredient.ofSlimefun(gold24k), RecipeIngredient.ofSlimefun(enderRune),
                RecipeIngredient.ofSlimefun(ENDER_LUMP_4), RecipeIngredient.ofSlimefun(stoneChunk), RecipeIngredient.ofSlimefun(ENDER_LUMP_4),
                RecipeIngredient.ofSlimefun(enderRune), RecipeIngredient.ofSlimefun(gold24k), RecipeIngredient.ofSlimefun(enderRune)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ENDER_CRYSTAL_ENHANCER, RecipeType.ANCIENT_ALTAR,
                RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofVanilla("minecraft:glass"),
                RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofSlimefun(ENDER_LUMP_4), RecipeIngredient.ofVanilla("minecraft:glass"),
                RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofVanilla("minecraft:glass")));

        recipes.register(SlimefunRecipe.ofIngredients(
                HEAVY_WATER_BUCKET, RecipeType.ENHANCED_CRAFTING_TABLE, RecipeIngredient.ofVanilla("minecraft:water_bucket")));

        recipes.register(SlimefunRecipe.ofIngredients(
                NEUTRON_MODERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofSlimefun(HEAVY_WATER_BUCKET), RecipeIngredient.ofVanilla("minecraft:glass"),
                RecipeIngredient.ofSlimefun(HEAVY_WATER_BUCKET), RecipeIngredient.ofSlimefun(carbonChunk), RecipeIngredient.ofSlimefun(HEAVY_WATER_BUCKET),
                RecipeIngredient.ofVanilla("minecraft:glass"), RecipeIngredient.ofSlimefun(HEAVY_WATER_BUCKET), RecipeIngredient.ofVanilla("minecraft:glass")));

        recipes.register(SlimefunRecipe.ofIngredients(
                THERMAL_NEUTRON_REACTOR_COOLANT_CELL, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(HEAVY_WATER_BUCKET),
                RecipeIngredient.ofSlimefun(reactorCoolant),
                RecipeIngredient.ofSlimefun(HEAVY_WATER_BUCKET)));

        recipes.register(SlimefunRecipe.ofIngredients(
                DIESEL_REFINERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(heatingCoil),
                RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(hardenedGlass),
                RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(motor), RecipeIngredient.ofSlimefun(hardenedGlass)));

        recipes.register(SlimefunRecipe.ofIngredients(
                BIOMASS_EXTRACTION_MACHINE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(aluminum), RecipeIngredient.ofVanilla("minecraft:piston"), RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(hardenedGlass),
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofVanilla("minecraft:hopper"), RecipeIngredient.ofSlimefun(heatingCoil)));

        recipes.register(SlimefunRecipe.ofIngredients(
                BIOFUEL_REFINERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(plastic), RecipeIngredient.ofSlimefun(heatingCoil),
                RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(hardenedGlass),
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(motor), RecipeIngredient.ofSlimefun(heatingCoil)));

        recipes.register(SlimefunRecipe.ofIngredients(
                HEAVY_WATER_REFINING_MACHINE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(hardenedGlass),
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(dustWasher2), RecipeIngredient.ofSlimefun(heatingCoil),
                RecipeIngredient.ofSlimefun(basicCircuit), RecipeIngredient.ofSlimefun(mediumCap), RecipeIngredient.ofSlimefun(basicCircuit)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRICITY_STORAGE_UNIT, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(hardenedGlass),
                RecipeIngredient.ofSlimefun(aluminum), RecipeIngredient.ofSlimefun(battery), RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(hardenedGlass)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ADVANCED_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(battery), RecipeIngredient.ofSlimefun(basicCircuit), RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(copper), RecipeIngredient.ofSlimefun(copper), RecipeIngredient.ofSlimefun(copper),
                RecipeIngredient.ofSlimefun(battery), RecipeIngredient.ofSlimefun(basicCircuit), RecipeIngredient.ofSlimefun(battery)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ALPHA_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(ADVANCED_BATTERY), RecipeIngredient.ofSlimefun(advancedCircuit), RecipeIngredient.ofSlimefun(ADVANCED_BATTERY),
                RecipeIngredient.ofSlimefun(copper), RecipeIngredient.ofSlimefun(ELECTRICITY_STORAGE_UNIT), RecipeIngredient.ofSlimefun(copper),
                RecipeIngredient.ofSlimefun(ADVANCED_BATTERY), RecipeIngredient.ofSlimefun(advancedCircuit), RecipeIngredient.ofSlimefun(ADVANCED_BATTERY)));

        recipes.register(SlimefunRecipe.ofIngredients(
                BETA_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(ALPHA_BATTERY), RecipeIngredient.ofSlimefun(advancedCircuit), RecipeIngredient.ofSlimefun(ALPHA_BATTERY),
                RecipeIngredient.ofSlimefun(copper), RecipeIngredient.ofSlimefun(ELECTRICITY_STORAGE_UNIT), RecipeIngredient.ofSlimefun(copper),
                RecipeIngredient.ofSlimefun(ALPHA_BATTERY), RecipeIngredient.ofSlimefun(advancedCircuit), RecipeIngredient.ofSlimefun(ALPHA_BATTERY)));

        recipes.register(SlimefunRecipe.ofIngredients(
                GAMMA_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(BETA_BATTERY), RecipeIngredient.ofSlimefun(advancedCircuit), RecipeIngredient.ofSlimefun(BETA_BATTERY),
                RecipeIngredient.ofSlimefun(copper), RecipeIngredient.ofSlimefun(ELECTRICITY_STORAGE_UNIT), RecipeIngredient.ofSlimefun(copper),
                RecipeIngredient.ofSlimefun(BETA_BATTERY), RecipeIngredient.ofSlimefun(advancedCircuit), RecipeIngredient.ofSlimefun(BETA_BATTERY)));

        recipes.register(SlimefunRecipe.ofIngredients(
                GLASS_ELECTRICITY_TRANSMITTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.ofSlimefun(aluminum), RecipeIngredient.ofSlimefun(ELECTRICITY_STORAGE_UNIT), RecipeIngredient.ofSlimefun(aluminum),
                RecipeIngredient.ofSlimefun(aluminum)));

        recipes.register(SlimefunRecipe.ofIngredients(
                BASIC_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(battery), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(aluminum), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(battery), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(battery)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ADVANCED_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(ADVANCED_BATTERY), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(BASIC_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(ADVANCED_BATTERY)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ALPHA_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(ALPHA_BATTERY), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(ADVANCED_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(ALPHA_BATTERY)));

        recipes.register(SlimefunRecipe.ofIngredients(
                BETA_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(BETA_BATTERY), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(ALPHA_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(BETA_BATTERY)));

        recipes.register(SlimefunRecipe.ofIngredients(
                GAMMA_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(GAMMA_BATTERY), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(BETA_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(redstoneAlloy),
                RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(GAMMA_BATTERY)));

        recipes.register(SlimefunRecipe.ofIngredients(
                LAMBDA_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(GAMMA_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(GAMMA_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(GAMMA_ELECTRICITY_STORAGE),
                RecipeIngredient.ofSlimefun(GAMMA_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(redstoneAlloy), RecipeIngredient.ofSlimefun(GAMMA_ELECTRICITY_STORAGE),
                RecipeIngredient.ofSlimefun(GAMMA_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(GAMMA_ELECTRICITY_STORAGE), RecipeIngredient.ofSlimefun(GAMMA_ELECTRICITY_STORAGE)));

        recipes.register(new SlimefunRecipe(KAPA_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE, java.util.List.of(GAMMA_ELECTRICITY_STORAGE)));
        recipes.register(new SlimefunRecipe(PHI_ELECTRICITY_STORAGE, RecipeType.ENHANCED_CRAFTING_TABLE, java.util.List.of(LAMBDA_ELECTRICITY_STORAGE)));

        recipes.register(new SlimefunRecipe(ENDLESS_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, java.util.List.of(REACTION_GENERATOR, largeCap)));

        recipes.register(SlimefunRecipe.ofIngredients(
                DIESEL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(duralumin),
                RecipeIngredient.ofSlimefun(duralumin), RecipeIngredient.ofSlimefun(motor), RecipeIngredient.ofSlimefun(duralumin),
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(duralumin), RecipeIngredient.ofSlimefun(heatingCoil)));

        recipes.register(SlimefunRecipe.ofIngredients(
                BIOFUEL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(billon), RecipeIngredient.ofSlimefun(heatingCoil),
                RecipeIngredient.ofSlimefun(billon), RecipeIngredient.ofSlimefun(motor), RecipeIngredient.ofSlimefun(billon),
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(billon), RecipeIngredient.ofSlimefun(heatingCoil)));

        recipes.register(SlimefunRecipe.ofIngredients(
                DRAGON_BREATH_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(heatingCoil),
                RecipeIngredient.ofSlimefun(plastic), RecipeIngredient.ofSlimefun(enderRune), RecipeIngredient.ofSlimefun(plastic),
                RecipeIngredient.ofSlimefun(enderLump3), RecipeIngredient.ofSlimefun(mediumCap), RecipeIngredient.ofSlimefun(advancedCircuit)));

        recipes.register(SlimefunRecipe.ofIngredients(
                REACTION_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(lead), RecipeIngredient.ofSlimefun(motor), RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(heatingCoil), RecipeIngredient.ofSlimefun(hardenedGlass), RecipeIngredient.ofSlimefun(heatingCoil),
                RecipeIngredient.ofSlimefun(basicCircuit), RecipeIngredient.ofSlimefun(mediumCap), RecipeIngredient.ofSlimefun(basicCircuit)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ENDER_CRYSTAL_GENERATOR_BASE, RecipeType.ENHANCED_CRAFTING_TABLE, RecipeIngredient.ofSlimefun(reinforced)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ENDER_CRYSTAL_GENERATOR_STABILIZER, RecipeType.ENHANCED_CRAFTING_TABLE, RecipeIngredient.ofSlimefun(ENDER_CRYSTAL_GENERATOR_BASE)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ENDER_CRYSTAL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(ENDER_CRYSTAL_GENERATOR_BASE), RecipeIngredient.ofSlimefun(largeCap)));

        recipes.register(SlimefunRecipe.ofIngredients(
                QUANTUM_SOLAR_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(solar4), RecipeIngredient.ofSlimefun(solar4), RecipeIngredient.ofSlimefun(solar4),
                RecipeIngredient.ofSlimefun(solar4), RecipeIngredient.ofSlimefun(advancedCircuit), RecipeIngredient.ofSlimefun(solar4),
                RecipeIngredient.ofSlimefun(solar4), RecipeIngredient.ofSlimefun(solar4), RecipeIngredient.ofSlimefun(solar4)));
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

