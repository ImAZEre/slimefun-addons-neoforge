package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Full Supreme production-card roster from upstream SimpleCard + AdvancedCard.
 *
 * <p>Recipes use IngredientCatalog dust/alloy/motor ids when present; otherwise local Supreme mats.
 */
public final class Cards {
    public static final int ITEM_COUNT = 69;

    public static final SlimefunItemId CARD_ALUMINUM_DUST = id("card_aluminum_dust");
    public static final SlimefunItemId CARD_AMETHYST = id("card_amethyst");
    public static final SlimefunItemId CARD_ANDESITE = id("card_andesite");
    public static final SlimefunItemId CARD_APPLE = id("card_apple");
    public static final SlimefunItemId CARD_BLAZE_ROD = id("card_blaze_rod");
    public static final SlimefunItemId CARD_CLAY = id("card_clay");
    public static final SlimefunItemId CARD_COAL = id("card_coal");
    public static final SlimefunItemId CARD_COPPER = id("card_copper");
    public static final SlimefunItemId CARD_COPPER_DUST = id("card_copper_dust");
    public static final SlimefunItemId CARD_DIAMOND = id("card_diamond");
    public static final SlimefunItemId CARD_DIORITE = id("card_diorite");
    public static final SlimefunItemId CARD_EMERALD = id("card_emerald");
    public static final SlimefunItemId CARD_ENDSTONE = id("card_endstone");
    public static final SlimefunItemId CARD_GLOW_INK_SAC = id("card_glow_ink_sac");
    public static final SlimefunItemId CARD_GOLD = id("card_gold");
    public static final SlimefunItemId CARD_GOLD_DUST = id("card_gold_dust");
    public static final SlimefunItemId CARD_GRANITE = id("card_granite");
    public static final SlimefunItemId CARD_GRAVEL = id("card_gravel");
    public static final SlimefunItemId CARD_HONEY_BOTTLE = id("card_honey_bottle");
    public static final SlimefunItemId CARD_INK_SAC = id("card_ink_sac");
    public static final SlimefunItemId CARD_IRON = id("card_iron");
    public static final SlimefunItemId CARD_IRON_DUST = id("card_iron_dust");
    public static final SlimefunItemId CARD_LAPIS = id("card_lapis");
    public static final SlimefunItemId CARD_LEAD_DUST = id("card_lead_dust");
    public static final SlimefunItemId CARD_MAGNESIUM_DUST = id("card_magnesium_dust");
    public static final SlimefunItemId CARD_NETHERITE = id("card_netherite");
    public static final SlimefunItemId CARD_NETHER_STAR = id("card_nether_star");
    public static final SlimefunItemId CARD_QUARTZ = id("card_quartz");
    public static final SlimefunItemId CARD_QUARTZ_BLOCK = id("card_quartz_block");
    public static final SlimefunItemId CARD_REDSTONE = id("card_redstone");
    public static final SlimefunItemId CARD_SAND = id("card_sand");
    public static final SlimefunItemId CARD_SILVER_DUST = id("card_silver_dust");
    public static final SlimefunItemId CARD_SLIME_BALL = id("card_slime_ball");
    public static final SlimefunItemId CARD_SNOW = id("card_snow");
    public static final SlimefunItemId CARD_STONE = id("card_stone");
    public static final SlimefunItemId CARD_TIN_DUST = id("card_tin_dust");
    public static final SlimefunItemId CARD_WITHER_ROSE = id("card_wither_rose");
    public static final SlimefunItemId CARD_ZINC_DUST = id("card_zinc_dust");
    public static final SlimefunItemId CARD_ALUMINUM_BRASS = id("card_aluminum_brass");
    public static final SlimefunItemId CARD_ALUMINUM_BRONZE = id("card_aluminum_bronze");
    public static final SlimefunItemId CARD_BATTERY = id("card_battery");
    public static final SlimefunItemId CARD_BILLON = id("card_billon");
    public static final SlimefunItemId CARD_BRASS = id("card_brass");
    public static final SlimefunItemId CARD_BRONZE = id("card_bronze");
    public static final SlimefunItemId CARD_CARBON = id("card_carbon");
    public static final SlimefunItemId CARD_CARBONADO = id("card_carbonado");
    public static final SlimefunItemId CARD_CARBON_PRESS = id("card_carbon_press");
    public static final SlimefunItemId CARD_COBALT = id("card_cobalt");
    public static final SlimefunItemId CARD_CORINTHIAN_BRONZE = id("card_corinthian_bronze");
    public static final SlimefunItemId CARD_DAMASCUS = id("card_damascus");
    public static final SlimefunItemId CARD_DURALUMIN = id("card_duralumin");
    public static final SlimefunItemId CARD_ELECTRIC_MOTOR = id("card_electric_motor");
    public static final SlimefunItemId CARD_ELECTRO_MAGNET = id("card_electro_magnet");
    public static final SlimefunItemId CARD_FERROSILICON = id("card_ferrosilicon");
    public static final SlimefunItemId CARD_GOLD24K = id("card_gold24k");
    public static final SlimefunItemId CARD_HARDENED_METAL = id("card_hardened_metal");
    public static final SlimefunItemId CARD_HEATING_COIL = id("card_heating_coil");
    public static final SlimefunItemId CARD_MAGNET = id("card_magnet");
    public static final SlimefunItemId CARD_NICKEL = id("card_nickel");
    public static final SlimefunItemId CARD_PLASTIC_SHEET = id("card_plastic_sheet");
    public static final SlimefunItemId CARD_REDSTONE_ALLOY = id("card_redstone_alloy");
    public static final SlimefunItemId CARD_REINFORCED_ALLOY = id("card_reinforced_alloy");
    public static final SlimefunItemId CARD_SILICON = id("card_silicon");
    public static final SlimefunItemId CARD_SOLDER = id("card_solder");
    public static final SlimefunItemId CARD_STEEL = id("card_steel");
    public static final SlimefunItemId CARD_SULFATE = id("card_sulfate");
    public static final SlimefunItemId CARD_SYNTHETIC_DIAMOND = id("card_synthetic_diamond");
    public static final SlimefunItemId CARD_SYNTHETIC_EMERALD = id("card_synthetic_emerald");
    public static final SlimefunItemId CARD_SYNTHETIC_SAPPHIRE = id("card_synthetic_sapphire");

    private Cards() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, CARD_ALUMINUM_DUST, "Card Machine Aluminum Dust");
        registerItem(bridge, items, CARD_AMETHYST, "Card Machine Amethyst");
        registerItem(bridge, items, CARD_ANDESITE, "Card Machine Andesite");
        registerItem(bridge, items, CARD_APPLE, "Card Machine Apple");
        registerItem(bridge, items, CARD_BLAZE_ROD, "Card Machine Blaze Rod");
        registerItem(bridge, items, CARD_CLAY, "Card Machine Clay");
        registerItem(bridge, items, CARD_COAL, "Card Machine Coal");
        registerItem(bridge, items, CARD_COPPER, "Card Machine Copper");
        registerItem(bridge, items, CARD_COPPER_DUST, "Card Machine Copper Dust");
        registerItem(bridge, items, CARD_DIAMOND, "Card Machine Diamond");
        registerItem(bridge, items, CARD_DIORITE, "Card Machine Diorite");
        registerItem(bridge, items, CARD_EMERALD, "Card Machine Emerald");
        registerItem(bridge, items, CARD_ENDSTONE, "Card Machine Endstone");
        registerItem(bridge, items, CARD_GLOW_INK_SAC, "Card Machine Glow Ink Sac");
        registerItem(bridge, items, CARD_GOLD, "Card Machine Gold");
        registerItem(bridge, items, CARD_GOLD_DUST, "Card Machine Gold Dust");
        registerItem(bridge, items, CARD_GRANITE, "Card Machine Granite");
        registerItem(bridge, items, CARD_GRAVEL, "Card Machine Gravel");
        registerItem(bridge, items, CARD_HONEY_BOTTLE, "Card Machine Honey Bottle");
        registerItem(bridge, items, CARD_INK_SAC, "Card Machine Ink Sac");
        registerItem(bridge, items, CARD_IRON, "Card Machine Iron");
        registerItem(bridge, items, CARD_IRON_DUST, "Card Machine Iron Dust");
        registerItem(bridge, items, CARD_LAPIS, "Card Machine Lapis");
        registerItem(bridge, items, CARD_LEAD_DUST, "Card Machine Lead Dust");
        registerItem(bridge, items, CARD_MAGNESIUM_DUST, "Card Machine Magnesium Dust");
        registerItem(bridge, items, CARD_NETHERITE, "Card Machine Netherite");
        registerItem(bridge, items, CARD_NETHER_STAR, "Card Machine Nether Star");
        registerItem(bridge, items, CARD_QUARTZ, "Card Machine Quartz");
        registerItem(bridge, items, CARD_QUARTZ_BLOCK, "Card Machine Quartz Block");
        registerItem(bridge, items, CARD_REDSTONE, "Card Machine Redstone");
        registerItem(bridge, items, CARD_SAND, "Card Machine Sand");
        registerItem(bridge, items, CARD_SILVER_DUST, "Card Machine Silver Dust");
        registerItem(bridge, items, CARD_SLIME_BALL, "Card Machine Slime Ball");
        registerItem(bridge, items, CARD_SNOW, "Card Machine Snow");
        registerItem(bridge, items, CARD_STONE, "Card Machine Stone");
        registerItem(bridge, items, CARD_TIN_DUST, "Card Machine Tin Dust");
        registerItem(bridge, items, CARD_WITHER_ROSE, "Card Machine Wither Rose");
        registerItem(bridge, items, CARD_ZINC_DUST, "Card Machine Zinc Dust");
        registerItem(bridge, items, CARD_ALUMINUM_BRASS, "Card Machine Aluminum Brass");
        registerItem(bridge, items, CARD_ALUMINUM_BRONZE, "Card Machine Aluminum Bronze");
        registerItem(bridge, items, CARD_BATTERY, "Card Machine Battery");
        registerItem(bridge, items, CARD_BILLON, "Card Machine Billon");
        registerItem(bridge, items, CARD_BRASS, "Card Machine Brass");
        registerItem(bridge, items, CARD_BRONZE, "Card Machine Bronze");
        registerItem(bridge, items, CARD_CARBON, "Card Machine Carbon");
        registerItem(bridge, items, CARD_CARBONADO, "Card Machine Carbonado");
        registerItem(bridge, items, CARD_CARBON_PRESS, "Card Machine Carbon Press");
        registerItem(bridge, items, CARD_COBALT, "Card Machine Cobalt");
        registerItem(bridge, items, CARD_CORINTHIAN_BRONZE, "Card Machine Corinthian Bronze");
        registerItem(bridge, items, CARD_DAMASCUS, "Card Machine Damascus");
        registerItem(bridge, items, CARD_DURALUMIN, "Card Machine Duralumin");
        registerItem(bridge, items, CARD_ELECTRIC_MOTOR, "Card Machine Electric Motor");
        registerItem(bridge, items, CARD_ELECTRO_MAGNET, "Card Machine Electro Magnet");
        registerItem(bridge, items, CARD_FERROSILICON, "Card Machine Ferrosilicon");
        registerItem(bridge, items, CARD_GOLD24K, "Card Machine Gold24k");
        registerItem(bridge, items, CARD_HARDENED_METAL, "Card Machine Hardened Metal");
        registerItem(bridge, items, CARD_HEATING_COIL, "Card Machine Heating Coil");
        registerItem(bridge, items, CARD_MAGNET, "Card Machine Magnet");
        registerItem(bridge, items, CARD_NICKEL, "Card Machine Nickel");
        registerItem(bridge, items, CARD_PLASTIC_SHEET, "Card Machine Plastic Sheet");
        registerItem(bridge, items, CARD_REDSTONE_ALLOY, "Card Machine Redstone Alloy");
        registerItem(bridge, items, CARD_REINFORCED_ALLOY, "Card Machine Reinforced Alloy");
        registerItem(bridge, items, CARD_SILICON, "Card Machine Silicon");
        registerItem(bridge, items, CARD_SOLDER, "Card Machine Solder");
        registerItem(bridge, items, CARD_STEEL, "Card Machine Steel");
        registerItem(bridge, items, CARD_SULFATE, "Card Machine Sulfate");
        registerItem(bridge, items, CARD_SYNTHETIC_DIAMOND, "Card Machine Synthetic Diamond");
        registerItem(bridge, items, CARD_SYNTHETIC_EMERALD, "Card Machine Synthetic Emerald");
        registerItem(bridge, items, CARD_SYNTHETIC_SAPPHIRE, "Card Machine Synthetic Sapphire");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId aluminumDust = catalogId(catalog, "aluminum_dust");
        SlimefunItemId copperDust = catalogId(catalog, "copper_dust");
        SlimefunItemId goldDust = catalogId(catalog, "gold_dust");
        SlimefunItemId ironDust = catalogId(catalog, "iron_dust");
        SlimefunItemId leadDust = catalogId(catalog, "lead_dust");
        SlimefunItemId silverDust = catalogId(catalog, "silver_dust");
        SlimefunItemId tinDust = catalogId(catalog, "tin_dust");
        SlimefunItemId zincDust = catalogId(catalog, "zinc_dust");
        SlimefunItemId magnesiumDust = catalogId(catalog, "magnesium_dust");
        SlimefunItemId aluminumIngot = catalogId(catalog, "aluminum_ingot");
        SlimefunItemId tinIngot = catalogId(catalog, "tin_ingot");
        SlimefunItemId bronze = catalogId(catalog, "bronze_ingot");
        SlimefunItemId billon = catalogId(catalog, "billon_ingot");
        SlimefunItemId brass = catalogId(catalog, "brass_ingot");
        SlimefunItemId steel = catalogId(catalog, "steel_ingot");
        SlimefunItemId damascus = catalogId(catalog, "damascus_steel_ingot");
        SlimefunItemId reinforced = catalogId(catalog, "reinforced_alloy_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId electromagnet = catalogId(catalog, "electromagnet");
        SlimefunItemId coil = catalogId(catalog, "heating_coil");
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");

        recipes.register(new SlimefunRecipe(CARD_ALUMINUM_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, aluminumDust)));
        recipes.register(new SlimefunRecipe(CARD_AMETHYST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.DUST_AMETHYST)));
        recipes.register(new SlimefunRecipe(CARD_ANDESITE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_APPLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_BLAZE_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_CLAY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_COAL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_COPPER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_COPPER_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, copperDust)));
        recipes.register(new SlimefunRecipe(CARD_DIAMOND, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SYNTHETIC_RUBY)));
        recipes.register(new SlimefunRecipe(CARD_DIORITE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_EMERALD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SYNTHETIC_AMETHYST)));
        recipes.register(new SlimefunRecipe(CARD_ENDSTONE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_GLOW_INK_SAC, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.DUST_GLOW_INK)));
        recipes.register(new SlimefunRecipe(CARD_GOLD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_GOLD_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, goldDust)));
        recipes.register(new SlimefunRecipe(CARD_GRANITE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_GRAVEL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_HONEY_BOTTLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_INK_SAC, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_IRON, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_IRON_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, ironDust)));
        recipes.register(new SlimefunRecipe(CARD_LAPIS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_LEAD_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, leadDust)));
        recipes.register(new SlimefunRecipe(CARD_MAGNESIUM_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, magnesiumDust)));
        recipes.register(new SlimefunRecipe(CARD_NETHERITE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.DUST_NETHERITE)));
        recipes.register(new SlimefunRecipe(CARD_NETHER_STAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_QUARTZ, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_QUARTZ_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_REDSTONE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_SAND, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_SILVER_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, silverDust)));
        recipes.register(new SlimefunRecipe(CARD_SLIME_BALL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_SNOW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_STONE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_TIN_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, tinDust)));
        recipes.register(new SlimefunRecipe(CARD_WITHER_ROSE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_ZINC_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_SIMPLE, zincDust)));
        recipes.register(new SlimefunRecipe(CARD_ALUMINUM_BRASS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, brass)));
        recipes.register(new SlimefunRecipe(CARD_ALUMINUM_BRONZE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, bronze)));
        recipes.register(new SlimefunRecipe(CARD_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ULTIMATE, smallCap)));
        recipes.register(new SlimefunRecipe(CARD_BILLON, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, billon)));
        recipes.register(new SlimefunRecipe(CARD_BRASS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, brass)));
        recipes.register(new SlimefunRecipe(CARD_BRONZE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, bronze)));
        recipes.register(new SlimefunRecipe(CARD_CARBON, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_CARBONADO, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ULTIMATE, Materials.THORNIUM_CARBONADO)));
        recipes.register(new SlimefunRecipe(CARD_CARBON_PRESS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, Materials.THORNIUM_CARBONADO)));
        recipes.register(new SlimefunRecipe(CARD_COBALT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, steel)));
        recipes.register(new SlimefunRecipe(CARD_CORINTHIAN_BRONZE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, bronze)));
        recipes.register(new SlimefunRecipe(CARD_DAMASCUS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, damascus)));
        recipes.register(new SlimefunRecipe(CARD_DURALUMIN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, aluminumIngot)));
        recipes.register(new SlimefunRecipe(CARD_ELECTRIC_MOTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ULTIMATE, motor, smallCap)));
        recipes.register(new SlimefunRecipe(CARD_ELECTRO_MAGNET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ULTIMATE, electromagnet)));
        recipes.register(new SlimefunRecipe(CARD_FERROSILICON, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, steel)));
        recipes.register(new SlimefunRecipe(CARD_GOLD24K, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, goldDust)));
        recipes.register(new SlimefunRecipe(CARD_HARDENED_METAL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ULTIMATE, reinforced)));
        recipes.register(new SlimefunRecipe(CARD_HEATING_COIL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ULTIMATE, coil)));
        recipes.register(new SlimefunRecipe(CARD_MAGNET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ULTIMATE, electromagnet)));
        recipes.register(new SlimefunRecipe(CARD_NICKEL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, steel)));
        recipes.register(new SlimefunRecipe(CARD_PLASTIC_SHEET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, Materials.ALLOY_PLATE)));
        recipes.register(new SlimefunRecipe(CARD_REDSTONE_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, reinforced)));
        recipes.register(new SlimefunRecipe(CARD_REINFORCED_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ULTIMATE, reinforced)));
        recipes.register(new SlimefunRecipe(CARD_SILICON, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_SOLDER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, tinIngot)));
        recipes.register(new SlimefunRecipe(CARD_STEEL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, steel)));
        recipes.register(new SlimefunRecipe(CARD_SULFATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(CARD_SYNTHETIC_DIAMOND, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, Materials.SYNTHETIC_RUBY)));
        recipes.register(new SlimefunRecipe(CARD_SYNTHETIC_EMERALD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, Materials.SYNTHETIC_AMETHYST)));
        recipes.register(new SlimefunRecipe(CARD_SYNTHETIC_SAPPHIRE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CENTER_CARD_ADVANCED, Materials.SYNTHETIC_AMETHYST)));
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }
}
