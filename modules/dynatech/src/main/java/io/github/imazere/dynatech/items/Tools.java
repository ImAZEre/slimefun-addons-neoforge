package io.github.imazere.dynatech.items;

import java.util.Collections;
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
 * Full DynaTech tools, backpacks, upgrades, and bands.
 *
 * <p>Player-event / dimensional / fluid-tank world behaviours remain TODO.
 */
public final class Tools {
    public static final SlimefunItemId ELECTRICAL_STIMULATOR = id("electrical_stimulator");
    public static final SlimefunItemId ANGEL_GEM = id("angel_gem");
    public static final SlimefunItemId INVENTORY_FILTER = id("inventory_filter");
    public static final SlimefunItemId RECIPE_BOOK = id("recipe_book");
    public static final SlimefunItemId AUTO_INPUT_UPGRADE = id("auto_input_upgrade");
    public static final SlimefunItemId AUTO_OUTPUT_UPGRADE = id("auto_output_upgrade");
    public static final SlimefunItemId FLUID_TANK = id("fluid_tank");
    public static final SlimefunItemId LIQUID_TANK = id("liquid_tank");
    public static final SlimefunItemId PICNIC_BASKET = id("picnic_basket");
    public static final SlimefunItemId SOUL_BOUND_PICNIC_BASKET = id("soul_bound_picnic_basket");
    public static final SlimefunItemId DIMENSIONAL_HOME = id("dimensional_home");
    public static final SlimefunItemId ITEM_BAND_HASTE = id("haste_item_band");
    public static final SlimefunItemId ITEM_BAND_HEALTH = id("health_item_band");
    public static final SlimefunItemId TESSERACT_BINDER = id("tesseract_binder");
    public static final SlimefunItemId WITHER_SKELETON_GOLEM = id("wither_skeleton_golem");

    private Tools() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ELECTRICAL_STIMULATOR, "Electrical Stimulator"));
        bridge.registerBoundItem(items, item(ANGEL_GEM, "Flight Gem"));
        bridge.registerBoundItem(items, item(INVENTORY_FILTER, "Inventory Filter"));
        bridge.registerBoundItem(items, item(RECIPE_BOOK, "Recipe Book"));
        bridge.registerBoundItem(items, item(AUTO_INPUT_UPGRADE, "Auto Input Upgrade"));
        bridge.registerBoundItem(items, item(AUTO_OUTPUT_UPGRADE, "Auto Output Upgrade"));
        bridge.registerBoundItem(items, item(FLUID_TANK, "Fluid Tank"));
        bridge.registerBoundItem(items, item(LIQUID_TANK, "Portable Liquid Tank"));
        bridge.registerBoundItem(items, item(PICNIC_BASKET, "Picnic Basket"));
        bridge.registerBoundItem(items, item(SOUL_BOUND_PICNIC_BASKET, "Soulbound Picnic Basket"));
        bridge.registerBoundItem(items, item(DIMENSIONAL_HOME, "Dimensional Home"));
        bridge.registerBoundItem(items, item(ITEM_BAND_HASTE, "Hasty Item Band"));
        bridge.registerBoundItem(items, item(ITEM_BAND_HEALTH, "Healthy Item Band"));
        bridge.registerBoundItem(items, item(TESSERACT_BINDER, "Tesseract Binder"));
        bridge.registerBoundItem(items, item(WITHER_SKELETON_GOLEM, "Wither Golem MultiBlock"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                ELECTRICAL_STIMULATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ENERGY_REGULATORY_CIRCUIT, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                ANGEL_GEM,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VEX_GEM, Materials.GHOSTLY_ESSENCE)));
        recipes.register(new SlimefunRecipe(
                INVENTORY_FILTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                RECIPE_BOOK, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                AUTO_INPUT_UPGRADE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.ENERGY_INPUT_COMPONENT)));
        recipes.register(new SlimefunRecipe(
                AUTO_OUTPUT_UPGRADE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.ENERGY_OUTPUT_COMPONENT)));
        recipes.register(new SlimefunRecipe(
                FLUID_TANK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                LIQUID_TANK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(FLUID_TANK, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                PICNIC_BASKET, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                SOUL_BOUND_PICNIC_BASKET,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(PICNIC_BASKET, Materials.GHOSTLY_ESSENCE)));
        recipes.register(new SlimefunRecipe(
                DIMENSIONAL_HOME,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ANCIENT_MACHINE_CORE, Materials.TESSERACTING_OBJ)));
        recipes.register(new SlimefunRecipe(
                ITEM_BAND_HASTE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VEX_GEM)));
        recipes.register(new SlimefunRecipe(
                ITEM_BAND_HEALTH,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VEX_GEM)));
        recipes.register(new SlimefunRecipe(
                TESSERACT_BINDER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.TESSERACTING_OBJ)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        WITHER_SKELETON_GOLEM,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        List.of(
                                RecipeIngredient.ofVanilla("minecraft:carved_pumpkin"),
                                RecipeIngredient.ofVanilla("minecraft:polished_blackstone"),
                                RecipeIngredient.ofVanilla("minecraft:polished_blackstone"))));
    }

    public static int catalogSize() { return 15; }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(DynaTech.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
