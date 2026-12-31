package io.github.imazere.supreme.machines;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.supreme.items.Cards;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Upstream TechGenerator process table: production card in → resource stack out (shapeless, one card).
 */
public final class SupremeTechGeneratorOutputs {
    private static final Map<SlimefunItemId, LogicalItemStack> BY_CARD = new LinkedHashMap<>();

    static {
        registerAll();
    }

    private SupremeTechGeneratorOutputs() {}

    public static Optional<LogicalItemStack> outputForCard(SlimefunItemId card) {
        return Optional.ofNullable(BY_CARD.get(card));
    }

    public static boolean isCard(SlimefunItemId id) {
        return BY_CARD.containsKey(id);
    }

    public static int cardCount() {
        return BY_CARD.size();
    }

    private static void registerAll() {
        vanilla(Cards.CARD_STONE, "minecraft:cobblestone", 64);
        vanilla(Cards.CARD_GRANITE, "minecraft:granite", 64);
        vanilla(Cards.CARD_DIORITE, "minecraft:diorite", 64);
        vanilla(Cards.CARD_ANDESITE, "minecraft:andesite", 64);
        vanilla(Cards.CARD_GRAVEL, "minecraft:gravel", 64);
        vanilla(Cards.CARD_SAND, "minecraft:sand", 64);
        vanilla(Cards.CARD_ENDSTONE, "minecraft:end_stone", 64);
        vanilla(Cards.CARD_CLAY, "minecraft:clay", 64);
        vanilla(Cards.CARD_SNOW, "minecraft:snow_block", 64);
        vanilla(Cards.CARD_APPLE, "minecraft:apple", 64);
        vanilla(Cards.CARD_NETHER_STAR, "minecraft:nether_star", 1);
        vanilla(Cards.CARD_WITHER_ROSE, "minecraft:wither_rose", 64);
        vanilla(Cards.CARD_SLIME_BALL, "minecraft:slime_ball", 64);
        vanilla(Cards.CARD_INK_SAC, "minecraft:ink_sac", 64);
        vanilla(Cards.CARD_GLOW_INK_SAC, "minecraft:glow_ink_sac", 64);
        vanilla(Cards.CARD_HONEY_BOTTLE, "minecraft:honey_bottle", 64);
        vanilla(Cards.CARD_COAL, "minecraft:coal", 64);
        vanilla(Cards.CARD_IRON, "minecraft:iron_ingot", 64);
        vanilla(Cards.CARD_COPPER, "minecraft:copper_ingot", 64);
        vanilla(Cards.CARD_GOLD, "minecraft:gold_ingot", 64);
        vanilla(Cards.CARD_QUARTZ, "minecraft:quartz", 64);
        vanilla(Cards.CARD_QUARTZ_BLOCK, "minecraft:quartz_block", 64);
        vanilla(Cards.CARD_LAPIS, "minecraft:lapis_lazuli", 64);
        vanilla(Cards.CARD_REDSTONE, "minecraft:redstone", 64);
        vanilla(Cards.CARD_DIAMOND, "minecraft:diamond", 64);
        vanilla(Cards.CARD_EMERALD, "minecraft:emerald", 64);
        vanilla(Cards.CARD_BLAZE_ROD, "minecraft:blaze_rod", 64);
        vanilla(Cards.CARD_NETHERITE, "minecraft:netherite_ingot", 64);
        vanilla(Cards.CARD_AMETHYST, "minecraft:amethyst_shard", 64);
        sf(Cards.CARD_IRON_DUST, "slimefun:iron_dust", 64);
        sf(Cards.CARD_LEAD_DUST, "slimefun:lead_dust", 64);
        sf(Cards.CARD_GOLD_DUST, "slimefun:gold_dust", 64);
        sf(Cards.CARD_COPPER_DUST, "slimefun:copper_dust", 64);
        sf(Cards.CARD_MAGNESIUM_DUST, "slimefun:magnesium_dust", 64);
        sf(Cards.CARD_ALUMINUM_DUST, "slimefun:aluminum_dust", 64);
        sf(Cards.CARD_SILVER_DUST, "slimefun:silver_dust", 64);
        sf(Cards.CARD_TIN_DUST, "slimefun:tin_dust", 64);
        sf(Cards.CARD_ZINC_DUST, "slimefun:zinc_dust", 64);
        sf(Cards.CARD_SOLDER, "slimefun:solder_ingot", 64);
        sf(Cards.CARD_BILLON, "slimefun:billon_ingot", 64);
        sf(Cards.CARD_BRONZE, "slimefun:bronze_ingot", 64);
        sf(Cards.CARD_BRASS, "slimefun:brass_ingot", 64);
        sf(Cards.CARD_SULFATE, "slimefun:sulfate", 64);
        sf(Cards.CARD_CARBON, "slimefun:carbon", 64);
        sf(Cards.CARD_SILICON, "slimefun:silicon", 64);
        sf(Cards.CARD_STEEL, "slimefun:steel_ingot", 64);
        sf(Cards.CARD_NICKEL, "slimefun:nickel_ingot", 64);
        sf(Cards.CARD_DURALUMIN, "slimefun:duralumin_ingot", 64);
        sf(Cards.CARD_FERROSILICON, "slimefun:ferrosilicon", 64);
        sf(Cards.CARD_DAMASCUS, "slimefun:damascus_steel_ingot", 64);
        sf(Cards.CARD_COBALT, "slimefun:cobalt_ingot", 64);
        sf(Cards.CARD_ALUMINUM_BRONZE, "slimefun:aluminum_bronze_ingot", 64);
        sf(Cards.CARD_ALUMINUM_BRASS, "slimefun:aluminum_brass_ingot", 64);
        sf(Cards.CARD_CORINTHIAN_BRONZE, "slimefun:corinthian_bronze_ingot", 64);
        sf(Cards.CARD_GOLD24K, "slimefun:gold_24k", 64);
        sf(Cards.CARD_CARBON_PRESS, "slimefun:compressed_carbon", 64);
        sf(Cards.CARD_SYNTHETIC_SAPPHIRE, "slimefun:synthetic_sapphire", 64);
        sf(Cards.CARD_SYNTHETIC_EMERALD, "slimefun:synthetic_emerald", 64);
        sf(Cards.CARD_BATTERY, "slimefun:battery", 64);
        sf(Cards.CARD_MAGNET, "slimefun:magnet", 64);
        sf(Cards.CARD_PLASTIC_SHEET, "slimefun:plastic_sheet", 64);
        sf(Cards.CARD_HARDENED_METAL, "slimefun:hardened_metal_ingot", 64);
        sf(Cards.CARD_REDSTONE_ALLOY, "slimefun:redstone_alloy_ingot", 64);
        sf(Cards.CARD_ELECTRO_MAGNET, "slimefun:electromagnet", 64);
        sf(Cards.CARD_ELECTRIC_MOTOR, "slimefun:electric_motor", 64);
        sf(Cards.CARD_HEATING_COIL, "slimefun:heating_coil", 64);
        sf(Cards.CARD_SYNTHETIC_DIAMOND, "slimefun:synthetic_diamond", 64);
        sf(Cards.CARD_CARBONADO, "slimefun:carbonado", 64);
        sf(Cards.CARD_REINFORCED_ALLOY, "slimefun:reinforced_alloy_ingot", 64);
    }

    private static void vanilla(SlimefunItemId card, String vanillaId, int amount) {
        BY_CARD.put(card, LogicalItemStack.ofVanilla(vanillaId, amount));
    }

    private static void sf(SlimefunItemId card, String slimefunId, int amount) {
        BY_CARD.put(card, LogicalItemStack.ofSlimefun(SlimefunItemId.parse(slimefunId), amount));
    }

}