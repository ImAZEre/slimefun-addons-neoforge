package io.github.imazere.fnamplifications.items;

import java.util.List;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream FN-FAL Amplifications materials + scrap recycler / assembly station subset from
 * https://github.com/FN-FAL113/FN-FAL-s-Amplifications
 */
public final class UpstreamFnMaterials {
    public static final int ITEM_COUNT = 16;

    public static final SlimefunItemId FN_METAL_SCRAPS = id("fn_metal_scraps");
    public static final SlimefunItemId FN_MACHINERY_MACHINE_PART = id("fn_machinery_machine_part");
    public static final SlimefunItemId FN_MACHINERY_MACHINE_PART_SCRAP = id("fn_machinery_machine_part_scrap");
    public static final SlimefunItemId FN_MACHINERY_COMPONENT_PART = id("fn_machinery_component_part");
    public static final SlimefunItemId FN_MACHINERY_MOTOR_SWITCH = id("fn_machinery_motor_switch");
    public static final SlimefunItemId FN_MACHINERY_POWER_COMPONENT = id("fn_machinery_power_component");
    public static final SlimefunItemId FN_MACHINERY_GEAR_PART = id("fn_machinery_gear_part");
    public static final SlimefunItemId FN_MACHINERY_BASIC_MACHINE_BLOCK = id("fn_machinery_basic_machine_block");
    public static final SlimefunItemId FN_MACHINERY_HIGHTECH_MACHINE_BLOCK = id("fn_machinery_hightech_machine_block");
    public static final SlimefunItemId FN_MACHINERY_REINFORCED_CASING = id("fn_machinery_reinforced_casing");
    public static final SlimefunItemId FN_MACHINERY_ALUMINUM_PLATING = id("fn_machinery_aluminum_plating");
    public static final SlimefunItemId FN_MACHINERY_GOLD_PLATING = id("fn_machinery_gold_plating");
    public static final SlimefunItemId FN_SCRAP_RECYCLER = id("fn_scrap_recycler");
    public static final SlimefunItemId FN_ASSEMBLY_STATION = id("fn_assembly_station");
    public static final SlimefunItemId FN_FAL_GENERATOR_TIER1 = id("fn_fal_generator_tier1");
    public static final SlimefunItemId FN_FAL_GENERATOR_TIER2 = id("fn_fal_generator_tier2");

    private UpstreamFnMaterials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(FN_METAL_SCRAPS, "FN Metal Scraps"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_MACHINE_PART, "FN Machine Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_MACHINE_PART_SCRAP, "FN Machine Part Scrap"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_COMPONENT_PART, "FN Component Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_MOTOR_SWITCH, "FN Motor Switch"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_POWER_COMPONENT, "FN Power Component"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_GEAR_PART, "FN Gear Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_BASIC_MACHINE_BLOCK, "FN Basic Machine Block"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_HIGHTECH_MACHINE_BLOCK, "FN High-Tech Machine Block"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_REINFORCED_CASING, "FN Reinforced Casing"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_ALUMINUM_PLATING, "FN Aluminum Plating"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_GOLD_PLATING, "FN Gold Plating"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_SCRAP_RECYCLER, "FN Scrap Recycler"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_ASSEMBLY_STATION, "FN Assembly Station"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_GENERATOR_TIER1, "FN Generator Tier I"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_GENERATOR_TIER2, "FN Generator Tier II"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId aluminum = catalogId(catalog, "aluminum_ingot");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId steel = catalogId(catalog, "steel_ingot");
        SlimefunItemId goldDust = catalogId(catalog, "gold_dust");

        recipes.register(new SlimefunRecipe(FN_METAL_SCRAPS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(steel)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_MACHINE_PART_SCRAP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_METAL_SCRAPS)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_MACHINE_PART, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_MACHINE_PART_SCRAP, motor)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_COMPONENT_PART, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_MACHINE_PART)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_MOTOR_SWITCH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_POWER_COMPONENT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_COMPONENT_PART)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_GEAR_PART, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_MACHINE_PART, steel)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_ALUMINUM_PLATING, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(aluminum)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_GOLD_PLATING, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(goldDust)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_BASIC_MACHINE_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_MACHINE_PART, FN_MACHINERY_ALUMINUM_PLATING)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_REINFORCED_CASING, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_BASIC_MACHINE_BLOCK, steel)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_HIGHTECH_MACHINE_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_REINFORCED_CASING, FN_MACHINERY_POWER_COMPONENT)));
        recipes.register(new SlimefunRecipe(FN_SCRAP_RECYCLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_BASIC_MACHINE_BLOCK, motor)));
        recipes.register(new SlimefunRecipe(FN_ASSEMBLY_STATION, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_HIGHTECH_MACHINE_BLOCK, motor)));
        recipes.register(new SlimefunRecipe(FN_FAL_GENERATOR_TIER1, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_MACHINERY_BASIC_MACHINE_BLOCK, motor)));
        recipes.register(new SlimefunRecipe(FN_FAL_GENERATOR_TIER2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_FAL_GENERATOR_TIER1, FN_MACHINERY_POWER_COMPONENT)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FNAmplifications.MOD_ID, path);
    }
}
