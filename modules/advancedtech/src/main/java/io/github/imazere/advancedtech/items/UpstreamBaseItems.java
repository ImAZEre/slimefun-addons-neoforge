package io.github.imazere.advancedtech.items;

import java.util.List;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream AdvancedTech BaseItems from
 * https://github.com/Slimefun-Addon-Community/AdvancedTech BaseItems.java.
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

    private UpstreamBaseItems() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(COMMAND_HUB_ENGINE, "Command Hub Engine"));
        bridge.registerBoundMachine(items, new SlimefunItem(COMMAND_HUB, "Command Hub"));
        bridge.registerBoundItem(items, new SlimefunItem(BOOSTED_CARBONADO, "Boosted Carbonado"));
        bridge.registerBoundItem(items, new SlimefunItem(FRAMED_URANIUM, "Framed Uranium"));
        bridge.registerBoundItem(items, new SlimefunItem(FIRE_CAKE, "Fire Cake"));
        bridge.registerBoundItem(items, new SlimefunItem(HANDHELD_DIGGER_1, "Basic Handheld Power Digger"));
        bridge.registerBoundItem(items, new SlimefunItem(HANDHELD_DIGGER_2, "Advanced Handheld Power Digger"));
        bridge.registerBoundItem(items, new SlimefunItem(HANDHELD_DIGGER_3, "Carbonado Handheld Power Digger"));
        bridge.registerBoundMachine(items, new SlimefunItem(ADVANCED_SOLAR_GEN, "Advanced Solar Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId reinforced = catalogId(catalog, "reinforced_alloy_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");

        recipes.register(new SlimefunRecipe(COMMAND_HUB_ENGINE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor, largeCap)));
        recipes.register(new SlimefunRecipe(COMMAND_HUB, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COMMAND_HUB_ENGINE, reinforced)));
        recipes.register(new SlimefunRecipe(BOOSTED_CARBONADO, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(reinforced)));
        recipes.register(new SlimefunRecipe(FRAMED_URANIUM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BOOSTED_CARBONADO)));
        recipes.register(new SlimefunRecipe(FIRE_CAKE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FRAMED_URANIUM)));
        recipes.register(new SlimefunRecipe(HANDHELD_DIGGER_1, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor, reinforced)));
        recipes.register(new SlimefunRecipe(HANDHELD_DIGGER_2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(HANDHELD_DIGGER_1, BOOSTED_CARBONADO)));
        recipes.register(new SlimefunRecipe(HANDHELD_DIGGER_3, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(HANDHELD_DIGGER_2, FRAMED_URANIUM)));
        recipes.register(new SlimefunRecipe(ADVANCED_SOLAR_GEN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COMMAND_HUB, largeCap)));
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
