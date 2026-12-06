package io.github.imazere.dynatech.items;

import java.util.List;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Residual DynaTech public recipe-key catalogs: Orechid conversions + mill repair crafts from
 * {@code Recipes.Keys} / {@code Recipes.*_REPAIR}.
 *
 * <p>Skipped (not registered Slimefun stacks / group noise): {@code ITEMS}/{@code ITEM_GROUPS}/
 * {@code RECIPES}/{@code TOOLS}/{@code RESOURCES}/{@code _UI_KEY}/{@code APIARIES}/…
 * {@code SPEED_ITEM_BAND} (key only — never {@code .register()}'d). {@code VEX_GEM_ALT} registered
 * as an alternate craft path marker.
 */
public final class UpstreamDynaResidual {
    public static final int ITEM_COUNT = 29;

    public static final RecipeType ORECHID_TYPE = new RecipeType(DynaTech.MOD_ID, "orechid");

    public static final SlimefunItemId CHARCOAL_TO_COAL = id("charcoal_to_coal");
    public static final SlimefunItemId VEX_GEM_ALT = id("vex_gem_alt");

    public static final SlimefunItemId STONE_TO_COAL_ORE = id("stone_to_coal_ore");
    public static final SlimefunItemId STONE_TO_IRON_ORE = id("stone_to_iron_ore");
    public static final SlimefunItemId STONE_TO_GOLD_ORE = id("stone_to_gold_ore");
    public static final SlimefunItemId STONE_TO_COPPER_ORE = id("stone_to_copper_ore");
    public static final SlimefunItemId STONE_TO_LAPIS_ORE = id("stone_to_lapis_ore");
    public static final SlimefunItemId STONE_TO_REDSTONE_ORE = id("stone_to_redstone_ore");
    public static final SlimefunItemId STONE_TO_DIAMOND_ORE = id("stone_to_diamond_ore");
    public static final SlimefunItemId STONE_TO_EMERALD_CORE = id("stone_to_emerald_core");

    public static final SlimefunItemId NETHERRACK_TO_QUARTZ_ORE = id("netherrack_to_quartz_ore");
    public static final SlimefunItemId NETHERRACK_TO_GOLD_ORE = id("netherrack_to_gold_ore");
    public static final SlimefunItemId NETHERRACK_TO_ANCIENT_DEBRIS = id("netherrack_to_ancient_debris");
    public static final SlimefunItemId NETHERRACK_TO_BASALT = id("netherrack_to_basalt");
    public static final SlimefunItemId NETHERRACK_TO_BLACKSTONE = id("netherrack_to_blackstone");

    public static final SlimefunItemId DEEPSLATE_TO_COAL_ORE = id("deepslate_to_coal_ore");
    public static final SlimefunItemId DEEPSLATE_TO_IRON_ORE = id("deepslate_to_iron_ore");
    public static final SlimefunItemId DEEPSLATE_TO_GOLD_ORE = id("deepslate_to_gold_ore");
    public static final SlimefunItemId DEEPSLATE_TO_COPPER_ORE = id("deepslate_to_copper_ore");
    public static final SlimefunItemId DEEPSLATE_TO_LAPIS_ORE = id("deepslate_to_lapis_ore");
    public static final SlimefunItemId DEEPSLATE_TO_REDSTONE_ORE = id("deepslate_to_redstone_ore");
    public static final SlimefunItemId DEEPSLATE_TO_DIAMOND_ORE = id("deepslate_to_diamond_ore");
    public static final SlimefunItemId DEEPSLATE_TO_EMERALD_CORE = id("deepslate_to_emerald_core");

    public static final SlimefunItemId WATER_MILL_REPAIR = id("water_mill_repair");
    public static final SlimefunItemId WATER_MILL_2_REPAIR = id("water_mill_2_repair");
    public static final SlimefunItemId WIND_MILL_REPAIR = id("wind_mill_repair");
    public static final SlimefunItemId WIND_MILL_2_REPAIR = id("wind_mill_2_repair");
    public static final SlimefunItemId EGG_MILL_REPAIR = id("egg_mill_repair");
    public static final SlimefunItemId EGG_MILL_2_REPAIR = id("egg_mill_2_repair");

    private UpstreamDynaResidual() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, CHARCOAL_TO_COAL, "Charcoal to Coal");
        registerItem(bridge, items, VEX_GEM_ALT, "Vex Gem (Alt)");
        registerItem(bridge, items, STONE_TO_COAL_ORE, "Orechid: Stone → Coal Ore");
        registerItem(bridge, items, STONE_TO_IRON_ORE, "Orechid: Stone → Iron Ore");
        registerItem(bridge, items, STONE_TO_GOLD_ORE, "Orechid: Stone → Gold Ore");
        registerItem(bridge, items, STONE_TO_COPPER_ORE, "Orechid: Stone → Copper Ore");
        registerItem(bridge, items, STONE_TO_LAPIS_ORE, "Orechid: Stone → Lapis Ore");
        registerItem(bridge, items, STONE_TO_REDSTONE_ORE, "Orechid: Stone → Redstone Ore");
        registerItem(bridge, items, STONE_TO_DIAMOND_ORE, "Orechid: Stone → Diamond Ore");
        registerItem(bridge, items, STONE_TO_EMERALD_CORE, "Orechid: Stone → Emerald Ore");
        registerItem(bridge, items, NETHERRACK_TO_QUARTZ_ORE, "Orechid: Netherrack → Quartz Ore");
        registerItem(bridge, items, NETHERRACK_TO_GOLD_ORE, "Orechid: Netherrack → Gold Ore");
        registerItem(bridge, items, NETHERRACK_TO_ANCIENT_DEBRIS, "Orechid: Netherrack → Ancient Debris");
        registerItem(bridge, items, NETHERRACK_TO_BASALT, "Orechid: Netherrack → Basalt");
        registerItem(bridge, items, NETHERRACK_TO_BLACKSTONE, "Orechid: Netherrack → Blackstone");
        registerItem(bridge, items, DEEPSLATE_TO_COAL_ORE, "Orechid: Deepslate → Coal Ore");
        registerItem(bridge, items, DEEPSLATE_TO_IRON_ORE, "Orechid: Deepslate → Iron Ore");
        registerItem(bridge, items, DEEPSLATE_TO_GOLD_ORE, "Orechid: Deepslate → Gold Ore");
        registerItem(bridge, items, DEEPSLATE_TO_COPPER_ORE, "Orechid: Deepslate → Copper Ore");
        registerItem(bridge, items, DEEPSLATE_TO_LAPIS_ORE, "Orechid: Deepslate → Lapis Ore");
        registerItem(bridge, items, DEEPSLATE_TO_REDSTONE_ORE, "Orechid: Deepslate → Redstone Ore");
        registerItem(bridge, items, DEEPSLATE_TO_DIAMOND_ORE, "Orechid: Deepslate → Diamond Ore");
        registerItem(bridge, items, DEEPSLATE_TO_EMERALD_CORE, "Orechid: Deepslate → Emerald Ore");
        registerMachine(bridge, items, WATER_MILL_REPAIR, "Water Mill Repair");
        registerMachine(bridge, items, WATER_MILL_2_REPAIR, "Hydro Turbine Repair");
        registerMachine(bridge, items, WIND_MILL_REPAIR, "Wind Mill Repair");
        registerMachine(bridge, items, WIND_MILL_2_REPAIR, "Wind Turbine Repair");
        registerMachine(bridge, items, EGG_MILL_REPAIR, "Egg Mill Repair");
        registerMachine(bridge, items, EGG_MILL_2_REPAIR, "Egg Mill II Repair");
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.registerType(ORECHID_TYPE);
        recipes.register(SlimefunRecipe.ofIngredients(
                CHARCOAL_TO_COAL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:charcoal")));
        recipes.register(new SlimefunRecipe(VEX_GEM_ALT, RecipeType.MAGIC_WORKBENCH, List.of(Materials.VEX_GEM)));

        recipes.register(orechid(STONE_TO_COAL_ORE, "minecraft:stone"));
        recipes.register(orechid(STONE_TO_IRON_ORE, "minecraft:stone"));
        recipes.register(orechid(STONE_TO_GOLD_ORE, "minecraft:stone"));
        recipes.register(orechid(STONE_TO_COPPER_ORE, "minecraft:stone"));
        recipes.register(orechid(STONE_TO_LAPIS_ORE, "minecraft:stone"));
        recipes.register(orechid(STONE_TO_REDSTONE_ORE, "minecraft:stone"));
        recipes.register(orechid(STONE_TO_DIAMOND_ORE, "minecraft:stone"));
        recipes.register(orechid(STONE_TO_EMERALD_CORE, "minecraft:stone"));
        recipes.register(orechid(NETHERRACK_TO_QUARTZ_ORE, "minecraft:netherrack"));
        recipes.register(orechid(NETHERRACK_TO_GOLD_ORE, "minecraft:netherrack"));
        recipes.register(orechid(NETHERRACK_TO_ANCIENT_DEBRIS, "minecraft:netherrack"));
        recipes.register(orechid(NETHERRACK_TO_BASALT, "minecraft:netherrack"));
        recipes.register(orechid(NETHERRACK_TO_BLACKSTONE, "minecraft:netherrack"));
        recipes.register(orechid(DEEPSLATE_TO_COAL_ORE, "minecraft:deepslate"));
        recipes.register(orechid(DEEPSLATE_TO_IRON_ORE, "minecraft:deepslate"));
        recipes.register(orechid(DEEPSLATE_TO_GOLD_ORE, "minecraft:deepslate"));
        recipes.register(orechid(DEEPSLATE_TO_COPPER_ORE, "minecraft:deepslate"));
        recipes.register(orechid(DEEPSLATE_TO_LAPIS_ORE, "minecraft:deepslate"));
        recipes.register(orechid(DEEPSLATE_TO_REDSTONE_ORE, "minecraft:deepslate"));
        recipes.register(orechid(DEEPSLATE_TO_DIAMOND_ORE, "minecraft:deepslate"));
        recipes.register(orechid(DEEPSLATE_TO_EMERALD_CORE, "minecraft:deepslate"));

        recipes.register(new SlimefunRecipe(
                WATER_MILL_REPAIR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DEGRADED_WATER_MILL, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                WATER_MILL_2_REPAIR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DEGRADED_WATER_MILL_2, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                WIND_MILL_REPAIR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DEGRADED_WIND_MILL, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                WIND_MILL_2_REPAIR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DEGRADED_WIND_MILL_2, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                EGG_MILL_REPAIR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DEGRADED_EGG_MILL, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                EGG_MILL_2_REPAIR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DEGRADED_EGG_MILL_2, Materials.STAINLESS_STEEL_INGOT)));
    }

    private static SlimefunRecipe orechid(SlimefunItemId result, String vanilla) {
        return SlimefunRecipe.ofIngredients(result, ORECHID_TYPE, RecipeIngredient.ofVanilla(vanilla));
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(id, name));
    }

    private static void registerMachine(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundMachine(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(DynaTech.MOD_ID, path);
    }
}
