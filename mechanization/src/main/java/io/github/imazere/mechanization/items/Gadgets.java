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

/** Mechanization gadgets/tools/armor — upstream loot_table/gadgets. */
public final class Gadgets {
    public static final SlimefunItemId ACCELERATED_CHAMBER = id("accelerated_chamber");
    public static final SlimefunItemId BLAZING_CHAMBER = id("blazing_chamber");
    public static final SlimefunItemId CHARGING_STATION = id("charging_station");
    public static final SlimefunItemId DRILL = id("drill");
    public static final SlimefunItemId ENERGIZED_HEAT_SINK = id("energized_heat_sink");
    public static final SlimefunItemId ENERGY_SABER_RED = id("energy_saber_red");
    public static final SlimefunItemId EPAC = id("epac");
    public static final SlimefunItemId FRIGID_PUMP = id("frigid_pump");
    public static final SlimefunItemId HOVER_BOOTS = id("hover_boots");
    public static final SlimefunItemId JETPACK = id("jetpack");
    public static final SlimefunItemId LONG_BARREL = id("long_barrel");
    public static final SlimefunItemId MODULAR_BOOTS = id("modular_boots");
    public static final SlimefunItemId MODULAR_CHESTPLATE = id("modular_chestplate");
    public static final SlimefunItemId MODULAR_HELMET = id("modular_helmet");
    public static final SlimefunItemId MODULAR_LEGGINGS = id("modular_leggings");
    public static final SlimefunItemId NIGHT_VISION_GOGGLES = id("night_vision_goggles");
    public static final SlimefunItemId OVERCLOCKED_PUMP = id("overclocked_pump");
    public static final SlimefunItemId PASSIVE_HEAT_SINK = id("passive_heat_sink");
    public static final SlimefunItemId PHASE_BOOTS = id("phase_boots");
    public static final SlimefunItemId PORTABLE_BATTERY = id("portable_battery");
    public static final SlimefunItemId PORTABLE_BATTERY_CHARGED = id("portable_battery_charged");
    public static final SlimefunItemId PRESSURIZED_CHAMBER = id("pressurized_chamber");
    public static final SlimefunItemId RAPID_CHAMBER = id("rapid_chamber");
    public static final SlimefunItemId REBREATHER = id("rebreather");
    public static final SlimefunItemId SONIC_BARREL = id("sonic_barrel");
    public static final SlimefunItemId SPLIT_BARREL = id("split_barrel");
    public static final SlimefunItemId SUPERCHARGED_CHAMBER = id("supercharged_chamber");
    public static final SlimefunItemId TINKER_TABLE = id("tinker_table");

    private Gadgets() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(ACCELERATED_CHAMBER, "Accelerated Chamber"));
        bridge.registerBoundMachine(items, item(BLAZING_CHAMBER, "Blazing Chamber"));
        bridge.registerBoundMachine(items, item(CHARGING_STATION, "Charging Station"));
        bridge.registerBoundItem(items, item(DRILL, "Drill"));
        bridge.registerBoundMachine(items, item(ENERGIZED_HEAT_SINK, "Energized Heat Sink"));
        bridge.registerBoundItem(items, item(ENERGY_SABER_RED, "Energy Saber Red"));
        bridge.registerBoundItem(items, item(EPAC, "EPAC"));
        bridge.registerBoundMachine(items, item(FRIGID_PUMP, "Frigid Pump"));
        bridge.registerBoundItem(items, item(HOVER_BOOTS, "Hover Boots"));
        bridge.registerBoundItem(items, item(JETPACK, "Jetpack"));
        bridge.registerBoundItem(items, item(LONG_BARREL, "Long Barrel"));
        bridge.registerBoundItem(items, item(MODULAR_BOOTS, "Modular Boots"));
        bridge.registerBoundItem(items, item(MODULAR_CHESTPLATE, "Modular Chestplate"));
        bridge.registerBoundItem(items, item(MODULAR_HELMET, "Modular Helmet"));
        bridge.registerBoundItem(items, item(MODULAR_LEGGINGS, "Modular Leggings"));
        bridge.registerBoundItem(items, item(NIGHT_VISION_GOGGLES, "Night Vision Goggles"));
        bridge.registerBoundMachine(items, item(OVERCLOCKED_PUMP, "Overclocked Pump"));
        bridge.registerBoundMachine(items, item(PASSIVE_HEAT_SINK, "Passive Heat Sink"));
        bridge.registerBoundItem(items, item(PHASE_BOOTS, "Phase Boots"));
        bridge.registerBoundItem(items, item(PORTABLE_BATTERY, "Portable Battery"));
        bridge.registerBoundItem(items, item(PORTABLE_BATTERY_CHARGED, "Portable Battery Charged"));
        bridge.registerBoundMachine(items, item(PRESSURIZED_CHAMBER, "Pressurized Chamber"));
        bridge.registerBoundMachine(items, item(RAPID_CHAMBER, "Rapid Chamber"));
        bridge.registerBoundItem(items, item(REBREATHER, "Rebreather"));
        bridge.registerBoundItem(items, item(SONIC_BARREL, "Sonic Barrel"));
        bridge.registerBoundItem(items, item(SPLIT_BARREL, "Split Barrel"));
        bridge.registerBoundMachine(items, item(SUPERCHARGED_CHAMBER, "Supercharged Chamber"));
        bridge.registerBoundMachine(items, item(TINKER_TABLE, "Tinker Table"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ACCELERATED_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(BLAZING_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(CHARGING_STATION, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(DRILL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ENERGIZED_HEAT_SINK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ENERGY_SABER_RED, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(EPAC, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(FRIGID_PUMP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(HOVER_BOOTS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(JETPACK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(LONG_BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(MODULAR_BOOTS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(MODULAR_CHESTPLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(MODULAR_HELMET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(MODULAR_LEGGINGS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(NIGHT_VISION_GOGGLES, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(OVERCLOCKED_PUMP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(PASSIVE_HEAT_SINK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(PHASE_BOOTS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(PORTABLE_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(PORTABLE_BATTERY_CHARGED, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(PRESSURIZED_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(RAPID_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(REBREATHER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(SONIC_BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(SPLIT_BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(SUPERCHARGED_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(TINKER_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
    }

    public static int catalogSize() { return 28; }
    public static List<SlimefunItemId> allIds() { return List.of(
                ACCELERATED_CHAMBER,
                BLAZING_CHAMBER,
                CHARGING_STATION,
                DRILL,
                ENERGIZED_HEAT_SINK,
                ENERGY_SABER_RED,
                EPAC,
                FRIGID_PUMP,
                HOVER_BOOTS,
                JETPACK,
                LONG_BARREL,
                MODULAR_BOOTS,
                MODULAR_CHESTPLATE,
                MODULAR_HELMET,
                MODULAR_LEGGINGS,
                NIGHT_VISION_GOGGLES,
                OVERCLOCKED_PUMP,
                PASSIVE_HEAT_SINK,
                PHASE_BOOTS,
                PORTABLE_BATTERY,
                PORTABLE_BATTERY_CHARGED,
                PRESSURIZED_CHAMBER,
                RAPID_CHAMBER,
                REBREATHER,
                SONIC_BARREL,
                SPLIT_BARREL,
                SUPERCHARGED_CHAMBER,
                TINKER_TABLE
        ); }

    private static SlimefunItemId id(String path) { return new SlimefunItemId(Mechanization.MOD_ID, path); }
    private static SlimefunItem item(SlimefunItemId id, String name) { return new SlimefunItem(id, name); }
}
