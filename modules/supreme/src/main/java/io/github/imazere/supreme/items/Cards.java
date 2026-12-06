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
 * High-value Supreme production cards (upstream SimpleCard / AdvancedCard subset).
 *
 * <p>Recipes pull IngredientCatalog dust/alloy/motor ids so cards are concrete under #11 APIs.
 * Full 60+ card roster deferred; center cards already live in Materials.
 */
public final class Cards {
    public static final int ITEM_COUNT = 12;

    public static final SlimefunItemId CARD_STONE = id("card_stone");
    public static final SlimefunItemId CARD_IRON = id("card_iron");
    public static final SlimefunItemId CARD_GOLD = id("card_gold");
    public static final SlimefunItemId CARD_COAL = id("card_coal");
    public static final SlimefunItemId CARD_DIAMOND = id("card_diamond");
    public static final SlimefunItemId CARD_IRON_DUST = id("card_iron_dust");
    public static final SlimefunItemId CARD_GOLD_DUST = id("card_gold_dust");
    public static final SlimefunItemId CARD_STEEL = id("card_steel");
    public static final SlimefunItemId CARD_BRONZE = id("card_bronze");
    public static final SlimefunItemId CARD_ELECTRIC_MOTOR = id("card_electric_motor");
    public static final SlimefunItemId CARD_HEATING_COIL = id("card_heating_coil");
    public static final SlimefunItemId CARD_REINFORCED_ALLOY = id("card_reinforced_alloy");

    private Cards() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, CARD_STONE, "Card Machine Stone");
        registerItem(bridge, items, CARD_IRON, "Card Machine Iron");
        registerItem(bridge, items, CARD_GOLD, "Card Machine Gold");
        registerItem(bridge, items, CARD_COAL, "Card Machine Coal");
        registerItem(bridge, items, CARD_DIAMOND, "Card Machine Diamond");
        registerItem(bridge, items, CARD_IRON_DUST, "Card Machine Iron Dust");
        registerItem(bridge, items, CARD_GOLD_DUST, "Card Machine Gold Dust");
        registerItem(bridge, items, CARD_STEEL, "Card Machine Steel");
        registerItem(bridge, items, CARD_BRONZE, "Card Machine Bronze");
        registerItem(bridge, items, CARD_ELECTRIC_MOTOR, "Card Machine Electric Motor");
        registerItem(bridge, items, CARD_HEATING_COIL, "Card Machine Heating Coil");
        registerItem(bridge, items, CARD_REINFORCED_ALLOY, "Card Machine Reinforced Alloy");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId ironDust = catalogId(catalog, "iron_dust");
        SlimefunItemId goldDust = catalogId(catalog, "gold_dust");
        SlimefunItemId steel = catalogId(catalog, "steel_ingot");
        SlimefunItemId bronze = catalogId(catalog, "bronze_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId coil = catalogId(catalog, "heating_coil");
        SlimefunItemId reinforced = catalogId(catalog, "reinforced_alloy_ingot");
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");

        recipes.register(new SlimefunRecipe(
                CARD_STONE, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(
                CARD_COAL, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_SIMPLE, Materials.SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(
                CARD_IRON, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_SIMPLE, ironDust)));
        recipes.register(new SlimefunRecipe(
                CARD_GOLD, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_SIMPLE, goldDust)));
        recipes.register(new SlimefunRecipe(
                CARD_DIAMOND, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_ADVANCED, Materials.SYNTHETIC_RUBY)));
        recipes.register(new SlimefunRecipe(
                CARD_IRON_DUST, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_SIMPLE, ironDust, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(
                CARD_GOLD_DUST, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_SIMPLE, goldDust, Materials.SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(
                CARD_STEEL, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_ADVANCED, steel)));
        recipes.register(new SlimefunRecipe(
                CARD_BRONZE, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_ADVANCED, bronze)));
        recipes.register(new SlimefunRecipe(
                CARD_ELECTRIC_MOTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_ULTIMATE, motor, smallCap)));
        recipes.register(new SlimefunRecipe(
                CARD_HEATING_COIL, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_ULTIMATE, coil)));
        recipes.register(new SlimefunRecipe(
                CARD_REINFORCED_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.CENTER_CARD_ULTIMATE, reinforced, Materials.THORNIUM_INGOT)));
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
