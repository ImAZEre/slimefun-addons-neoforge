package io.github.imazere.dynatech.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice DynaTech generators and growth chamber (placeable blocks).
 *
 * <p>World tick / energy / waterlogging behaviour is not wired yet.
 */
public final class Machines {
    public static final SlimefunItemId WATER_MILL = id("water_mill");
    public static final SlimefunItemId WIND_MILL = id("wind_mill");
    public static final SlimefunItemId GROWTH_CHAMBER = id("growth_chamber");

    private Machines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(WATER_MILL, "Water Mill"));
        bridge.registerBoundBlock(items, item(WIND_MILL, "Wind Mill"));
        bridge.registerBoundBlock(items, item(GROWTH_CHAMBER, "Growth Chamber"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                WATER_MILL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.STAINLESS_STEEL_ROTOR)));
        recipes.register(new SlimefunRecipe(
                WIND_MILL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.STAINLESS_STEEL_ROTOR)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE)));

        // Logical generator stub (energy production TODO)
        recipes.register(new SlimefunRecipe(
                WATER_MILL, RecipeType.MACHINE, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(DynaTech.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
