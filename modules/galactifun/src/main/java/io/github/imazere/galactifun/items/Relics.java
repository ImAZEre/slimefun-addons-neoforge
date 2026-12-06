package io.github.imazere.galactifun.items;

import java.util.Collections;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Worldgen relics registered upstream (BROKEN_SOLAR_PANEL_RELIC, FALLEN_SATELLITE_RELIC).
 *
 * <p>ENGINE_RELIC, REACTOR_RELIC, and COMPUTER_RELIC are defined but never registered upstream —
 * intentional skip (no invent).
 */
public final class Relics {
    public static final int ITEM_COUNT = 2;

    public static final SlimefunItemId BROKEN_SOLAR_PANEL_RELIC = id("broken_solar_panel_relic");
    public static final SlimefunItemId FALLEN_SATELLITE_RELIC = id("fallen_satellite_relic");

    private Relics() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerBlock(bridge, items, BROKEN_SOLAR_PANEL_RELIC, "Relic: Broken Solar Panel");
        registerBlock(bridge, items, FALLEN_SATELLITE_RELIC, "Relic: Fallen Satellite");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        recipes.register(new SlimefunRecipe(
                BROKEN_SOLAR_PANEL_RELIC, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                FALLEN_SATELLITE_RELIC, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        require(catalog, "silicon");
        require(catalog, "solar_panel");
        require(catalog, "basic_circuit_board");
    }

    private static void require(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id));
    }

    private static void registerBlock(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundMachine(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }
}
