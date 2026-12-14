package io.github.imazere.dynatech.items;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.slimefun.api.geo.BiomeMap;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.geo.GeoResourceRegistry;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Full DynaTech materials catalog (cores, components, scraps, bees, fluids).
 *
 * <p>Ported from upstream {@code me.profelements.dynatech.registries.Items}. Craft trees that need
 * Slimefun core alloys are stubbed. Bee world-harvest and fluid tank fill remain TODO.
 */
public final class Materials {
    // Machine cores
    public static final SlimefunItemId WOOD_MACHINE_CORE = id("wood_machine_core");
    public static final SlimefunItemId STONE_MACHINE_CORE = id("stone_machine_core");
    public static final SlimefunItemId IRON_MACHINE_CORE = id("iron_machine_core");
    public static final SlimefunItemId DIAMOND_MACHINE_CORE = id("diamond_machine_core");
    public static final SlimefunItemId ENCHANTED_MACHINE_CORE = id("enchanted_machine_core");
    public static final SlimefunItemId ANCIENT_MACHINE_CORE = id("ancient_machine_core");

    // Energy components (deepen circuit + upstream experimental components)
    public static final SlimefunItemId ENERGY_REGULATORY_CIRCUIT = id("energy_regulatory_circuit");
    public static final SlimefunItemId ENERGY_STORAGE_COMPONENT = id("energy_storage_component");
    public static final SlimefunItemId ENERGY_INPUT_COMPONENT = id("energy_input_component");
    public static final SlimefunItemId ENERGY_OUTPUT_COMPONENT = id("energy_output_component");

    // Degraded generators (repair / scrap intermediates)
    public static final SlimefunItemId DEGRADED_WATER_MILL = id("degraded_water_mill");
    public static final SlimefunItemId DEGRADED_WATER_MILL_2 = id("degraded_water_mill_2");
    public static final SlimefunItemId DEGRADED_WIND_MILL = id("degraded_wind_mill");
    public static final SlimefunItemId DEGRADED_WIND_MILL_2 = id("degraded_wind_mill_2");
    public static final SlimefunItemId DEGRADED_EGG_MILL = id("degraded_egg_mill");
    public static final SlimefunItemId DEGRADED_EGG_MILL_2 = id("degraded_egg_mill_2");

    // Metals / resources
    public static final SlimefunItemId STAINLESS_STEEL_INGOT = id("stainless_steel_ingot");
    public static final SlimefunItemId STAINLESS_STEEL_ROTOR = id("stainless_steel_rotor");
    public static final SlimefunItemId COAL_COKE = id("coal_coke");
    /** Upstream GEO resource ({@code STARDUST_METEOR}); smelts to {@link #STAR_DUST}. */
    public static final SlimefunItemId STARDUST_METEOR = id("stardust_meteor");
    public static final SlimefunItemId STAR_DUST = id("star_dust");
    public static final SlimefunItemId GHOSTLY_ESSENCE = id("ghostly_essence");
    public static final SlimefunItemId TESSERACTING_OBJ = id("tesseracting_object");
    public static final SlimefunItemId LIVINGROCK = id("livingrock");
    public static final SlimefunItemId LIVINGWOOD = id("livingwood");
    public static final SlimefunItemId VEX_GEM = id("vex_gem");
    public static final SlimefunItemId MACHINE_SCRAP = id("machine_scrap");
    public static final SlimefunItemId ADVANCED_MACHINE_SCRAP = id("advanced_machine_scrap");

    // Bees (world scoop / hive wiring TODO)
    public static final SlimefunItemId BEE = id("bee");
    public static final SlimefunItemId ROBOTIC_BEE = id("robotic_bee");
    public static final SlimefunItemId ADVANCED_ROBOTIC_BEE = id("advanced_robotic_bee");
    public static final SlimefunItemId SCOOP = id("scoop");

    // Fluid containers (world fill/empty TODO)
    public static final SlimefunItemId LAVA_BOTTLE = id("lava_bottle");
    public static final SlimefunItemId MILK_BOTTLE = id("milk_bottle");
    public static final SlimefunItemId HONEY_BUCKET = id("honey_bucket");
    public static final SlimefunItemId POTION_BUCKET = id("potion_bucket");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(WOOD_MACHINE_CORE, "Wood Machine Core"));
        bridge.registerBoundItem(items, item(STONE_MACHINE_CORE, "Stone Machine Core"));
        bridge.registerBoundItem(items, item(IRON_MACHINE_CORE, "Iron Machine Core"));
        bridge.registerBoundItem(items, item(DIAMOND_MACHINE_CORE, "Diamond Machine Core"));
        bridge.registerBoundItem(items, item(ENCHANTED_MACHINE_CORE, "Enchanted Machine Core"));
        bridge.registerBoundItem(items, item(ANCIENT_MACHINE_CORE, "Ancient Machine Core"));

        bridge.registerBoundItem(items, item(ENERGY_REGULATORY_CIRCUIT, "Energy Regulatory Circuit"));
        bridge.registerBoundItem(items, item(ENERGY_STORAGE_COMPONENT, "Energy Storage Component"));
        bridge.registerBoundItem(items, item(ENERGY_INPUT_COMPONENT, "Energy Input Component"));
        bridge.registerBoundItem(items, item(ENERGY_OUTPUT_COMPONENT, "Energy Output Component"));

        bridge.registerBoundItem(items, item(DEGRADED_WATER_MILL, "Degraded Water Mill"));
        bridge.registerBoundItem(items, item(DEGRADED_WATER_MILL_2, "Degraded Hydro Turbine"));
        bridge.registerBoundItem(items, item(DEGRADED_WIND_MILL, "Degraded Wind Mill"));
        bridge.registerBoundItem(items, item(DEGRADED_WIND_MILL_2, "Degraded Wind Turbine"));
        bridge.registerBoundItem(items, item(DEGRADED_EGG_MILL, "Degraded Dragon Egg Mill"));
        bridge.registerBoundItem(items, item(DEGRADED_EGG_MILL_2, "Degraded Dragon Egg Turbine"));

        bridge.registerBoundItem(items, item(STAINLESS_STEEL_INGOT, "Stainless Steel Ingot"));
        bridge.registerBoundItem(items, item(STAINLESS_STEEL_ROTOR, "Stainless Steel Rotor"));
        bridge.registerBoundItem(items, item(COAL_COKE, "Coal Coke"));
        bridge.registerBoundItem(items, item(STARDUST_METEOR, "Stardust Meteor"));
        bridge.registerBoundItem(items, item(STAR_DUST, "Star Dust"));
        bridge.registerBoundItem(items, item(GHOSTLY_ESSENCE, "Ghostly Essence"));
        bridge.registerBoundItem(items, item(TESSERACTING_OBJ, "Tesseracting Object"));
        bridge.registerBoundItem(items, item(LIVINGROCK, "Livingrock"));
        bridge.registerBoundItem(items, item(LIVINGWOOD, "Livingwood"));
        bridge.registerBoundItem(items, item(VEX_GEM, "Vex Gem"));
        bridge.registerBoundItem(items, item(MACHINE_SCRAP, "Machine Scrap"));
        bridge.registerBoundItem(items, item(ADVANCED_MACHINE_SCRAP, "Advanced Machine Scrap"));

        bridge.registerBoundItem(items, item(BEE, "Bee"));
        bridge.registerBoundItem(items, item(ROBOTIC_BEE, "Robotic Bee"));
        bridge.registerBoundItem(items, item(ADVANCED_ROBOTIC_BEE, "Advanced Robotic Bee"));
        bridge.registerBoundItem(items, item(SCOOP, "Scoop"));

        bridge.registerBoundItem(items, item(LAVA_BOTTLE, "Lava Bottle"));
        bridge.registerBoundItem(items, item(MILK_BOTTLE, "Milk Bottle"));
        bridge.registerBoundItem(items, item(HONEY_BUCKET, "Honey Bucket"));
        bridge.registerBoundItem(items, item(POTION_BUCKET, "Potion Bucket"));
    }

    public static void registerGeo(GeoResourceRegistry geo) {
        geo.register(new GeoResource(
                "stardust_meteor",
                "Stardust Meteor",
                STARDUST_METEOR,
                4,
                true,
                0,
                0,
                0,
                new BiomeMap(Map.of(
                        "minecraft:meadow", 16,
                        "minecraft:badlands", 16))));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                WOOD_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                STONE_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(WOOD_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                IRON_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STONE_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                DIAMOND_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ENCHANTED_MACHINE_CORE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(DIAMOND_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ANCIENT_MACHINE_CORE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ENCHANTED_MACHINE_CORE)));

        recipes.register(new SlimefunRecipe(
                ENERGY_REGULATORY_CIRCUIT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(IRON_MACHINE_CORE, STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                ENERGY_STORAGE_COMPONENT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ENERGY_REGULATORY_CIRCUIT, IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ENERGY_INPUT_COMPONENT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ENERGY_REGULATORY_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                ENERGY_OUTPUT_COMPONENT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ENERGY_REGULATORY_CIRCUIT)));

        recipes.register(new SlimefunRecipe(
                DEGRADED_WATER_MILL, RecipeType.NULL, List.of(Machines.WATER_MILL)));
        recipes.register(new SlimefunRecipe(
                DEGRADED_WATER_MILL_2, RecipeType.NULL, List.of(Machines.HYDRO_TURBINE)));
        recipes.register(new SlimefunRecipe(
                DEGRADED_WIND_MILL, RecipeType.NULL, List.of(Machines.WIND_MILL)));
        recipes.register(new SlimefunRecipe(
                DEGRADED_WIND_MILL_2, RecipeType.NULL, List.of(Machines.WIND_MILL_2)));
        recipes.register(new SlimefunRecipe(
                DEGRADED_EGG_MILL, RecipeType.NULL, List.of(Machines.EGG_MILL)));
        recipes.register(new SlimefunRecipe(
                DEGRADED_EGG_MILL_2, RecipeType.NULL, List.of(Machines.EGG_MILL_2)));

        recipes.register(new SlimefunRecipe(
                STAINLESS_STEEL_INGOT, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                STAINLESS_STEEL_ROTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(STAINLESS_STEEL_INGOT, STAINLESS_STEEL_INGOT, STAINLESS_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(
                COAL_COKE, RecipeType.SMELTERY, Collections.emptyList()));
        // Upstream StarDustMeteor: GEO_MINER → STARDUST_METEOR; STAR_DUST recipe consumes meteor.
        recipes.register(new SlimefunRecipe(
                STARDUST_METEOR, new RecipeType("slimefun", "geo_miner"), Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                STAR_DUST, RecipeType.SMELTERY, List.of(STARDUST_METEOR)));
        recipes.register(new SlimefunRecipe(
                GHOSTLY_ESSENCE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                TESSERACTING_OBJ,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(GHOSTLY_ESSENCE, VEX_GEM)));
        recipes.register(new SlimefunRecipe(
                LIVINGROCK, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                LIVINGWOOD, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                VEX_GEM, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MACHINE_SCRAP, RecipeType.GRIND_STONE, List.of(IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_MACHINE_SCRAP,
                RecipeType.GRIND_STONE,
                List.of(DIAMOND_MACHINE_CORE)));

        recipes.register(new SlimefunRecipe(
                SCOOP, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BEE, RecipeType.NULL, List.of(SCOOP)));
        recipes.register(new SlimefunRecipe(
                ROBOTIC_BEE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BEE, MACHINE_SCRAP)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_ROBOTIC_BEE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ROBOTIC_BEE, ADVANCED_MACHINE_SCRAP)));

        recipes.register(new SlimefunRecipe(
                LAVA_BOTTLE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                MILK_BOTTLE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                HONEY_BUCKET, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                POTION_BUCKET, RecipeType.NULL, Collections.emptyList()));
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
