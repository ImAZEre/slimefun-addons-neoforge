package io.github.imazere.galactifun.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Galactifun workshop + planet materials (deepen catalog toward upstream {@code BaseMats}).
 */
public final class Materials {
    public static final SlimefunItemId ALUMINUM_COMPOSITE = id("aluminum_composite");
    public static final SlimefunItemId ALUMINUM_COMPOSITE_SHEET = id("aluminum_composite_sheet");
    public static final SlimefunItemId HEAVY_DUTY_SHEET = id("heavy_duty_sheet");
    public static final SlimefunItemId REDSTONE_CIRCUIT = id("redstone_circuit");
    public static final SlimefunItemId DIAMOND_CIRCUIT = id("diamond_circuit");
    public static final SlimefunItemId REINFORCED_CHANNEL = id("reinforced_channel");
    public static final SlimefunItemId NOZZLE = id("nozzle");
    public static final SlimefunItemId FUEL_TANK = id("fuel_tank");
    public static final SlimefunItemId NOSE_CONE = id("nose_cone");
    public static final SlimefunItemId OXYGEN_CANISTER = id("oxygen_canister");

    public static final SlimefunItemId SPACE_GRADE_PLATE = id("space_grade_plate");
    public static final SlimefunItemId ULTRA_DUTY_SHEET = id("ultra_duty_sheet");
    public static final SlimefunItemId GOLD_FOIL = id("gold_foil");
    public static final SlimefunItemId FAN_BLADE = id("fan_blade");
    public static final SlimefunItemId AIR_FILTER = id("air_filter");
    public static final SlimefunItemId OXYGEN_REGENERATOR = id("oxygen_regenerator");
    public static final SlimefunItemId SPARK_PLUG = id("spark_plug");
    public static final SlimefunItemId SPARK_PLUG_2 = id("spark_plug_2");
    public static final SlimefunItemId TUNGSTEN_INGOT = id("tungsten_ingot");
    public static final SlimefunItemId TUNGSTEN_CARBIDE = id("tungsten_carbide");
    public static final SlimefunItemId LAPIS_CIRCUIT = id("lapis_circuit");
    public static final SlimefunItemId GLOWSTONE_CIRCUIT = id("glowstone_circuit");
    public static final SlimefunItemId ADVANCED_PROCESSING_UNIT = id("advanced_processing_unit");
    public static final SlimefunItemId LIFE_SUPPORT_MODULE = id("life_support_module");
    public static final SlimefunItemId FUEL_TANK_2 = id("fuel_tank_2");
    public static final SlimefunItemId ROCKET_ENGINE = id("rocket_engine");
    public static final SlimefunItemId ROCKET_ENGINE_2 = id("rocket_engine_2");
    public static final SlimefunItemId ROCKET_ENGINE_3 = id("rocket_engine_3");
    public static final SlimefunItemId ION_ENGINE = id("ion_engine");
    public static final SlimefunItemId DIAMOND_ANVIL_CELL = id("diamond_anvil_cell");
    public static final SlimefunItemId FUSION_PELLET = id("fusion_pellet");
    public static final SlimefunItemId LASERITE = id("laserite");
    public static final SlimefunItemId LASERITE_DUST = id("laserite_dust");
    public static final SlimefunItemId LASERITE_ORE = id("laserite_ore");

    public static final SlimefunItemId MOON_DUST = id("moon_dust");
    public static final SlimefunItemId MOON_ROCK = id("moon_rock");
    public static final SlimefunItemId MARS_DUST = id("mars_dust");
    public static final SlimefunItemId MARS_ROCK = id("mars_rock");
    public static final SlimefunItemId DRY_ICE = id("dry_ice");
    public static final SlimefunItemId METHANE_ICE = id("methane_ice");
    public static final SlimefunItemId SULFUR_BLOCK = id("sulfur_block");
    public static final SlimefunItemId VENTSTONE = id("ventstone");
    public static final SlimefunItemId MUNPOWDER = id("munpowder");
    public static final SlimefunItemId FALLEN_METEOR = id("fallen_meteor");
    public static final SlimefunItemId MOON_CHEESE = id("moon_cheese");
    public static final SlimefunItemId ENDER_BLOCK = id("ender_block");
    public static final SlimefunItemId LUNAR_GLASS = id("lunar_glass");
    public static final SlimefunItemId VOLCANIC_INGOT = id("volcanic_ingot");
    public static final SlimefunItemId BLISTERING_VOLCANIC_INGOT = id("blistering_volcanic_ingot");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, ALUMINUM_COMPOSITE, "Aluminum Composite");
        registerItem(bridge, items, ALUMINUM_COMPOSITE_SHEET, "Aluminum Composite Sheet");
        registerItem(bridge, items, HEAVY_DUTY_SHEET, "Heavy Duty Sheet");
        registerItem(bridge, items, REDSTONE_CIRCUIT, "Redstone Circuit");
        registerItem(bridge, items, DIAMOND_CIRCUIT, "Diamond Circuit");
        registerItem(bridge, items, REINFORCED_CHANNEL, "Reinforced Channel");
        registerItem(bridge, items, NOZZLE, "Nozzle");
        registerItem(bridge, items, FUEL_TANK, "Fuel Tank");
        registerItem(bridge, items, NOSE_CONE, "Nose Cone");
        registerItem(bridge, items, OXYGEN_CANISTER, "Oxygen Canister");
        registerItem(bridge, items, SPACE_GRADE_PLATE, "Space Grade Plate");
        registerItem(bridge, items, ULTRA_DUTY_SHEET, "Ultra Duty Sheet");
        registerItem(bridge, items, GOLD_FOIL, "Gold Foil");
        registerItem(bridge, items, FAN_BLADE, "Fan Blade");
        registerItem(bridge, items, AIR_FILTER, "Air Filter");
        registerItem(bridge, items, OXYGEN_REGENERATOR, "Oxygen Regenerator");
        registerItem(bridge, items, SPARK_PLUG, "Spark Plug");
        registerItem(bridge, items, SPARK_PLUG_2, "Spark Plug Mk 2");
        registerItem(bridge, items, TUNGSTEN_INGOT, "Tungsten Ingot");
        registerItem(bridge, items, TUNGSTEN_CARBIDE, "Tungsten Carbide");
        registerItem(bridge, items, LAPIS_CIRCUIT, "Lapis Circuit");
        registerItem(bridge, items, GLOWSTONE_CIRCUIT, "Glowstone Circuit");
        registerItem(bridge, items, ADVANCED_PROCESSING_UNIT, "Advanced Processing Unit");
        registerItem(bridge, items, LIFE_SUPPORT_MODULE, "Life Support Module");
        registerItem(bridge, items, FUEL_TANK_2, "Fuel Tank Mk 2");
        registerItem(bridge, items, ROCKET_ENGINE, "Rocket Engine");
        registerItem(bridge, items, ROCKET_ENGINE_2, "Rocket Engine Mk 2");
        registerItem(bridge, items, ROCKET_ENGINE_3, "Rocket Engine Mk 3");
        registerItem(bridge, items, ION_ENGINE, "Ion Engine");
        registerItem(bridge, items, DIAMOND_ANVIL_CELL, "Diamond Anvil Cell");
        registerItem(bridge, items, FUSION_PELLET, "Fusion Pellet");
        registerItem(bridge, items, LASERITE, "Laserite");
        registerItem(bridge, items, LASERITE_DUST, "Laserite Dust");
        registerItem(bridge, items, LASERITE_ORE, "Laserite Ore");
        registerItem(bridge, items, MOON_DUST, "Moon Dust");
        registerItem(bridge, items, MOON_ROCK, "Moon Rock");
        registerItem(bridge, items, MARS_DUST, "Mars Dust");
        registerItem(bridge, items, MARS_ROCK, "Mars Rock");
        registerItem(bridge, items, DRY_ICE, "Dry Ice");
        registerItem(bridge, items, METHANE_ICE, "Methane Ice");
        registerItem(bridge, items, SULFUR_BLOCK, "Sulfur Block");
        registerItem(bridge, items, VENTSTONE, "Ventstone");
        registerItem(bridge, items, MUNPOWDER, "Munpowder");
        registerItem(bridge, items, FALLEN_METEOR, "Fallen Meteor");
        registerItem(bridge, items, MOON_CHEESE, "Moon Cheese");
        registerItem(bridge, items, ENDER_BLOCK, "Ender Block");
        registerItem(bridge, items, LUNAR_GLASS, "Lunar Glass");
        registerItem(bridge, items, VOLCANIC_INGOT, "Volcanic Ingot");
        registerItem(bridge, items, BLISTERING_VOLCANIC_INGOT, "Blistering Volcanic Ingot");
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                ALUMINUM_COMPOSITE, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                ALUMINUM_COMPOSITE_SHEET,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                nineOf(ALUMINUM_COMPOSITE)));
        recipes.register(new SlimefunRecipe(
                HEAVY_DUTY_SHEET,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                nineOf(ALUMINUM_COMPOSITE_SHEET)));
        recipes.register(new SlimefunRecipe(
                REDSTONE_CIRCUIT, Machines.CIRCUIT_PRESS_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                DIAMOND_CIRCUIT, Machines.CIRCUIT_PRESS_TYPE, List.of(REDSTONE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                LAPIS_CIRCUIT, Machines.CIRCUIT_PRESS_TYPE, List.of(REDSTONE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                GLOWSTONE_CIRCUIT, Machines.CIRCUIT_PRESS_TYPE, List.of(LAPIS_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                REINFORCED_CHANNEL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(HEAVY_DUTY_SHEET, HEAVY_DUTY_SHEET)));
        recipes.register(new SlimefunRecipe(
                NOZZLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(
                FUEL_TANK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(HEAVY_DUTY_SHEET, REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(
                NOSE_CONE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(HEAVY_DUTY_SHEET, DIAMOND_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                OXYGEN_CANISTER, Machines.OXYGEN_COLLECTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                SPACE_GRADE_PLATE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(HEAVY_DUTY_SHEET, TUNGSTEN_CARBIDE)));
        recipes.register(new SlimefunRecipe(
                ULTRA_DUTY_SHEET,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                fourOf(SPACE_GRADE_PLATE)));
        recipes.register(new SlimefunRecipe(
                GOLD_FOIL, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                FAN_BLADE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(
                AIR_FILTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GOLD_FOIL)));
        recipes.register(new SlimefunRecipe(
                OXYGEN_REGENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(REINFORCED_CHANNEL, AIR_FILTER, NOZZLE)));
        recipes.register(new SlimefunRecipe(
                SPARK_PLUG, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MUNPOWDER, NOZZLE)));
        recipes.register(new SlimefunRecipe(
                SPARK_PLUG_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(SPARK_PLUG, TUNGSTEN_INGOT)));
        recipes.register(new SlimefunRecipe(
                TUNGSTEN_INGOT, RecipeType.SMELTERY, List.of(FALLEN_METEOR)));
        recipes.register(new SlimefunRecipe(
                TUNGSTEN_CARBIDE, RecipeType.SMELTERY, List.of(TUNGSTEN_INGOT)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_PROCESSING_UNIT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(REDSTONE_CIRCUIT, GLOWSTONE_CIRCUIT, DIAMOND_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                LIFE_SUPPORT_MODULE,
                Machines.ASSEMBLY_TABLE_TYPE,
                List.of(ADVANCED_PROCESSING_UNIT, OXYGEN_REGENERATOR)));
        recipes.register(new SlimefunRecipe(
                FUEL_TANK_2, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(ULTRA_DUTY_SHEET)));
        recipes.register(new SlimefunRecipe(
                ROCKET_ENGINE, Machines.ASSEMBLY_TABLE_TYPE, List.of(DIAMOND_CIRCUIT, NOZZLE)));
        recipes.register(new SlimefunRecipe(
                ROCKET_ENGINE_2, Machines.ASSEMBLY_TABLE_TYPE, List.of(ROCKET_ENGINE, SPARK_PLUG)));
        recipes.register(new SlimefunRecipe(
                ROCKET_ENGINE_3,
                Machines.ASSEMBLY_TABLE_TYPE,
                List.of(ROCKET_ENGINE_2, SPARK_PLUG_2, SPACE_GRADE_PLATE)));
        recipes.register(new SlimefunRecipe(
                ION_ENGINE,
                Machines.ASSEMBLY_TABLE_TYPE,
                List.of(ROCKET_ENGINE_3, BLISTERING_VOLCANIC_INGOT, SPACE_GRADE_PLATE)));
        recipes.register(new SlimefunRecipe(
                DIAMOND_ANVIL_CELL, Machines.ASSEMBLY_TABLE_TYPE, List.of(TUNGSTEN_CARBIDE)));
        recipes.register(new SlimefunRecipe(
                FUSION_PELLET,
                Machines.DIAMOND_ANVIL_TYPE,
                List.of(BLISTERING_VOLCANIC_INGOT, MOON_DUST)));
        recipes.register(new SlimefunRecipe(
                LASERITE_ORE, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                LASERITE_DUST, RecipeType.ORE_CRUSHER, List.of(LASERITE_ORE)));
        recipes.register(new SlimefunRecipe(
                LASERITE, Machines.DIAMOND_ANVIL_TYPE, List.of(LASERITE_DUST)));
        recipes.register(new SlimefunRecipe(
                MOON_DUST, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MOON_ROCK, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MARS_DUST, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MARS_ROCK, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                DRY_ICE, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                METHANE_ICE, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                SULFUR_BLOCK, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                VENTSTONE, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MUNPOWDER, Machines.ALIEN_DROP_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                FALLEN_METEOR, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MOON_CHEESE, Machines.WORLD_GEN_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                ENDER_BLOCK, Machines.DIAMOND_ANVIL_TYPE, List.of(BLISTERING_VOLCANIC_INGOT)));
        recipes.register(new SlimefunRecipe(
                LUNAR_GLASS, RecipeType.SMELTERY, List.of(MOON_DUST)));
        recipes.register(new SlimefunRecipe(
                VOLCANIC_INGOT, RecipeType.SMELTERY, List.of(VENTSTONE)));
        recipes.register(new SlimefunRecipe(
                BLISTERING_VOLCANIC_INGOT,
                Machines.DIAMOND_ANVIL_TYPE,
                List.of(VOLCANIC_INGOT)));
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }

    private static List<SlimefunItemId> nineOf(SlimefunItemId mat) {
        return List.of(mat, mat, mat, mat, mat, mat, mat, mat, mat);
    }

    private static List<SlimefunItemId> fourOf(SlimefunItemId mat) {
        return List.of(mat, mat, mat, mat);
    }
}