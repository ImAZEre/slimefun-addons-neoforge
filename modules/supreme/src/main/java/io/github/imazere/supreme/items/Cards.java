package io.github.imazere.supreme.items;

import java.util.List;
import java.util.Optional;

import io.github.imazere.supreme.Supreme;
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
        Optional<SlimefunItemId> carbon = optionalCatalog(catalog, "carbon");
        Optional<SlimefunItemId> silicon = optionalCatalog(catalog, "silicon");
        Optional<SlimefunItemId> sulfate = optionalCatalog(catalog, "sulfate");
        Optional<SlimefunItemId> nickel = optionalCatalog(catalog, "nickel_ingot");
        Optional<SlimefunItemId> cobalt = optionalCatalog(catalog, "cobalt_ingot");
        Optional<SlimefunItemId> ferrosilicon = optionalCatalog(catalog, "ferrosilicon");
        Optional<SlimefunItemId> duralumin = optionalCatalog(catalog, "duralumin_ingot");
        Optional<SlimefunItemId> aluminumBronze = optionalCatalog(catalog, "aluminum_bronze_ingot");
        Optional<SlimefunItemId> aluminumBrass = optionalCatalog(catalog, "aluminum_brass_ingot");
        Optional<SlimefunItemId> corinthian = optionalCatalog(catalog, "corinthian_bronze_ingot");
        Optional<SlimefunItemId> gold24k = optionalCatalog(catalog, "gold_24k");
        Optional<SlimefunItemId> compressedCarbon = optionalCatalog(catalog, "compressed_carbon");
        Optional<SlimefunItemId> syntheticSapphire = optionalCatalog(catalog, "synthetic_sapphire");
        Optional<SlimefunItemId> syntheticEmerald = optionalCatalog(catalog, "synthetic_emerald");
        Optional<SlimefunItemId> syntheticDiamond = optionalCatalog(catalog, "synthetic_diamond");
        Optional<SlimefunItemId> battery = optionalCatalog(catalog, "battery");
        Optional<SlimefunItemId> magnet = optionalCatalog(catalog, "magnet");
        Optional<SlimefunItemId> plastic = optionalCatalog(catalog, "plastic_sheet");
        Optional<SlimefunItemId> hardenedMetal = optionalCatalog(catalog, "hardened_metal_ingot");
        Optional<SlimefunItemId> redstoneAlloy = optionalCatalog(catalog, "redstone_alloy");
        Optional<SlimefunItemId> carbonado = optionalCatalog(catalog, "carbonado");
        Optional<SlimefunItemId> solder = optionalCatalog(catalog, "solder_ingot");
        SlimefunItemId aluminumIngot = catalogId(catalog, "aluminum_ingot");
        Optional<SlimefunItemId> tinIngot = optionalCatalog(catalog, "tin_ingot");
        SlimefunItemId bronze = catalogId(catalog, "bronze_ingot");
        Optional<SlimefunItemId> billon = optionalCatalog(catalog, "billon_ingot");
        SlimefunItemId brass = catalogId(catalog, "brass_ingot");
        SlimefunItemId steel = catalogId(catalog, "steel_ingot");
        SlimefunItemId damascus = catalogId(catalog, "damascus_steel_ingot");
        SlimefunItemId reinforced = catalogId(catalog, "reinforced_alloy_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId electromagnet = catalogId(catalog, "electromagnet");
        SlimefunItemId coil = catalogId(catalog, "heating_coil");

        // Simple cards — TechGenerator.preSetup 9-slot [in1,in2,in1 / in2,CENTER,in2 / in1,in2,in1]
        techCard(recipes, CARD_STONE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:stone"), vanilla("minecraft:cobblestone"));
        techCard(recipes, CARD_GRANITE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:polished_granite"), vanilla("minecraft:granite"));
        techCard(recipes, CARD_DIORITE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:polished_diorite"), vanilla("minecraft:diorite"));
        techCard(recipes, CARD_ANDESITE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:polished_andesite"), vanilla("minecraft:andesite"));
        techCard(recipes, CARD_GRAVEL, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:gravel"), vanilla("minecraft:gravel"));
        techCard(recipes, CARD_SAND, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:sandstone"), vanilla("minecraft:sand"));
        techCard(recipes, CARD_ENDSTONE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:end_stone_bricks"), vanilla("minecraft:end_stone"));
        techCard(recipes, CARD_CLAY, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:clay"), vanilla("minecraft:clay"));
        techCard(recipes, CARD_SNOW, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:snow_block"), vanilla("minecraft:snow_block"));
        techCard(recipes, CARD_APPLE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:apple"), vanilla("minecraft:apple"));
        techCard(recipes, CARD_NETHER_STAR, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:nether_star"), vanilla("minecraft:nether_star"));
        techCard(recipes, CARD_WITHER_ROSE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:wither_rose"), vanilla("minecraft:wither_rose"));
        techCard(recipes, CARD_SLIME_BALL, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:slime_ball"), vanilla("minecraft:slime_ball"));
        techCard(recipes, CARD_INK_SAC, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:ink_sac"), vanilla("minecraft:ink_sac"));
        techCard(recipes, CARD_GLOW_INK_SAC, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:glow_ink_sac"), vanilla("minecraft:glow_ink_sac"));
        techCard(recipes, CARD_HONEY_BOTTLE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:honey_bottle"), vanilla("minecraft:honey_bottle"));
        techCard(recipes, CARD_COAL, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:coal_block"), vanilla("minecraft:coal"));
        techCard(recipes, CARD_IRON, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:iron_block"), vanilla("minecraft:iron_ingot"));
        techCard(recipes, CARD_COPPER, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:copper_block"), vanilla("minecraft:copper_ingot"));
        techCard(recipes, CARD_GOLD, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:gold_block"), vanilla("minecraft:gold_ingot"));
        techCard(recipes, CARD_QUARTZ, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:quartz"), vanilla("minecraft:quartz"));
        techCard(recipes, CARD_QUARTZ_BLOCK, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:quartz_block"), vanilla("minecraft:quartz_block"));
        techCard(recipes, CARD_LAPIS, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:lapis_lazuli"), vanilla("minecraft:lapis_lazuli"));
        techCard(recipes, CARD_REDSTONE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:redstone_block"), vanilla("minecraft:redstone"));
        techCard(recipes, CARD_DIAMOND, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:diamond_block"), vanilla("minecraft:diamond"));
        techCard(recipes, CARD_EMERALD, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:emerald_block"), vanilla("minecraft:emerald"));
        techCard(recipes, CARD_BLAZE_ROD, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:blaze_rod"), vanilla("minecraft:blaze_rod"));
        techCard(recipes, CARD_NETHERITE, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:netherite_block"), vanilla("minecraft:netherite_ingot"));
        techCard(recipes, CARD_AMETHYST, Materials.CENTER_CARD_SIMPLE, vanilla("minecraft:amethyst_block"), vanilla("minecraft:amethyst_shard"));
        techCard(recipes, CARD_IRON_DUST, Materials.CENTER_CARD_SIMPLE, sf(ironDust), sf(ironDust));
        techCard(recipes, CARD_LEAD_DUST, Materials.CENTER_CARD_SIMPLE, sf(leadDust), sf(leadDust));
        techCard(recipes, CARD_GOLD_DUST, Materials.CENTER_CARD_SIMPLE, sf(goldDust), sf(goldDust));
        techCard(recipes, CARD_COPPER_DUST, Materials.CENTER_CARD_SIMPLE, sf(copperDust), sf(copperDust));
        techCard(recipes, CARD_MAGNESIUM_DUST, Materials.CENTER_CARD_SIMPLE, sf(magnesiumDust), sf(magnesiumDust));
        techCard(recipes, CARD_ALUMINUM_DUST, Materials.CENTER_CARD_SIMPLE, sf(aluminumDust), sf(aluminumDust));
        techCard(recipes, CARD_SILVER_DUST, Materials.CENTER_CARD_SIMPLE, sf(silverDust), sf(silverDust));
        techCard(recipes, CARD_TIN_DUST, Materials.CENTER_CARD_SIMPLE, sf(tinDust), sf(tinDust));
        techCard(recipes, CARD_ZINC_DUST, Materials.CENTER_CARD_SIMPLE, sf(zincDust), sf(zincDust));

        // Advanced / ultimate cards
        techCard(recipes, CARD_SOLDER, Materials.CENTER_CARD_SIMPLE, sf(solder.orElse(tinIngot.orElse(tinDust))), sf(solder.orElse(tinIngot.orElse(tinDust))));
        techCard(recipes, CARD_BILLON, Materials.CENTER_CARD_SIMPLE, sf(billon.orElse(bronze)), sf(billon.orElse(bronze)));
        techCard(recipes, CARD_BRONZE, Materials.CENTER_CARD_SIMPLE, sf(bronze), sf(bronze));
        techCard(recipes, CARD_BRASS, Materials.CENTER_CARD_SIMPLE, sf(brass), sf(brass));
        techCard(recipes, CARD_SULFATE, Materials.CENTER_CARD_SIMPLE, sf(sulfate.orElse(Materials.SUPREME_DUST)), sf(sulfate.orElse(Materials.SUPREME_DUST)));
        techCard(recipes, CARD_CARBON, Materials.CENTER_CARD_SIMPLE, sf(carbon.orElse(Materials.SUPREME_DUST)), sf(carbon.orElse(Materials.SUPREME_DUST)));
        techCard(recipes, CARD_SILICON, Materials.CENTER_CARD_SIMPLE, sf(silicon.orElse(Materials.SUPREME_DUST)), sf(silicon.orElse(Materials.SUPREME_DUST)));
        techCard(recipes, CARD_STEEL, Materials.CENTER_CARD_SIMPLE, sf(steel), sf(steel));
        techCard(recipes, CARD_NICKEL, Materials.CENTER_CARD_SIMPLE, sf(nickel.orElse(steel)), sf(nickel.orElse(steel)));
        techCard(recipes, CARD_DURALUMIN, Materials.CENTER_CARD_SIMPLE, sf(duralumin.orElse(aluminumIngot)), sf(duralumin.orElse(aluminumIngot)));
        techCard(recipes, CARD_FERROSILICON, Materials.CENTER_CARD_ADVANCED, sf(ferrosilicon.orElse(steel)), sf(ferrosilicon.orElse(steel)));
        techCard(recipes, CARD_DAMASCUS, Materials.CENTER_CARD_ADVANCED, sf(damascus), sf(damascus));
        techCard(recipes, CARD_COBALT, Materials.CENTER_CARD_ADVANCED, sf(cobalt.orElse(steel)), sf(cobalt.orElse(steel)));
        techCard(recipes, CARD_ALUMINUM_BRONZE, Materials.CENTER_CARD_ADVANCED, sf(aluminumBronze.orElse(bronze)), sf(aluminumBronze.orElse(bronze)));
        techCard(recipes, CARD_ALUMINUM_BRASS, Materials.CENTER_CARD_ADVANCED, sf(aluminumBrass.orElse(brass)), sf(aluminumBrass.orElse(brass)));
        techCard(recipes, CARD_CORINTHIAN_BRONZE, Materials.CENTER_CARD_ADVANCED, sf(corinthian.orElse(bronze)), sf(corinthian.orElse(bronze)));
        techCard(recipes, CARD_GOLD24K, Materials.CENTER_CARD_ADVANCED, sf(gold24k.orElse(goldDust)), sf(gold24k.orElse(goldDust)));
        techCard(recipes, CARD_CARBON_PRESS, Materials.CENTER_CARD_ADVANCED, sf(compressedCarbon.orElse(Materials.THORNIUM_CARBONADO)), sf(compressedCarbon.orElse(Materials.THORNIUM_CARBONADO)));
        techCard(recipes, CARD_SYNTHETIC_SAPPHIRE, Materials.CENTER_CARD_ADVANCED, sf(syntheticSapphire.orElse(Materials.SYNTHETIC_AMETHYST)), sf(syntheticSapphire.orElse(Materials.SYNTHETIC_AMETHYST)));
        techCard(recipes, CARD_SYNTHETIC_EMERALD, Materials.CENTER_CARD_ADVANCED, sf(syntheticEmerald.orElse(Materials.SYNTHETIC_AMETHYST)), sf(syntheticEmerald.orElse(Materials.SYNTHETIC_AMETHYST)));
        techCard(recipes, CARD_BATTERY, Materials.CENTER_CARD_ADVANCED, sf(battery.orElse(Materials.CENTER_CARD_ADVANCED)), sf(battery.orElse(Materials.CENTER_CARD_ADVANCED)));
        techCard(recipes, CARD_MAGNET, Materials.CENTER_CARD_ADVANCED, sf(magnet.orElse(electromagnet)), sf(magnet.orElse(electromagnet)));
        techCard(recipes, CARD_PLASTIC_SHEET, Materials.CENTER_CARD_ADVANCED, sf(plastic.orElse(Materials.ALLOY_PLATE)), sf(plastic.orElse(Materials.ALLOY_PLATE)));
        techCard(recipes, CARD_HARDENED_METAL, Materials.CENTER_CARD_ULTIMATE, sf(hardenedMetal.orElse(reinforced)), sf(Materials.TITANIUM_PLATE));
        techCard(recipes, CARD_REDSTONE_ALLOY, Materials.CENTER_CARD_ULTIMATE, sf(redstoneAlloy.orElse(reinforced)), sf(Materials.TITANIUM_PLATE));
        techCard(recipes, CARD_ELECTRO_MAGNET, Materials.CENTER_CARD_ULTIMATE, sf(electromagnet), sf(Materials.IRIDIUM_PLATE));
        techCard(recipes, CARD_ELECTRIC_MOTOR, Materials.CENTER_CARD_ULTIMATE, sf(motor), sf(Materials.AURUM_PLATE));
        techCard(recipes, CARD_HEATING_COIL, Materials.CENTER_CARD_ULTIMATE, sf(coil), sf(Materials.AURUM_PLATE));
        techCard(recipes, CARD_SYNTHETIC_DIAMOND, Materials.CENTER_CARD_ULTIMATE, sf(syntheticDiamond.orElse(Materials.SYNTHETIC_RUBY)), sf(Materials.ADAMANTIUM_PLATE));
        techCard(recipes, CARD_CARBONADO, Materials.CENTER_CARD_ULTIMATE, sf(carbonado.orElse(Materials.THORNIUM_CARBONADO)), sf(Materials.ADAMANTIUM_PLATE));
        techCard(recipes, CARD_REINFORCED_ALLOY, Materials.CENTER_CARD_ULTIMATE, sf(reinforced), sf(Materials.ADAMANTIUM_PLATE));
    }

    /** Upstream TechGenerator.preSetup craft: in1/in2 alternating around center card. */
    private static void techCard(
            RecipeRegistry recipes,
            SlimefunItemId result,
            SlimefunItemId center,
            RecipeIngredient in1,
            RecipeIngredient in2) {
        recipes.register(SlimefunRecipe.ofIngredients(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                in1,
                in2,
                in1,
                in2,
                RecipeIngredient.ofSlimefun(center),
                in2,
                in1,
                in2,
                in1));
    }

    private static RecipeIngredient vanilla(String id) {
        return RecipeIngredient.ofVanilla(id);
    }

    private static RecipeIngredient sf(SlimefunItemId id) {
        return RecipeIngredient.ofSlimefun(id);
    }

    private static Optional<SlimefunItemId> optionalCatalog(IngredientCatalog catalog, String path) {
        return catalog.get(SlimefunItemId.parse("slimefun:" + path)).map(e -> e.id());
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
