package io.github.imazere.advancedtech.items;

import java.util.List;

import io.github.imazere.advancedtech.AdvancedTech;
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
 * Upstream AdvancedTech BaseItems from
 * https://github.com/Slimefun-Addon-Community/AdvancedTech BaseItems.java / AdvancedTech.java.
 */
public final class UpstreamBaseItems {
    public static final int ITEM_COUNT = 9;

    public static final SlimefunItemId COMMAND_HUB_ENGINE = id("command_hub_engine");
    public static final SlimefunItemId COMMAND_HUB = id("command_hub");
    public static final SlimefunItemId BOOSTED_CARBONADO = id("boosted_carbonado");
    public static final SlimefunItemId FRAMED_URANIUM = id("framed_uranium");
    public static final SlimefunItemId FIRE_CAKE = id("fire_cake");
    public static final SlimefunItemId HANDHELD_DIGGER_1 = id("handheld_digger_1");
    public static final SlimefunItemId HANDHELD_DIGGER_2 = id("handheld_digger_2");
    public static final SlimefunItemId HANDHELD_DIGGER_3 = id("handheld_digger_3");
    public static final SlimefunItemId ADVANCED_SOLAR_GEN = id("advanced_solar_gen");

    /** Paths matched by {@code AdvancedTechPlayerEvents} radiation checks. */
    public static final List<String> RADIOACTIVE_PATHS =
            List.of("command_hub_engine", "framed_uranium", "fire_cake");

    private UpstreamBaseItems() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, new SlimefunItem(COMMAND_HUB_ENGINE, "Command Hub Engine"));
        bridge.registerBoundMachine(items, new SlimefunItem(COMMAND_HUB, "Command Hub"));
        bridge.registerBoundItem(items, new SlimefunItem(BOOSTED_CARBONADO, "Boosted Carbonado"));
        bridge.registerBoundItem(items, new SlimefunItem(FRAMED_URANIUM, "Framed Uranium"));
        bridge.registerBoundBlock(items, new SlimefunItem(FIRE_CAKE, "Fire Cake"));
        bridge.registerBoundItem(items, new SlimefunItem(HANDHELD_DIGGER_1, "Basic Handheld Power Digger"));
        bridge.registerBoundItem(items, new SlimefunItem(HANDHELD_DIGGER_2, "Advanced Handheld Power Digger"));
        bridge.registerBoundItem(items, new SlimefunItem(HANDHELD_DIGGER_3, "Carbonado Handheld Power Digger"));
        bridge.registerBoundMachine(items, new SlimefunItem(ADVANCED_SOLAR_GEN, "Advanced Solar Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId carbonado = catalogId(catalog, "carbonado");
        SlimefunItemId uranium = catalogId(catalog, "uranium");
        SlimefunItemId boostedUranium = catalogId(catalog, "boosted_uranium");
        SlimefunItemId tinyUranium = catalogId(catalog, "tiny_uranium");
        SlimefunItemId androidMemory = catalogId(catalog, "android_memory_core");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");
        SlimefunItemId powerCrystal = catalogId(catalog, "power_crystal");
        SlimefunItemId nuclearReactor = catalogId(catalog, "nuclear_reactor");
        SlimefunItemId energyConnector = catalogId(catalog, "energy_connector");
        SlimefunItemId battery = catalogId(catalog, "battery");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId aluminumBronze = catalogId(catalog, "aluminum_bronze_ingot");
        SlimefunItemId explosivePick = catalogId(catalog, "explosive_pickaxe");
        SlimefunItemId blistering3 = catalogId(catalog, "blistering_ingot_3");
        SlimefunItemId solar2 = catalogId(catalog, "solar_generator_2");

        recipes.register(SlimefunRecipe.ofIngredients(
                BOOSTED_CARBONADO,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(carbonado),
                RecipeIngredient.ofSlimefun(carbonado),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(carbonado),
                RecipeIngredient.ofSlimefun(carbonado),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT));

        recipes.register(SlimefunRecipe.ofIngredients(
                FRAMED_URANIUM,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(carbonado),
                RecipeIngredient.ofSlimefun(uranium),
                RecipeIngredient.ofSlimefun(carbonado),
                RecipeIngredient.ofSlimefun(uranium),
                RecipeIngredient.ofSlimefun(boostedUranium),
                RecipeIngredient.ofSlimefun(uranium),
                RecipeIngredient.ofSlimefun(carbonado),
                RecipeIngredient.ofSlimefun(uranium),
                RecipeIngredient.ofSlimefun(carbonado)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FIRE_CAKE,
                RecipeType.MAGIC_WORKBENCH,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(tinyUranium),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:cake"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:flint_and_steel"),
                RecipeIngredient.EMPTY_SLOT));

        recipes.register(SlimefunRecipe.ofIngredients(
                COMMAND_HUB,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(FRAMED_URANIUM),
                RecipeIngredient.ofSlimefun(androidMemory),
                RecipeIngredient.ofSlimefun(BOOSTED_CARBONADO),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(powerCrystal),
                RecipeIngredient.ofSlimefun(nuclearReactor),
                RecipeIngredient.ofSlimefun(BOOSTED_CARBONADO),
                RecipeIngredient.ofSlimefun(energyConnector),
                RecipeIngredient.ofSlimefun(FRAMED_URANIUM)));

        recipes.register(SlimefunRecipe.ofIngredients(
                COMMAND_HUB_ENGINE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(FRAMED_URANIUM),
                RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(FRAMED_URANIUM),
                RecipeIngredient.ofSlimefun(energyConnector),
                RecipeIngredient.ofSlimefun(powerCrystal),
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(FRAMED_URANIUM),
                RecipeIngredient.ofSlimefun(BOOSTED_CARBONADO),
                RecipeIngredient.ofSlimefun(FRAMED_URANIUM)));

        recipes.register(SlimefunRecipe.ofIngredients(
                HANDHELD_DIGGER_1,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(aluminumBronze),
                RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(explosivePick),
                RecipeIngredient.ofSlimefun(powerCrystal),
                RecipeIngredient.ofSlimefun(explosivePick),
                RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(aluminumBronze),
                RecipeIngredient.ofSlimefun(battery)));

        recipes.register(SlimefunRecipe.ofIngredients(
                HANDHELD_DIGGER_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(blistering3),
                RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(HANDHELD_DIGGER_1),
                RecipeIngredient.ofSlimefun(powerCrystal),
                RecipeIngredient.ofSlimefun(HANDHELD_DIGGER_1),
                RecipeIngredient.ofSlimefun(battery),
                RecipeIngredient.ofSlimefun(blistering3),
                RecipeIngredient.ofSlimefun(battery)));

        recipes.register(SlimefunRecipe.ofIngredients(
                HANDHELD_DIGGER_3,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(BOOSTED_CARBONADO),
                RecipeIngredient.ofSlimefun(FRAMED_URANIUM),
                RecipeIngredient.ofSlimefun(BOOSTED_CARBONADO),
                RecipeIngredient.ofSlimefun(HANDHELD_DIGGER_2),
                RecipeIngredient.ofSlimefun(powerCrystal),
                RecipeIngredient.ofSlimefun(HANDHELD_DIGGER_2),
                RecipeIngredient.ofSlimefun(BOOSTED_CARBONADO),
                RecipeIngredient.ofSlimefun(FRAMED_URANIUM),
                RecipeIngredient.ofSlimefun(BOOSTED_CARBONADO)));

        recipes.register(SlimefunRecipe.ofIngredients(
                ADVANCED_SOLAR_GEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(solar2),
                RecipeIngredient.ofSlimefun(solar2),
                RecipeIngredient.ofSlimefun(solar2),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(BOOSTED_CARBONADO),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(powerCrystal),
                RecipeIngredient.EMPTY_SLOT));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(AdvancedTech.MOD_ID, path);
    }
}
