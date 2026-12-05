package io.github.imazere.mechanization.items;

import java.util.List;

import io.github.imazere.mechanization.Mechanization;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Mechanization nuclear catalog — upstream loot_table/nuclear. */
public final class Nuclear {
    public static final SlimefunItemId ALCHEMY_CHAMBER = id("alchemy_chamber");
    public static final SlimefunItemId CENTRIFUGE = id("centrifuge");
    public static final SlimefunItemId CONTROL_ROD = id("control_rod");
    public static final SlimefunItemId FUEL_ROD = id("fuel_rod");
    public static final SlimefunItemId HEAT_EXCHANGER = id("heat_exchanger");
    public static final SlimefunItemId HEAVY_WATER_REACTOR_CELL = id("heavy_water_reactor_cell");
    public static final SlimefunItemId PLUTONIUM_FUEL_ROD = id("plutonium_fuel_rod");
    public static final SlimefunItemId REACTOR_CELL = id("reactor_cell");
    public static final SlimefunItemId REACTOR_CORE = id("reactor_core");
    public static final SlimefunItemId SPENT_FUEL_ROD = id("spent_fuel_rod");
    public static final SlimefunItemId STEAM_CONDENSER = id("steam_condenser");
    public static final SlimefunItemId URANIUM_FUEL_ROD = id("uranium_fuel_rod");
    public static final SlimefunItemId WATER_REACTOR_CELL = id("water_reactor_cell");

    private Nuclear() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(ALCHEMY_CHAMBER, "Alchemy Chamber"));
        bridge.registerBoundMachine(items, item(CENTRIFUGE, "Centrifuge"));
        bridge.registerBoundItem(items, item(CONTROL_ROD, "Control Rod"));
        bridge.registerBoundItem(items, item(FUEL_ROD, "Fuel Rod"));
        bridge.registerBoundMachine(items, item(HEAT_EXCHANGER, "Heat Exchanger"));
        bridge.registerBoundMachine(items, item(HEAVY_WATER_REACTOR_CELL, "Heavy Water Reactor Cell"));
        bridge.registerBoundItem(items, item(PLUTONIUM_FUEL_ROD, "Plutonium Fuel Rod"));
        bridge.registerBoundMachine(items, item(REACTOR_CELL, "Reactor Cell"));
        bridge.registerBoundMachine(items, item(REACTOR_CORE, "Reactor Core"));
        bridge.registerBoundItem(items, item(SPENT_FUEL_ROD, "Spent Fuel Rod"));
        bridge.registerBoundMachine(items, item(STEAM_CONDENSER, "Steam Condenser"));
        bridge.registerBoundItem(items, item(URANIUM_FUEL_ROD, "Uranium Fuel Rod"));
        bridge.registerBoundMachine(items, item(WATER_REACTOR_CELL, "Water Reactor Cell"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ALCHEMY_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(CENTRIFUGE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(CONTROL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(FUEL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(HEAT_EXCHANGER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(HEAVY_WATER_REACTOR_CELL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_FUEL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(REACTOR_CELL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(REACTOR_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(SPENT_FUEL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(STEAM_CONDENSER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_FUEL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
        recipes.register(new SlimefunRecipe(WATER_REACTOR_CELL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER3_MACHINE_FRAME, Materials.URANIUM_INGOT)));
    }

    public static int catalogSize() { return 13; }
    public static List<SlimefunItemId> allIds() { return List.of(
                ALCHEMY_CHAMBER,
                CENTRIFUGE,
                CONTROL_ROD,
                FUEL_ROD,
                HEAT_EXCHANGER,
                HEAVY_WATER_REACTOR_CELL,
                PLUTONIUM_FUEL_ROD,
                REACTOR_CELL,
                REACTOR_CORE,
                SPENT_FUEL_ROD,
                STEAM_CONDENSER,
                URANIUM_FUEL_ROD,
                WATER_REACTOR_CELL
        ); }

    private static SlimefunItemId id(String path) { return new SlimefunItemId(Mechanization.MOD_ID, path); }
    private static SlimefunItem item(SlimefunItemId id, String name) { return new SlimefunItem(id, name); }
}
