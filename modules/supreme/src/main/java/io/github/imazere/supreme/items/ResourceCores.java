package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream Supreme resource cores (SUPREME_CORE_*), CustomCoreRecipe → CORE_FORGE_TYPE.
 *
 * <p>Paths use core_* so inventory maps SUPREME_CORE_STONE → supreme:core_stone.
 */
public final class ResourceCores {
    public static final int ITEM_COUNT = 54;

    public static final SlimefunItemId CORE_STONE = id("core_stone");
    public static final SlimefunItemId CORE_GRANITE = id("core_granite");
    public static final SlimefunItemId CORE_DIORITE = id("core_diorite");
    public static final SlimefunItemId CORE_ANDESITE = id("core_andesite");
    public static final SlimefunItemId CORE_GRAVEL = id("core_gravel");
    public static final SlimefunItemId CORE_SAND = id("core_sand");
    public static final SlimefunItemId CORE_ENDSTONE = id("core_endstone");
    public static final SlimefunItemId CORE_CLAY = id("core_clay");
    public static final SlimefunItemId CORE_SNOW = id("core_snow");
    public static final SlimefunItemId CORE_COAL = id("core_coal");
    public static final SlimefunItemId CORE_IRON = id("core_iron");
    public static final SlimefunItemId CORE_GOLD = id("core_gold");
    public static final SlimefunItemId CORE_REDSTONE = id("core_redstone");
    public static final SlimefunItemId CORE_LAPIS = id("core_lapis");
    public static final SlimefunItemId CORE_DIAMOND = id("core_diamond");
    public static final SlimefunItemId CORE_EMERALD = id("core_emerald");
    public static final SlimefunItemId CORE_QUARTZ = id("core_quartz");
    public static final SlimefunItemId CORE_NETHERITE = id("core_netherite");
    public static final SlimefunItemId CORE_RED = id("core_red");
    public static final SlimefunItemId CORE_YELLOW = id("core_yellow");
    public static final SlimefunItemId CORE_PURPLE = id("core_purple");
    public static final SlimefunItemId CORE_BLUE = id("core_blue");
    public static final SlimefunItemId CORE_BLACK = id("core_black");
    public static final SlimefunItemId CORE_GREEN = id("core_green");
    public static final SlimefunItemId CORE_PINK = id("core_pink");
    public static final SlimefunItemId CORE_GRAY = id("core_gray");
    public static final SlimefunItemId CORE_CYAN = id("core_cyan");
    public static final SlimefunItemId CORE_PORKCHOP = id("core_porkchop");
    public static final SlimefunItemId CORE_BEEF = id("core_beef");
    public static final SlimefunItemId CORE_MUTTON = id("core_mutton");
    public static final SlimefunItemId CORE_CHICKEN = id("core_chicken");
    public static final SlimefunItemId CORE_SALMON = id("core_salmon");
    public static final SlimefunItemId CORE_COD = id("core_cod");
    public static final SlimefunItemId CORE_STRING = id("core_string");
    public static final SlimefunItemId CORE_SPIDER_EYE = id("core_spider_eye");
    public static final SlimefunItemId CORE_TEAR = id("core_tear");
    public static final SlimefunItemId CORE_POTATO = id("core_potato");
    public static final SlimefunItemId CORE_APPLE = id("core_apple");
    public static final SlimefunItemId CORE_BEETROOT = id("core_beetroot");
    public static final SlimefunItemId CORE_WHEAT = id("core_wheat");
    public static final SlimefunItemId CORE_SUGAR_CANE = id("core_sugar_cane");
    public static final SlimefunItemId CORE_SWEET_BERRIES = id("core_sweet_berries");
    public static final SlimefunItemId CORE_MELON = id("core_melon");
    public static final SlimefunItemId CORE_CARROT = id("core_carrot");
    public static final SlimefunItemId CORE_PUMPKIN = id("core_pumpkin");
    public static final SlimefunItemId CORE_OAK_LOG = id("core_oak_log");
    public static final SlimefunItemId CORE_SPRUCE_LOG = id("core_spruce_log");
    public static final SlimefunItemId CORE_BIRCH_LOG = id("core_birch_log");
    public static final SlimefunItemId CORE_JUNGLE_LOG = id("core_jungle_log");
    public static final SlimefunItemId CORE_ACACIA_LOG = id("core_acacia_log");
    public static final SlimefunItemId CORE_DARK_OAK_LOG = id("core_dark_oak_log");
    public static final SlimefunItemId CORE_CRIMSON_STEM = id("core_crimson_stem");
    public static final SlimefunItemId CORE_WARPED_STEM = id("core_warped_stem");
    public static final SlimefunItemId CORE_WITHER_ROSE = id("core_wither_rose");

    private ResourceCores() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, CORE_STONE, "Supreme Cobblestone");
        registerItem(bridge, items, CORE_GRANITE, "Supreme Granite");
        registerItem(bridge, items, CORE_DIORITE, "Supreme Diorite");
        registerItem(bridge, items, CORE_ANDESITE, "Supreme Andesite");
        registerItem(bridge, items, CORE_GRAVEL, "Supreme Gravel");
        registerItem(bridge, items, CORE_SAND, "Supreme Sand");
        registerItem(bridge, items, CORE_ENDSTONE, "Supreme Endstone");
        registerItem(bridge, items, CORE_CLAY, "Supreme Clay");
        registerItem(bridge, items, CORE_SNOW, "Supreme Snow");
        registerItem(bridge, items, CORE_COAL, "Supreme Coal");
        registerItem(bridge, items, CORE_IRON, "Supreme Iron");
        registerItem(bridge, items, CORE_GOLD, "Supreme Gold");
        registerItem(bridge, items, CORE_REDSTONE, "Supreme Redstone");
        registerItem(bridge, items, CORE_LAPIS, "Supreme Lapis");
        registerItem(bridge, items, CORE_DIAMOND, "Supreme Diamond");
        registerItem(bridge, items, CORE_EMERALD, "Supreme Emerald");
        registerItem(bridge, items, CORE_QUARTZ, "Supreme Quartz");
        registerItem(bridge, items, CORE_NETHERITE, "Supreme Netherite");
        registerItem(bridge, items, CORE_RED, "Supreme Red Core");
        registerItem(bridge, items, CORE_YELLOW, "Supreme Yellow Core");
        registerItem(bridge, items, CORE_PURPLE, "Supreme Purple Core");
        registerItem(bridge, items, CORE_BLUE, "Supreme Blue Core");
        registerItem(bridge, items, CORE_BLACK, "Supreme Black Core");
        registerItem(bridge, items, CORE_GREEN, "Supreme Green Core");
        registerItem(bridge, items, CORE_PINK, "Supreme Pink Core");
        registerItem(bridge, items, CORE_GRAY, "Supreme Gray Core");
        registerItem(bridge, items, CORE_CYAN, "Supreme Cyan Core");
        registerItem(bridge, items, CORE_PORKCHOP, "Supreme Porkchop");
        registerItem(bridge, items, CORE_BEEF, "Supreme Beef");
        registerItem(bridge, items, CORE_MUTTON, "Supreme Mutton");
        registerItem(bridge, items, CORE_CHICKEN, "Supreme Chicken");
        registerItem(bridge, items, CORE_SALMON, "Supreme Salmon");
        registerItem(bridge, items, CORE_COD, "Supreme Cod");
        registerItem(bridge, items, CORE_STRING, "Supreme String");
        registerItem(bridge, items, CORE_SPIDER_EYE, "Supreme Spider Eye");
        registerItem(bridge, items, CORE_TEAR, "Supreme Tear");
        registerItem(bridge, items, CORE_POTATO, "Supreme Potato");
        registerItem(bridge, items, CORE_APPLE, "Supreme Apple");
        registerItem(bridge, items, CORE_BEETROOT, "Supreme Beetroot");
        registerItem(bridge, items, CORE_WHEAT, "Supreme Wheat");
        registerItem(bridge, items, CORE_SUGAR_CANE, "Supreme Sugar Cane");
        registerItem(bridge, items, CORE_SWEET_BERRIES, "Supreme Sweet Berries");
        registerItem(bridge, items, CORE_MELON, "Supreme Melon");
        registerItem(bridge, items, CORE_CARROT, "Supreme Carrot");
        registerItem(bridge, items, CORE_PUMPKIN, "Supreme Pumpkin");
        registerItem(bridge, items, CORE_OAK_LOG, "Supreme Oak Log");
        registerItem(bridge, items, CORE_SPRUCE_LOG, "Supreme Spruce Log");
        registerItem(bridge, items, CORE_BIRCH_LOG, "Supreme Birch Log");
        registerItem(bridge, items, CORE_JUNGLE_LOG, "Supreme Jungle Log");
        registerItem(bridge, items, CORE_ACACIA_LOG, "Supreme Acacia Log");
        registerItem(bridge, items, CORE_DARK_OAK_LOG, "Supreme Dark Oak Log");
        registerItem(bridge, items, CORE_CRIMSON_STEM, "Supreme Crimson Stem");
        registerItem(bridge, items, CORE_WARPED_STEM, "Supreme Warped Stem");
        registerItem(bridge, items, CORE_WITHER_ROSE, "Supreme Wither Rose");
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_STONE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64),
                    RecipeIngredient.ofVanilla("minecraft:cobblestone", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_GRANITE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:granite", 64),
                    RecipeIngredient.ofVanilla("minecraft:granite", 64),
                    RecipeIngredient.ofVanilla("minecraft:granite", 64),
                    RecipeIngredient.ofVanilla("minecraft:granite", 64),
                    RecipeIngredient.ofVanilla("minecraft:granite", 64),
                    RecipeIngredient.ofVanilla("minecraft:granite", 64),
                    RecipeIngredient.ofVanilla("minecraft:granite", 64),
                    RecipeIngredient.ofVanilla("minecraft:granite", 64),
                    RecipeIngredient.ofVanilla("minecraft:granite", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_DIORITE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64),
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64),
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64),
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64),
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64),
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64),
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64),
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64),
                    RecipeIngredient.ofVanilla("minecraft:diorite", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_ANDESITE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64),
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64),
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64),
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64),
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64),
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64),
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64),
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64),
                    RecipeIngredient.ofVanilla("minecraft:andesite", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_GRAVEL,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64),
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64),
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64),
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64),
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64),
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64),
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64),
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64),
                    RecipeIngredient.ofVanilla("minecraft:gravel", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_SAND,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:sand", 64),
                    RecipeIngredient.ofVanilla("minecraft:sand", 64),
                    RecipeIngredient.ofVanilla("minecraft:sand", 64),
                    RecipeIngredient.ofVanilla("minecraft:sand", 64),
                    RecipeIngredient.ofVanilla("minecraft:sand", 64),
                    RecipeIngredient.ofVanilla("minecraft:sand", 64),
                    RecipeIngredient.ofVanilla("minecraft:sand", 64),
                    RecipeIngredient.ofVanilla("minecraft:sand", 64),
                    RecipeIngredient.ofVanilla("minecraft:sand", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_ENDSTONE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64),
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64),
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64),
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64),
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64),
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64),
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64),
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64),
                    RecipeIngredient.ofVanilla("minecraft:end_stone", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_CLAY,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:clay", 64),
                    RecipeIngredient.ofVanilla("minecraft:clay", 64),
                    RecipeIngredient.ofVanilla("minecraft:clay", 64),
                    RecipeIngredient.ofVanilla("minecraft:clay", 64),
                    RecipeIngredient.ofVanilla("minecraft:clay", 64),
                    RecipeIngredient.ofVanilla("minecraft:clay", 64),
                    RecipeIngredient.ofVanilla("minecraft:clay", 64),
                    RecipeIngredient.ofVanilla("minecraft:clay", 64),
                    RecipeIngredient.ofVanilla("minecraft:clay", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_SNOW,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:snow_block", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_COAL,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:coal", 64),
                    RecipeIngredient.ofVanilla("minecraft:coal", 64),
                    RecipeIngredient.ofVanilla("minecraft:coal", 64),
                    RecipeIngredient.ofVanilla("minecraft:coal", 64),
                    RecipeIngredient.ofVanilla("minecraft:coal", 64),
                    RecipeIngredient.ofVanilla("minecraft:coal", 64),
                    RecipeIngredient.ofVanilla("minecraft:coal", 64),
                    RecipeIngredient.ofVanilla("minecraft:coal", 64),
                    RecipeIngredient.ofVanilla("minecraft:coal", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_IRON,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:iron_ingot", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_GOLD,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:gold_ingot", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_REDSTONE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64),
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64),
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64),
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64),
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64),
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64),
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64),
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64),
                    RecipeIngredient.ofVanilla("minecraft:redstone", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_LAPIS,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64),
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64),
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64),
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64),
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64),
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64),
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64),
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64),
                    RecipeIngredient.ofVanilla("minecraft:lapis_lazuli", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_DIAMOND,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64),
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64),
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64),
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64),
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64),
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64),
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64),
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64),
                    RecipeIngredient.ofVanilla("minecraft:diamond", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_EMERALD,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64),
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64),
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64),
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64),
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64),
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64),
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64),
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64),
                    RecipeIngredient.ofVanilla("minecraft:emerald", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_QUARTZ,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64),
                    RecipeIngredient.ofVanilla("minecraft:quartz_block", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_NETHERITE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64),
                    RecipeIngredient.ofVanilla("minecraft:netherite_ingot", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_RED,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:red_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:red_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:red_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:brown_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:brown_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:brown_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:red_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:red_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:red_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_YELLOW,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:yellow_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:yellow_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:yellow_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:orange_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:orange_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:orange_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:yellow_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:yellow_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:yellow_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_PURPLE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:purple_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_BLUE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:blue_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:blue_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:blue_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:light_blue_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:light_blue_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:light_blue_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:blue_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:blue_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:blue_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_BLACK,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:black_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_GREEN,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:green_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:green_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:green_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:lime_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:lime_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:lime_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:green_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:green_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:green_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_PINK,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:pink_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:pink_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:pink_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:magenta_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:magenta_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:magenta_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:pink_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:pink_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:pink_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_GRAY,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:gray_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:gray_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:gray_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:light_gray_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:light_gray_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:light_gray_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:gray_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:gray_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:gray_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_CYAN,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:cyan_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:cyan_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:cyan_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:white_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:white_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:white_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:cyan_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:cyan_dye", 64),
                    RecipeIngredient.ofVanilla("minecraft:cyan_dye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_PORKCHOP,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:porkchop", 64),
                    RecipeIngredient.ofVanilla("minecraft:porkchop", 64),
                    RecipeIngredient.ofVanilla("minecraft:porkchop", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:porkchop", 64),
                    RecipeIngredient.ofVanilla("minecraft:porkchop", 64),
                    RecipeIngredient.ofVanilla("minecraft:porkchop", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_BEEF,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:beef", 64),
                    RecipeIngredient.ofVanilla("minecraft:beef", 64),
                    RecipeIngredient.ofVanilla("minecraft:beef", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:beef", 64),
                    RecipeIngredient.ofVanilla("minecraft:beef", 64),
                    RecipeIngredient.ofVanilla("minecraft:beef", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_MUTTON,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:mutton", 64),
                    RecipeIngredient.ofVanilla("minecraft:mutton", 64),
                    RecipeIngredient.ofVanilla("minecraft:mutton", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:mutton", 64),
                    RecipeIngredient.ofVanilla("minecraft:mutton", 64),
                    RecipeIngredient.ofVanilla("minecraft:mutton", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_CHICKEN,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:chicken", 64),
                    RecipeIngredient.ofVanilla("minecraft:chicken", 64),
                    RecipeIngredient.ofVanilla("minecraft:chicken", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:blaze_rod", 64),
                    RecipeIngredient.ofVanilla("minecraft:chicken", 64),
                    RecipeIngredient.ofVanilla("minecraft:chicken", 64),
                    RecipeIngredient.ofVanilla("minecraft:chicken", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_SALMON,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:salmon", 64),
                    RecipeIngredient.ofVanilla("minecraft:salmon", 64),
                    RecipeIngredient.ofVanilla("minecraft:salmon", 64),
                    RecipeIngredient.ofVanilla("minecraft:nether_star", 64),
                    RecipeIngredient.ofVanilla("minecraft:nether_star", 64),
                    RecipeIngredient.ofVanilla("minecraft:nether_star", 64),
                    RecipeIngredient.ofVanilla("minecraft:salmon", 64),
                    RecipeIngredient.ofVanilla("minecraft:salmon", 64),
                    RecipeIngredient.ofVanilla("minecraft:salmon", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_COD,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:cod", 64),
                    RecipeIngredient.ofVanilla("minecraft:cod", 64),
                    RecipeIngredient.ofVanilla("minecraft:cod", 64),
                    RecipeIngredient.ofVanilla("minecraft:nether_star", 64),
                    RecipeIngredient.ofVanilla("minecraft:nether_star", 64),
                    RecipeIngredient.ofVanilla("minecraft:nether_star", 64),
                    RecipeIngredient.ofVanilla("minecraft:cod", 64),
                    RecipeIngredient.ofVanilla("minecraft:cod", 64),
                    RecipeIngredient.ofVanilla("minecraft:cod", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_STRING,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:string", 64),
                    RecipeIngredient.ofVanilla("minecraft:string", 64),
                    RecipeIngredient.ofVanilla("minecraft:string", 64),
                    RecipeIngredient.ofVanilla("minecraft:rotten_flesh", 64),
                    RecipeIngredient.ofVanilla("minecraft:rotten_flesh", 64),
                    RecipeIngredient.ofVanilla("minecraft:rotten_flesh", 64),
                    RecipeIngredient.ofVanilla("minecraft:string", 64),
                    RecipeIngredient.ofVanilla("minecraft:string", 64),
                    RecipeIngredient.ofVanilla("minecraft:string", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_SPIDER_EYE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:spider_eye", 64),
                    RecipeIngredient.ofVanilla("minecraft:spider_eye", 64),
                    RecipeIngredient.ofVanilla("minecraft:spider_eye", 64),
                    RecipeIngredient.ofVanilla("minecraft:bone", 64),
                    RecipeIngredient.ofVanilla("minecraft:bone", 64),
                    RecipeIngredient.ofVanilla("minecraft:bone", 64),
                    RecipeIngredient.ofVanilla("minecraft:spider_eye", 64),
                    RecipeIngredient.ofVanilla("minecraft:spider_eye", 64),
                    RecipeIngredient.ofVanilla("minecraft:spider_eye", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_TEAR,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:ghast_tear", 64),
                    RecipeIngredient.ofVanilla("minecraft:ghast_tear", 64),
                    RecipeIngredient.ofVanilla("minecraft:ghast_tear", 64),
                    RecipeIngredient.ofVanilla("minecraft:slime_ball", 64),
                    RecipeIngredient.ofVanilla("minecraft:slime_ball", 64),
                    RecipeIngredient.ofVanilla("minecraft:slime_ball", 64),
                    RecipeIngredient.ofVanilla("minecraft:ghast_tear", 64),
                    RecipeIngredient.ofVanilla("minecraft:ghast_tear", 64),
                    RecipeIngredient.ofVanilla("minecraft:ghast_tear", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_POTATO,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:potato", 64),
                    RecipeIngredient.ofVanilla("minecraft:potato", 64),
                    RecipeIngredient.ofVanilla("minecraft:potato", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_APPLE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:apple", 64),
                    RecipeIngredient.ofVanilla("minecraft:apple", 64),
                    RecipeIngredient.ofVanilla("minecraft:apple", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_BEETROOT,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:beetroot", 64),
                    RecipeIngredient.ofVanilla("minecraft:beetroot", 64),
                    RecipeIngredient.ofVanilla("minecraft:beetroot", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_WHEAT,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:wheat", 64),
                    RecipeIngredient.ofVanilla("minecraft:wheat", 64),
                    RecipeIngredient.ofVanilla("minecraft:wheat", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_SUGAR_CANE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:sugar_cane", 64),
                    RecipeIngredient.ofVanilla("minecraft:sugar_cane", 64),
                    RecipeIngredient.ofVanilla("minecraft:sugar_cane", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_SWEET_BERRIES,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:sweet_berries", 64),
                    RecipeIngredient.ofVanilla("minecraft:sweet_berries", 64),
                    RecipeIngredient.ofVanilla("minecraft:sweet_berries", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_MELON,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:melon", 64),
                    RecipeIngredient.ofVanilla("minecraft:melon", 64),
                    RecipeIngredient.ofVanilla("minecraft:melon", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_CARROT,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:carrot", 64),
                    RecipeIngredient.ofVanilla("minecraft:carrot", 64),
                    RecipeIngredient.ofVanilla("minecraft:carrot", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_PUMPKIN,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:pumpkin", 64),
                    RecipeIngredient.ofVanilla("minecraft:pumpkin", 64),
                    RecipeIngredient.ofVanilla("minecraft:pumpkin", 64),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16),
                    RecipeIngredient.ofVanilla("minecraft:honey_bottle", 16))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_OAK_LOG,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:oak_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:oak_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:oak_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:oak_log", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_SPRUCE_LOG,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:spruce_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:spruce_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:spruce_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:spruce_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:spruce_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:spruce_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:spruce_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:spruce_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:spruce_log", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_BIRCH_LOG,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:birch_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:birch_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:birch_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:birch_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:birch_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:birch_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:birch_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:birch_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:birch_log", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_JUNGLE_LOG,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:jungle_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:jungle_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:jungle_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:jungle_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:jungle_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:jungle_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:jungle_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:jungle_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:jungle_log", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_ACACIA_LOG,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:acacia_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:acacia_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:acacia_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:acacia_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:acacia_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:acacia_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:acacia_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:acacia_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:acacia_log", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_DARK_OAK_LOG,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_leaves", 64),
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_log", 64),
                    RecipeIngredient.ofVanilla("minecraft:dark_oak_log", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_CRIMSON_STEM,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:crimson_stem", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_WARPED_STEM,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64),
                    RecipeIngredient.ofVanilla("minecraft:warped_stem", 64))));
        recipes.register(SlimefunRecipe.ofIngredients(
                CORE_WITHER_ROSE,
                Machines.CORE_FORGE_TYPE,
                List.of(
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64),
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64),
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64),
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64),
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64),
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64),
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64),
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64),
                    RecipeIngredient.ofVanilla("minecraft:wither_rose", 64))));
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }
}
