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
 * Full DynaTech generators and machines catalog (placeable blocks).
 *
 * <p>Deepen IDs kept for {@code hydro_turbine}, {@code growth_chamber_mk2}. Wireless / waterlogging / bee-hive world APIs are TODO.
 */
public final class Machines {
    public static final SlimefunItemId WATER_MILL = id("water_mill");
    public static final SlimefunItemId WIND_MILL = id("wind_mill");
    public static final SlimefunItemId HYDRO_TURBINE = id("hydro_turbine");
    public static final SlimefunItemId WIND_MILL_2 = id("wind_mill_2");
    public static final SlimefunItemId EGG_MILL = id("egg_mill");
    public static final SlimefunItemId EGG_MILL_2 = id("egg_mill_2");
    public static final SlimefunItemId CHIPPING_GENERATOR = id("durability_generator");
    public static final SlimefunItemId CULINARY_GENERATOR = id("food_generator");
    public static final SlimefunItemId STARDUST_REACTOR = id("stardust_generator");
    public static final SlimefunItemId GROWTH_CHAMBER = id("growth_chamber");
    public static final SlimefunItemId GROWTH_CHAMBER_OCEAN = id("ocean_growth_chamber");
    public static final SlimefunItemId GROWTH_CHAMBER_NETHER = id("nether_growth_chamber");
    public static final SlimefunItemId GROWTH_CHAMBER_END = id("end_growth_chamber");
    public static final SlimefunItemId GROWTH_CHAMBER_MK2 = id("growth_chamber_mk2");
    public static final SlimefunItemId GROWTH_CHAMBER_MK2_OCEAN = id("ocean_growth_chamber_mark_2");
    public static final SlimefunItemId GROWTH_CHAMBER_MK2_NETHER = id("nether_growth_chamber_mark_2");
    public static final SlimefunItemId GROWTH_CHAMBER_MK2_END = id("end_growth_chamber_mark_2");
    public static final SlimefunItemId MATERIAL_HIVE = id("material_hive");
    public static final SlimefunItemId COAL_COKE_OVEN = id("coal_coke_oven");
    public static final SlimefunItemId AUTO_KITCHEN = id("auto_kitchen");
    public static final SlimefunItemId KITCHEN_AUTO_CRAFTER = id("kitchen_auto_crafter");
    public static final SlimefunItemId ANTIGRAVITY_BUBBLE = id("antigravity_bubble");
    public static final SlimefunItemId WEATHER_CONTROLLER = id("weather_controller");
    public static final SlimefunItemId POTION_SPRINKLER = id("potion_sprinkler");
    public static final SlimefunItemId BARBED_WIRE = id("barbed_wire");
    public static final SlimefunItemId SEED_PLUCKER = id("seed_plucker");
    public static final SlimefunItemId BANDAID_MANAGER = id("bandaid_manager");
    public static final SlimefunItemId ORECHID = id("orechid");
    public static final SlimefunItemId EXTERNAL_HEATER = id("external_heater");
    public static final SlimefunItemId PETAL_APOTHECARY = id("petal_apothecary");
    public static final SlimefunItemId WIRELESS_CHARGER = id("wireless_charger");
    public static final SlimefunItemId WIRELESS_ENERGY_POINT = id("wireless_energy_point");
    public static final SlimefunItemId WIRELESS_ENERGY_BANK = id("wireless_energy_bank");
    public static final SlimefunItemId TESSERACT = id("tesseract");
    public static final SlimefunItemId WIRELESS_ITEM_INPUT = id("wireless_item_input");
    public static final SlimefunItemId WIRELESS_ITEM_OUTPUT = id("wireless_item_output");

    private Machines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(WATER_MILL, "Water Mill"));
        bridge.registerBoundMachine(items, item(WIND_MILL, "Wind Mill"));
        bridge.registerBoundMachine(items, item(HYDRO_TURBINE, "Hydro Turbine"));
        bridge.registerBoundMachine(items, item(WIND_MILL_2, "Wind Turbine"));
        bridge.registerBoundMachine(items, item(EGG_MILL, "Dragon Egg Mill"));
        bridge.registerBoundMachine(items, item(EGG_MILL_2, "Dragon Egg Turbine"));
        bridge.registerBoundMachine(items, item(CHIPPING_GENERATOR, "Chipping Generator"));
        bridge.registerBoundMachine(items, item(CULINARY_GENERATOR, "Culinary Generator"));
        bridge.registerBoundMachine(items, item(STARDUST_REACTOR, "Stardust Reactor"));
        bridge.registerBoundMachine(items, item(GROWTH_CHAMBER, "Growth Chamber"));
        bridge.registerBoundMachine(items, item(GROWTH_CHAMBER_OCEAN, "Ocean Growth Chamber"));
        bridge.registerBoundMachine(items, item(GROWTH_CHAMBER_NETHER, "Nether Growth Chamber"));
        bridge.registerBoundMachine(items, item(GROWTH_CHAMBER_END, "End Growth Chamber"));
        bridge.registerBoundMachine(items, item(GROWTH_CHAMBER_MK2, "Growth Chamber MK2"));
        bridge.registerBoundMachine(items, item(GROWTH_CHAMBER_MK2_OCEAN, "Ocean Growth Chamber MK2"));
        bridge.registerBoundMachine(items, item(GROWTH_CHAMBER_MK2_NETHER, "Nether Growth Chamber MK2"));
        bridge.registerBoundMachine(items, item(GROWTH_CHAMBER_MK2_END, "End Growth Chamber MK2"));
        bridge.registerBoundMachine(items, item(MATERIAL_HIVE, "Material Hive"));
        bridge.registerBoundMachine(items, item(COAL_COKE_OVEN, "Coke Oven Controller"));
        bridge.registerBoundMachine(items, item(AUTO_KITCHEN, "Auto Kitchen"));
        bridge.registerBoundMachine(items, item(KITCHEN_AUTO_CRAFTER, "Kitchen Auto Crafter"));
        bridge.registerBoundMachine(items, item(ANTIGRAVITY_BUBBLE, "Antigravity Bubble"));
        bridge.registerBoundMachine(items, item(WEATHER_CONTROLLER, "Weather Controller"));
        bridge.registerBoundMachine(items, item(POTION_SPRINKLER, "Potion Sprinkler"));
        bridge.registerBoundMachine(items, item(BARBED_WIRE, "Barbed Wire"));
        bridge.registerBoundMachine(items, item(SEED_PLUCKER, "Seed Plucker"));
        bridge.registerBoundMachine(items, item(BANDAID_MANAGER, "Item Band Manager"));
        bridge.registerBoundMachine(items, item(ORECHID, "Orechid"));
        bridge.registerBoundMachine(items, item(EXTERNAL_HEATER, "External Heater"));
        bridge.registerBoundMachine(items, item(PETAL_APOTHECARY, "Petal Apothecary"));
        bridge.registerBoundMachine(items, item(WIRELESS_CHARGER, "Wireless Charger"));
        bridge.registerBoundMachine(items, item(WIRELESS_ENERGY_POINT, "Wireless Energy Point"));
        bridge.registerBoundMachine(items, item(WIRELESS_ENERGY_BANK, "Wireless Energy Bank"));
        bridge.registerBoundMachine(items, item(TESSERACT, "Tesseract"));
        bridge.registerBoundMachine(items, item(WIRELESS_ITEM_INPUT, "Wireless Item Input"));
        bridge.registerBoundMachine(items, item(WIRELESS_ITEM_OUTPUT, "Wireless Item Output"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                WATER_MILL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.STAINLESS_STEEL_ROTOR)));
        // Upstream WATER_MILL_REPAIR / WATER_MILL_2_REPAIR (degraded → restored mill).
        recipes.register(new SlimefunRecipe(
                WATER_MILL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.STAINLESS_STEEL_INGOT,
                        Materials.DEGRADED_WATER_MILL,
                        Materials.STAINLESS_STEEL_ROTOR)));
        recipes.register(new SlimefunRecipe(
                WIND_MILL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.STAINLESS_STEEL_ROTOR)));
        recipes.register(new SlimefunRecipe(
                WIND_MILL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DEGRADED_WIND_MILL, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                HYDRO_TURBINE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, Materials.STAINLESS_STEEL_ROTOR, Materials.ENERGY_REGULATORY_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                HYDRO_TURBINE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.STAINLESS_STEEL_INGOT,
                        Materials.DEGRADED_WATER_MILL_2,
                        Materials.STAINLESS_STEEL_ROTOR)));
        recipes.register(new SlimefunRecipe(
                WIND_MILL_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, Materials.STAINLESS_STEEL_ROTOR, WIND_MILL)));
        recipes.register(new SlimefunRecipe(
                WIND_MILL_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DEGRADED_WIND_MILL_2, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                EGG_MILL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.ENERGY_REGULATORY_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                EGG_MILL,
                RecipeType.MAGIC_WORKBENCH,
                List.of(Materials.DEGRADED_EGG_MILL)));
        recipes.register(new SlimefunRecipe(
                EGG_MILL_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, EGG_MILL)));
        recipes.register(new SlimefunRecipe(
                EGG_MILL_2,
                RecipeType.MAGIC_WORKBENCH,
                List.of(Materials.DEGRADED_EGG_MILL_2)));
        recipes.register(new SlimefunRecipe(
                CHIPPING_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ANCIENT_MACHINE_CORE, Materials.STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                CULINARY_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.ENERGY_REGULATORY_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                STARDUST_REACTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ANCIENT_MACHINE_CORE, Materials.STAR_DUST, Materials.ADVANCED_MACHINE_SCRAP)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER_OCEAN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(GROWTH_CHAMBER, Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER_NETHER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(GROWTH_CHAMBER, Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER_END,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(GROWTH_CHAMBER, Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER_MK2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, GROWTH_CHAMBER)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER_MK2_OCEAN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, GROWTH_CHAMBER_OCEAN)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER_MK2_NETHER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, GROWTH_CHAMBER_NETHER)));
        recipes.register(new SlimefunRecipe(
                GROWTH_CHAMBER_MK2_END,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, GROWTH_CHAMBER_END)));
        recipes.register(new SlimefunRecipe(
                MATERIAL_HIVE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ENCHANTED_MACHINE_CORE, Materials.BEE)));
        recipes.register(new SlimefunRecipe(
                COAL_COKE_OVEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.COAL_COKE)));
        recipes.register(new SlimefunRecipe(
                AUTO_KITCHEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.ENERGY_REGULATORY_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                KITCHEN_AUTO_CRAFTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(AUTO_KITCHEN, Materials.DIAMOND_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ANTIGRAVITY_BUBBLE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ANCIENT_MACHINE_CORE, Materials.VEX_GEM)));
        recipes.register(new SlimefunRecipe(
                WEATHER_CONTROLLER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.DIAMOND_MACHINE_CORE, Materials.ENERGY_REGULATORY_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                POTION_SPRINKLER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.POTION_BUCKET)));
        recipes.register(new SlimefunRecipe(
                BARBED_WIRE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.STAINLESS_STEEL_INGOT, Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                SEED_PLUCKER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                BANDAID_MANAGER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ENCHANTED_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ORECHID,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.LIVINGROCK, Materials.LIVINGWOOD, Materials.DIAMOND_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                EXTERNAL_HEATER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.IRON_MACHINE_CORE, Materials.ENERGY_OUTPUT_COMPONENT)));
        recipes.register(new SlimefunRecipe(
                PETAL_APOTHECARY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.LIVINGROCK, Materials.LIVINGWOOD)));
        recipes.register(new SlimefunRecipe(
                WIRELESS_CHARGER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ENERGY_REGULATORY_CIRCUIT, Materials.GHOSTLY_ESSENCE)));
        recipes.register(new SlimefunRecipe(
                WIRELESS_ENERGY_POINT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ENERGY_REGULATORY_CIRCUIT, Materials.GHOSTLY_ESSENCE)));
        recipes.register(new SlimefunRecipe(
                WIRELESS_ENERGY_BANK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ENERGY_STORAGE_COMPONENT, Materials.GHOSTLY_ESSENCE)));
        recipes.register(new SlimefunRecipe(
                TESSERACT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.TESSERACTING_OBJ, Materials.ANCIENT_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                WIRELESS_ITEM_INPUT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.GHOSTLY_ESSENCE, Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                WIRELESS_ITEM_OUTPUT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.GHOSTLY_ESSENCE, Materials.IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                WATER_MILL, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                WIND_MILL, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                HYDRO_TURBINE, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                WIND_MILL_2, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                EGG_MILL, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                EGG_MILL_2, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                CHIPPING_GENERATOR, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                CULINARY_GENERATOR, RecipeType.MACHINE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                STARDUST_REACTOR, RecipeType.MACHINE, Collections.emptyList()));
    }

    public static int catalogSize() {
        return 36;
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(DynaTech.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
