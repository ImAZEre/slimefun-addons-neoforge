package io.github.imazere.compressioncraft.items;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.imazere.compressioncraft.CompressionCraft;
import io.github.imazere.compressioncraft.machines.CompressionChains;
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
 * Upstream CompressionCraft catalog from
 * https://github.com/JasperChaseTOQ/CompressionCraft CompressionCraftItems.java
 * (318 public SlimefunItemStacks).
 */
public final class UpstreamCompressionCraft {
    public static final int ITEM_COUNT = 318;
    public static final int MACHINE_COUNT = 12;

    public static final SlimefunItemId JC_COMPRESSOR_1 = id("jc_compressor_1");
    public static final SlimefunItemId JC_COMPRESSOR_2 = id("jc_compressor_2");
    public static final SlimefunItemId JC_COMPRESSOR_3 = id("jc_compressor_3");
    public static final SlimefunItemId JC_COMPRESSOR_4 = id("jc_compressor_4");
    public static final SlimefunItemId JC_COMPRESSOR_5 = id("jc_compressor_5");
    public static final SlimefunItemId JC_COMPRESSOR_6 = id("jc_compressor_6");
    public static final SlimefunItemId JC_DECOMPRESSOR_1 = id("jc_decompressor_1");
    public static final SlimefunItemId JC_DECOMPRESSOR_2 = id("jc_decompressor_2");
    public static final SlimefunItemId JC_DECOMPRESSOR_3 = id("jc_decompressor_3");
    public static final SlimefunItemId JC_DECOMPRESSOR_4 = id("jc_decompressor_4");
    public static final SlimefunItemId JC_DECOMPRESSOR_5 = id("jc_decompressor_5");
    public static final SlimefunItemId JC_DECOMPRESSOR_6 = id("jc_decompressor_6");
    public static final SlimefunItemId JC_COBBLESTONE_1 = id("jc_cobblestone_1");
    public static final SlimefunItemId JC_COBBLESTONE_2 = id("jc_cobblestone_2");
    public static final SlimefunItemId JC_COBBLESTONE_6 = id("jc_cobblestone_6");
    public static final SlimefunItemId JC_STONE_1 = id("jc_stone_1");
    public static final SlimefunItemId JC_DIRT_1 = id("jc_dirt_1");

    private UpstreamCompressionCraft() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_compressor_1"), "Compressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_compressor_2"), "Compressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_compressor_3"), "Compressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_compressor_4"), "Compressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_compressor_5"), "Compressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_compressor_6"), "Compressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_decompressor_1"), "Decompressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_decompressor_2"), "Decompressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_decompressor_3"), "Decompressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_decompressor_4"), "Decompressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_decompressor_5"), "Decompressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(id("jc_decompressor_6"), "Decompressor"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobblestone_1"), "Compressed Cobblestone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobblestone_2"), "Double Compressed Cobblestone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobblestone_3"), "Triple Compressed Cobblestone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobblestone_4"), "Quadruple Compressed Cobblestone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobblestone_5"), "Quintuple Compressed Cobblestone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobblestone_6"), "Sextuple Compressed Cobblestone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_stone_1"), "Compressed Stone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_stone_2"), "Double Compressed Stone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_stone_3"), "Triple Compressed Stone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_stone_4"), "Quadruple Compressed Stone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_stone_5"), "Quintuple Compressed Stone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_stone_6"), "Sextuple Compressed Stone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_andesite_1"), "Compressed Andesite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diorite_1"), "Compressed Diorite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_granite_1"), "Compressed Granite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobbled_deepslate_1"), "Compressed Cobbled Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_deepslate_1"), "Compressed Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_flint_1"), "Compressed Flint"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gravel_1"), "Compressed Gravel"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dirt_1"), "Compressed Dirt"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_ball_1"), "Compressed Clay Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_1"), "Compressed Clay"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_ball_1"), "Compressed Snow Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_block_1"), "Compressed Snow Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_obsidian_1"), "Compressed Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_crying_obsidian_1"), "Compressed Crying Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_charcoal_1"), "Compressed Charcoal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_1"), "Compressed Coal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_block_1"), "Compressed Coal Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_nugget_1"), "Compressed Iron Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_ingot_1"), "Compressed Iron Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_block_1"), "Compressed Iron Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_nugget_1"), "Compressed Gold Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_ingot_1"), "Compressed Gold Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_block_1"), "Compressed Gold Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_1"), "Compressed Redstone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_block_1"), "Compressed Redstone Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_lazuli_1"), "Compressed Lapis Lazuli"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_block_1"), "Compressed Lapis Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_1"), "Compressed Diamond"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_block_1"), "Compressed Diamond Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_1"), "Compressed Emerald"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_block_1"), "Compressed Emerald Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_shard_1"), "Compressed Amethyst Shard"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_block_1"), "Compressed Amethyst Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_small_amethyst_bud_1"), "Compressed Small Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_medium_amethyst_bud_1"), "Compressed Medium Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_large_amethyst_bud_1"), "Compressed Large Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_cluster_1"), "Compressed Amethyst Cluster"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_andesite_2"), "Double Compressed Andesite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diorite_2"), "Double Compressed Diorite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_granite_2"), "Double Compressed Granite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobbled_deepslate_2"), "Double Compressed Cobbled Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_deepslate_2"), "Double Compressed Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_flint_2"), "Double Compressed Flint"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gravel_2"), "Double Compressed Gravel"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dirt_2"), "Double Compressed Dirt"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_ball_2"), "Double Compressed Clay Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_2"), "Double Compressed Clay"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_ball_2"), "Double Compressed Snow Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_block_2"), "Double Compressed Snow Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_obsidian_2"), "Double Compressed Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_crying_obsidian_2"), "Double Compressed Crying Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_charcoal_2"), "Double Compressed Charcoal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_2"), "Double Compressed Coal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_block_2"), "Double Compressed Coal Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_nugget_2"), "Double Compressed Iron Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_ingot_2"), "Double Compressed Iron Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_block_2"), "Double Compressed Iron Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_nugget_2"), "Double Compressed Gold Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_ingot_2"), "Double Compressed Gold Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_block_2"), "Double Compressed Gold Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_2"), "Double Compressed Redstone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_block_2"), "Double Compressed Redstone Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_lazuli_2"), "Double Compressed Lapis Lazuli"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_block_2"), "Double Compressed Lapis Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_2"), "Double Compressed Diamond"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_block_2"), "Double Compressed Diamond Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_2"), "Double Compressed Emerald"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_block_2"), "Double Compressed Emerald Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_shard_2"), "Double Compressed Amethyst Shard"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_block_2"), "Double Compressed Amethyst Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_small_amethyst_bud_2"), "Double Compressed Small Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_medium_amethyst_bud_2"), "Double Compressed Medium Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_large_amethyst_bud_2"), "Double Compressed Large Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_cluster_2"), "Double Compressed Amethyst Cluster"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_andesite_3"), "Triple Compressed Andesite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diorite_3"), "Triple Compressed Diorite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_granite_3"), "Triple Compressed Granite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobbled_deepslate_3"), "Triple Compressed Cobbled Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_deepslate_3"), "Triple Compressed Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_flint_3"), "Triple Compressed Flint"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gravel_3"), "Triple Compressed Gravel"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dirt_3"), "Triple Compressed Dirt"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_ball_3"), "Triple Compressed Clay Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_3"), "Triple Compressed Clay"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_ball_3"), "Triple Compressed Snow Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_block_3"), "Triple Compressed Snow Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_obsidian_3"), "Triple Compressed Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_crying_obsidian_3"), "Triple Compressed Crying Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_charcoal_3"), "Triple Compressed Charcoal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_3"), "Triple Compressed Coal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_block_3"), "Triple Compressed Coal Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_nugget_3"), "Triple Compressed Iron Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_ingot_3"), "Triple Compressed Iron Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_block_3"), "Triple Compressed Iron Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_nugget_3"), "Triple Compressed Gold Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_ingot_3"), "Triple Compressed Gold Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_block_3"), "Triple Compressed Gold Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_3"), "Triple Compressed Redstone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_block_3"), "Triple Compressed Redstone Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_lazuli_3"), "Triple Compressed Lapis Lazuli"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_block_3"), "Triple Compressed Lapis Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_3"), "Triple Compressed Diamond"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_block_3"), "Triple Compressed Diamond Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_3"), "Triple Compressed Emerald"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_block_3"), "Triple Compressed Emerald Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_shard_3"), "Triple Compressed Amethyst Shard"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_block_3"), "Triple Compressed Amethyst Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_small_amethyst_bud_3"), "Triple Compressed Small Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_medium_amethyst_bud_3"), "Triple Compressed Medium Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_large_amethyst_bud_3"), "Triple Compressed Large Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_cluster_3"), "Triple Compressed Amethyst Cluster"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_andesite_4"), "Quadruple Compressed Andesite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diorite_4"), "Quadruple Compressed Diorite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_granite_4"), "Quadruple Compressed Granite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobbled_deepslate_4"), "Quadruple Compressed Cobbled Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_deepslate_4"), "Quadruple Compressed Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_flint_4"), "Quadruple Compressed Flint"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gravel_4"), "Quadruple Compressed Gravel"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dirt_4"), "Quadruple Compressed Dirt"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_ball_4"), "Quadruple Compressed Clay Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_4"), "Quadruple Compressed Clay"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_ball_4"), "Quadruple Compressed Snow Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_block_4"), "Quadruple Compressed Snow Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_obsidian_4"), "Quadruple Compressed Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_crying_obsidian_4"), "Quadruple Compressed Crying Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_charcoal_4"), "Quadruple Compressed Charcoal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_4"), "Quadruple Compressed Coal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_block_4"), "Quadruple Compressed Coal Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_nugget_4"), "Quadruple Compressed Iron Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_ingot_4"), "Quadruple Compressed Iron Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_block_4"), "Quadruple Compressed Iron Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_nugget_4"), "Quadruple Compressed Gold Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_ingot_4"), "Quadruple Compressed Gold Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_block_4"), "Quadruple Compressed Gold Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_4"), "Quadruple Compressed Redstone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_block_4"), "Quadruple Compressed Redstone Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_lazuli_4"), "Quadruple Compressed Lapis Lazuli"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_block_4"), "Quadruple Compressed Lapis Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_4"), "Quadruple Compressed Diamond"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_block_4"), "Quadruple Compressed Diamond Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_4"), "Quadruple Compressed Emerald"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_block_4"), "Quadruple Compressed Emerald Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_shard_4"), "Quadruple Compressed Amethyst Shard"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_block_4"), "Quadruple Compressed Amethyst Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_small_amethyst_bud_4"), "Quadruple Compressed Small Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_medium_amethyst_bud_4"), "Quadruple Compressed Medium Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_large_amethyst_bud_4"), "Quadruple Compressed Large Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_cluster_4"), "Quadruple Compressed Amethyst Cluster"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_andesite_5"), "Quintuple Compressed Andesite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diorite_5"), "Quintuple Compressed Diorite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_granite_5"), "Quintuple Compressed Granite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobbled_deepslate_5"), "Quintuple Compressed Cobbled Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_deepslate_5"), "Quintuple Compressed Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_flint_5"), "Quintuple Compressed Flint"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gravel_5"), "Quintuple Compressed Gravel"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dirt_5"), "Quintuple Compressed Dirt"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_ball_5"), "Quintuple Compressed Clay Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_5"), "Quintuple Compressed Clay"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_ball_5"), "Quintuple Compressed Snow Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_block_5"), "Quintuple Compressed Snow Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_obsidian_5"), "Quintuple Compressed Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_crying_obsidian_5"), "Quintuple Compressed Crying Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_charcoal_5"), "Quintuple Compressed Charcoal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_5"), "Quintuple Compressed Coal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_block_5"), "Quintuple Compressed Coal Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_nugget_5"), "Quintuple Compressed Iron Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_ingot_5"), "Quintuple Compressed Iron Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_block_5"), "Quintuple Compressed Iron Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_nugget_5"), "Quintuple Compressed Gold Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_ingot_5"), "Quintuple Compressed Gold Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_block_5"), "Quintuple Compressed Gold Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_5"), "Quintuple Compressed Redstone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_block_5"), "Quintuple Compressed Redstone Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_lazuli_5"), "Quintuple Compressed Lapis Lazuli"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_block_5"), "Quintuple Compressed Lapis Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_5"), "Quintuple Compressed Diamond"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_block_5"), "Quintuple Compressed Diamond Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_5"), "Quintuple Compressed Emerald"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_block_5"), "Quintuple Compressed Emerald Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_shard_5"), "Quintuple Compressed Amethyst Shard"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_block_5"), "Quintuple Compressed Amethyst Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_small_amethyst_bud_5"), "Quintuple Compressed Small Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_medium_amethyst_bud_5"), "Quintuple Compressed Medium Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_large_amethyst_bud_5"), "Quintuple Compressed Large Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_cluster_5"), "Quintuple Compressed Amethyst Cluster"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_andesite_6"), "Sextuple Compressed Andesite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diorite_6"), "Sextuple Compressed Diorite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_granite_6"), "Sextuple Compressed Granite"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_cobbled_deepslate_6"), "Sextuple Compressed Cobbled Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_deepslate_6"), "Sextuple Compressed Deepslate"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_flint_6"), "Sextuple Compressed Flint"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gravel_6"), "Sextuple Compressed Gravel"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dirt_6"), "Sextuple Compressed Dirt"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_ball_6"), "Sextuple Compressed Clay Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_clay_6"), "Sextuple Compressed Clay"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_ball_6"), "Sextuple Compressed Snow Ball"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_snow_block_6"), "Sextuple Compressed Snow Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_obsidian_6"), "Sextuple Compressed Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_crying_obsidian_6"), "Sextuple Compressed Crying Obsidian"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_charcoal_6"), "Sextuple Compressed Charcoal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_6"), "Sextuple Compressed Coal"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_coal_block_6"), "Sextuple Compressed Coal Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_nugget_6"), "Sextuple Compressed Iron Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_ingot_6"), "Sextuple Compressed Iron Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_iron_block_6"), "Sextuple Compressed Iron Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_nugget_6"), "Sextuple Compressed Gold Nugget"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_ingot_6"), "Sextuple Compressed Gold Ingot"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_gold_block_6"), "Sextuple Compressed Gold Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_6"), "Sextuple Compressed Redstone"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_redstone_block_6"), "Sextuple Compressed Redstone Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_lazuli_6"), "Sextuple Compressed Lapis Lazuli"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_lapis_block_6"), "Sextuple Compressed Lapis Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_6"), "Sextuple Compressed Diamond"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_diamond_block_6"), "Sextuple Compressed Diamond Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_6"), "Sextuple Compressed Emerald"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_emerald_block_6"), "Sextuple Compressed Emerald Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_shard_6"), "Sextuple Compressed Amethyst Shard"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_block_6"), "Sextuple Compressed Amethyst Block"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_small_amethyst_bud_6"), "Sextuple Compressed Small Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_medium_amethyst_bud_6"), "Sextuple Compressed Medium Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_large_amethyst_bud_6"), "Sextuple Compressed Large Amethyst Bud"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_amethyst_cluster_6"), "Sextuple Compressed Amethyst Cluster"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_log_1"), "Compressed Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_log_2"), "ouble Compressed Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_log_3"), "Triple Compressed Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_log_4"), "Quadruple Compressed Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_log_5"), "Quintuple Compressed Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_log_6"), "Sextuple Compressed Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_log_1"), "Compressed Birch Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_log_2"), "ouble Compressed Birch Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_log_3"), "Triple Compressed Birch Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_log_4"), "Quadruple Compressed Birch Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_log_5"), "Quintuple Compressed Birch Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_log_6"), "Sextuple Compressed Birch Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_log_1"), "Compressed Spruce Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_log_2"), "ouble Compressed Spruce Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_log_3"), "Triple Compressed Spruce Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_log_4"), "Quadruple Compressed Spruce Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_log_5"), "Quintuple Compressed Spruce Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_log_6"), "Sextuple Compressed Spruce Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_log_1"), "Compressed Dark Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_log_2"), "ouble Compressed Dark Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_log_3"), "Triple Compressed Dark Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_log_4"), "Quadruple Compressed Dark Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_log_5"), "Quintuple Compressed Dark Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_log_6"), "Sextuple Compressed Dark Oak Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_log_1"), "Compressed Jungle Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_log_2"), "ouble Compressed Jungle Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_log_3"), "Triple Compressed Jungle Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_log_4"), "Quadruple Compressed Jungle Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_log_5"), "Quintuple Compressed Jungle Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_log_6"), "Sextuple Compressed Jungle Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_log_1"), "Compressed Acacia Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_log_2"), "ouble Compressed Acacia Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_log_3"), "Triple Compressed Acacia Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_log_4"), "Quadruple Compressed Acacia Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_log_5"), "Quintuple Compressed Acacia Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_log_6"), "Sextuple Compressed Acacia Log"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_planks_1"), "Compressed Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_planks_2"), "ouble Compressed Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_planks_3"), "Triple Compressed Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_planks_4"), "Quadruple Compressed Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_planks_5"), "Quintuple Compressed Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_oak_planks_6"), "Sextuple Compressed Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_planks_1"), "Compressed Birch Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_planks_2"), "ouble Compressed Birch Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_planks_3"), "Triple Compressed Birch Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_planks_4"), "Quadruple Compressed Birch Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_planks_5"), "Quintuple Compressed Birch Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_birch_planks_6"), "Sextuple Compressed Birch Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_planks_1"), "Compressed Spruce Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_planks_2"), "ouble Compressed Spruce Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_planks_3"), "Triple Compressed Spruce Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_planks_4"), "Quadruple Compressed Spruce Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_planks_5"), "Quintuple Compressed Spruce Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_spruce_planks_6"), "Sextuple Compressed Spruce Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_planks_1"), "Compressed Dark Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_planks_2"), "ouble Compressed Dark Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_planks_3"), "Triple Compressed Dark Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_planks_4"), "Quadruple Compressed Dark Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_planks_5"), "Quintuple Compressed Dark Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_dark_oak_planks_6"), "Sextuple Compressed Dark Oak Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_planks_1"), "Compressed Jungle Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_planks_2"), "ouble Compressed Jungle Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_planks_3"), "Triple Compressed Jungle Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_planks_4"), "Quadruple Compressed Jungle Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_planks_5"), "Quintuple Compressed Jungle Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_jungle_planks_6"), "Sextuple Compressed Jungle Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_planks_1"), "Compressed Acacia Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_planks_2"), "ouble Compressed Acacia Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_planks_3"), "Triple Compressed Acacia Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_planks_4"), "Quadruple Compressed Acacia Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_planks_5"), "Quintuple Compressed Acacia Planks"));
        bridge.registerBoundItem(items, new SlimefunItem(id("jc_acacia_planks_6"), "Sextuple Compressed Acacia Planks"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        // Exact upstream machine crafts from CompressionCraftItemSetup (9-slot ECT).
        SlimefunItemId carbon = catalogId(catalog, "carbon");
        SlimefunItemId compressedCarbon = catalogId(catalog, "compressed_carbon");
        SlimefunItemId carbonChunk = catalogId(catalog, "carbon_chunk");
        SlimefunItemId syntheticDiamond = catalogId(catalog, "synthetic_diamond");
        SlimefunItemId rawCarbonado = catalogId(catalog, "raw_carbonado");
        SlimefunItemId carbonado = catalogId(catalog, "carbonado");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId heating = catalogId(catalog, "heating_coil");
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");
        SlimefunItemId mediumCap = catalogId(catalog, "medium_capacitor");
        SlimefunItemId bigCap = catalogId(catalog, "big_capacitor");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");
        SlimefunItemId carbonadoCap = catalogId(catalog, "carbonado_edged_capacitor");
        SlimefunItemId energizedCap = catalogId(catalog, "energized_capacitor");
        RecipeIngredient piston = van("minecraft:piston");

        craftTieredMachine(recipes, id("jc_compressor_1"), carbon, smallCap, motor, piston, heating);
        craftTieredMachine(recipes, id("jc_compressor_2"), compressedCarbon, mediumCap, motor, sf(id("jc_compressor_1")), heating);
        craftTieredMachine(recipes, id("jc_compressor_3"), carbonChunk, bigCap, motor, sf(id("jc_compressor_2")), heating);
        craftTieredMachine(recipes, id("jc_compressor_4"), syntheticDiamond, largeCap, motor, sf(id("jc_compressor_3")), heating);
        craftTieredMachine(recipes, id("jc_compressor_5"), rawCarbonado, carbonadoCap, motor, sf(id("jc_compressor_4")), heating);
        craftTieredMachine(recipes, id("jc_compressor_6"), carbonado, energizedCap, motor, sf(id("jc_compressor_5")), heating);

        craftTieredMachine(recipes, id("jc_decompressor_1"), carbon, smallCap, motor, sf(id("jc_compressor_1")), heating);
        craftTieredMachine(recipes, id("jc_decompressor_2"), compressedCarbon, mediumCap, motor, sf(id("jc_decompressor_1")), heating);
        craftTieredMachine(recipes, id("jc_decompressor_3"), carbonChunk, bigCap, motor, sf(id("jc_decompressor_2")), heating);
        craftTieredMachine(recipes, id("jc_decompressor_4"), syntheticDiamond, largeCap, motor, sf(id("jc_decompressor_3")), heating);
        craftTieredMachine(recipes, id("jc_decompressor_5"), rawCarbonado, carbonadoCap, motor, sf(id("jc_decompressor_4")), heating);
        craftTieredMachine(recipes, id("jc_decompressor_6"), carbonado, energizedCap, motor, sf(id("jc_decompressor_5")), heating);

        // Upstream CcItemCompressor: 8x input -> next compressed tier (ItemCompression).
        compressChain(recipes, "acacia_log", "minecraft:acacia_log");
        compressChain(recipes, "acacia_planks", "minecraft:acacia_planks");
        compressChain(recipes, "amethyst_block", "minecraft:amethyst_block");
        compressChain(recipes, "amethyst_cluster", "minecraft:amethyst_cluster");
        compressChain(recipes, "amethyst_shard", "minecraft:amethyst_shard");
        compressChain(recipes, "andesite", "minecraft:andesite");
        compressChain(recipes, "birch_log", "minecraft:birch_log");
        compressChain(recipes, "birch_planks", "minecraft:birch_planks");
        compressChain(recipes, "charcoal", "minecraft:charcoal");
        compressChain(recipes, "clay", "minecraft:clay");
        compressChain(recipes, "clay_ball", "minecraft:clay_ball");
        compressChain(recipes, "coal", "minecraft:coal");
        compressChain(recipes, "coal_block", "minecraft:coal_block");
        compressChain(recipes, "cobbled_deepslate", "minecraft:cobbled_deepslate");
        compressChain(recipes, "cobblestone", "minecraft:cobblestone");
        compressChain(recipes, "crying_obsidian", "minecraft:crying_obsidian");
        compressChain(recipes, "dark_oak_log", "minecraft:dark_oak_log");
        compressChain(recipes, "dark_oak_planks", "minecraft:dark_oak_planks");
        compressChain(recipes, "deepslate", "minecraft:deepslate");
        compressChain(recipes, "diamond", "minecraft:diamond");
        compressChain(recipes, "diamond_block", "minecraft:diamond_block");
        compressChain(recipes, "diorite", "minecraft:diorite");
        compressChain(recipes, "dirt", "minecraft:dirt");
        compressChain(recipes, "emerald", "minecraft:emerald");
        compressChain(recipes, "emerald_block", "minecraft:emerald_block");
        compressChain(recipes, "flint", "minecraft:flint");
        compressChain(recipes, "gold_block", "minecraft:gold_block");
        compressChain(recipes, "gold_ingot", "minecraft:gold_ingot");
        compressChain(recipes, "gold_nugget", "minecraft:gold_nugget");
        compressChain(recipes, "granite", "minecraft:granite");
        compressChain(recipes, "gravel", "minecraft:gravel");
        compressChain(recipes, "iron_block", "minecraft:iron_block");
        compressChain(recipes, "iron_ingot", "minecraft:iron_ingot");
        compressChain(recipes, "iron_nugget", "minecraft:iron_nugget");
        compressChain(recipes, "jungle_log", "minecraft:jungle_log");
        compressChain(recipes, "jungle_planks", "minecraft:jungle_planks");
        compressChain(recipes, "lapis_block", "minecraft:lapis_block");
        compressChain(recipes, "lapis_lazuli", "minecraft:lapis_lazuli");
        compressChain(recipes, "large_amethyst_bud", "minecraft:large_amethyst_bud");
        compressChain(recipes, "medium_amethyst_bud", "minecraft:medium_amethyst_bud");
        compressChain(recipes, "oak_log", "minecraft:oak_log");
        compressChain(recipes, "oak_planks", "minecraft:oak_planks");
        compressChain(recipes, "obsidian", "minecraft:obsidian");
        compressChain(recipes, "redstone", "minecraft:redstone");
        compressChain(recipes, "redstone_block", "minecraft:redstone_block");
        compressChain(recipes, "small_amethyst_bud", "minecraft:small_amethyst_bud");
        compressChain(recipes, "snow_ball", "minecraft:snowball");
        compressChain(recipes, "snow_block", "minecraft:snow_block");
        compressChain(recipes, "spruce_log", "minecraft:spruce_log");
        compressChain(recipes, "spruce_planks", "minecraft:spruce_planks");
        compressChain(recipes, "stone", "minecraft:stone");

        // Reverse decompress recipes (SF→SF). Tier-1 → vanilla is runtime-only
        // (SlimefunRecipe results are Slimefun ids); see CompressionChains + ItemDecompressorLogic.
        decompressChains(recipes);
    }

    private static void craftTieredMachine(
            RecipeRegistry recipes,
            SlimefunItemId result,
            SlimefunItemId corner,
            SlimefunItemId capacitor,
            SlimefunItemId motor,
            RecipeIngredient center,
            SlimefunItemId heating) {
        recipes.register(SlimefunRecipe.ofIngredients(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(corner),
                sf(capacitor),
                sf(corner),
                sf(motor),
                center,
                sf(motor),
                sf(corner),
                sf(heating),
                sf(corner)));
    }

    private static void compressChain(RecipeRegistry recipes, String base, String vanillaId) {
        SlimefunItemId tier1 = id("jc_" + base + "_1");
        recipes.register(SlimefunRecipe.ofIngredients(
                tier1, Machines.COMPACTOR_TYPE, RecipeIngredient.ofVanilla(vanillaId, 8)));
        for (int tier = 2; tier <= 6; tier++) {
            SlimefunItemId prev = id("jc_" + base + "_" + (tier - 1));
            SlimefunItemId cur = id("jc_" + base + "_" + tier);
            recipes.register(SlimefunRecipe.ofIngredients(
                    cur, Machines.COMPACTOR_TYPE, RecipeIngredient.ofSlimefun(prev, 8)));
        }
    }

    private static void decompressChains(RecipeRegistry recipes) {
        for (CompressionChains.DecompressStep step : CompressionChains.decompressSteps().values()) {
            Optional<SlimefunItemId> slimefunOut = step.output().slimefunId();
            if (slimefunOut.isEmpty()) {
                continue; // vanilla tier-0 residual — runtime ItemDecompressorLogic only
            }
            recipes.register(SlimefunRecipe.ofIngredients(
                    slimefunOut.get(),
                    Machines.DECOMPRESSOR_TYPE,
                    RecipeIngredient.ofSlimefun(step.input(), 1)));
        }
    }

    private static RecipeIngredient sf(SlimefunItemId itemId) {
        return RecipeIngredient.ofSlimefun(itemId);
    }

    private static RecipeIngredient van(String vanillaId) {
        return RecipeIngredient.ofVanilla(vanillaId);
    }

    public static List<SlimefunItemId> machineIds() {
        List<SlimefunItemId> ids = new ArrayList<>();
        ids.add(id("jc_compressor_1"));
        ids.add(id("jc_compressor_2"));
        ids.add(id("jc_compressor_3"));
        ids.add(id("jc_compressor_4"));
        ids.add(id("jc_compressor_5"));
        ids.add(id("jc_compressor_6"));
        ids.add(id("jc_decompressor_1"));
        ids.add(id("jc_decompressor_2"));
        ids.add(id("jc_decompressor_3"));
        ids.add(id("jc_decompressor_4"));
        ids.add(id("jc_decompressor_5"));
        ids.add(id("jc_decompressor_6"));
        return ids;
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(CompressionCraft.MOD_ID, path);
    }
}
