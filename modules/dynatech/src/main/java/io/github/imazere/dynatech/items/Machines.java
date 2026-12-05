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
 * DynaTech generators and machines (first slice + deepen).
 *
 * <p>Logical tick / energy behaviours live in {@code machines/}; world BlockEntity wiring is still
 * TODO.
 */
public final class Machines {
    public static final SlimefunItemId WATER_MILL = id("water_mill");
    public static final SlimefunItemId WIND_MILL = id("wind_mill");
    public static final SlimefunItemId HYDRO_TURBINE = id("hydro_turbine");
    public static final SlimefunItemId CULINARY_GENERATOR = id("culinary_generator");
    public static final SlimefunItemId GROWTH_CHAMBER = id("growth_chamber");
    public static final SlimefunItemId GROWTH_CHAMBER_MK2 = id("growth_chamber_mk2");
    public static final SlimefunItemId MATERIAL_HIVE = id("material_hive");

    private Machines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(WATER_MILL, "Water Mill"));
        bridge.registerBoundBlock(items, item(WIND_MILL, "Wind Mill"));
        bridge.registerBoundBlock(items, item(HYDRO_TURBINE, "Hydro Turbine"));
        bridge.registerBoundBlock(items, item(CULINARY_GENERATOR, "Culinary Generator"));
        bridge.registerBoundBlock(items, item(GROWTH_CHAMBER, "Growth Chamber"));
        bridge.registerBoundBlock(items, item(GROWTH_CHAMBER_MK2, "Growth Chamber MK2"));
        bridge.registerBoundBlock(items, item(MATERIAL_HIVE, "Material Hive"));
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
                HYDRO_TURBINE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.DIAMOND_MACHINE_CORE,
                        Materials.STAINLESS_STEEL_ROTOR,
                        Materials.ENERGY_REGULATORY_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                CULINARY_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.ENERGY_REGULATORY_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER_MK2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, GROWTH_CHAMBER)));
        recipes.register(new SlimefunRecipe(
                MATERIAL_HIVE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ENCHANTED_MACHINE_CORE, Materials.BEE)));

        // Logical generator stubs (energy production via MachineBehaviors)
        recipes.register(new SlimefunRecipe(
                WATER_MILL, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                WIND_MILL, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                HYDRO_TURBINE, RecipeType.MACHINE, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(DynaTech.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
