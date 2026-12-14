package io.github.imazere.extratools.items;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream ExtraTools machines from
 * https://github.com/Alessio-Colombo/ExtraTools ETItems.java.
 *
 * <p>Materials.HAMMER already matches upstream HAMMER. First-slice tool_forge stays.
 */
public final class UpstreamMachines {
    public static final int ITEM_COUNT = 7;

    public static final SlimefunItemId GOLD_TRANSMUTER = id("gold_transmuter");
    public static final SlimefunItemId ELECTRIC_COMPOSTER = id("electric_composter");
    public static final SlimefunItemId ELECTRIC_COMPOSTER_2 = id("electric_composter_2");
    public static final SlimefunItemId COBBLESTONE_GENERATOR = id("cobblestone_generator");
    public static final SlimefunItemId VAPORIZER = id("vaporizer");
    public static final SlimefunItemId CONCRETE_FACTORY = id("concrete_factory");
    public static final SlimefunItemId PULVERIZER = id("pulverizer");

    private UpstreamMachines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerMachine(bridge, items, GOLD_TRANSMUTER, "Gold Transmuter");
        registerMachine(bridge, items, ELECTRIC_COMPOSTER, "Electric Composter");
        registerMachine(bridge, items, ELECTRIC_COMPOSTER_2, "Electric Composter II");
        registerMachine(bridge, items, COBBLESTONE_GENERATOR, "Cobblestone Generator");
        registerMachine(bridge, items, VAPORIZER, "Vaporizer");
        registerMachine(bridge, items, CONCRETE_FACTORY, "Concrete Factory");
        registerMachine(bridge, items, PULVERIZER, "Pulverizer");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId heating = catalogId(catalog, "heating_coil");
        SlimefunItemId steelPlate = catalogId(catalog, "steel_plate");
        SlimefunItemId silverIngot = catalogId(catalog, "silver_ingot");
        SlimefunItemId gold24kBlock = catalogId(catalog, "gold_24k_block");
        SlimefunItemId mediumCap = catalogId(catalog, "medium_capacitor");
        SlimefunItemId fluidPump = catalogId(catalog, "fluid_pump");
        SlimefunItemId gildedIron = catalogId(catalog, "gilded_iron");
        SlimefunItemId magnesium = catalogId(catalog, "magnesium_ingot");
        SlimefunItemId composter = catalogId(catalog, "composter");
        SlimefunItemId hardenedMetal = catalogId(catalog, "hardened_metal_ingot");
        SlimefunItemId blistering3 = catalogId(catalog, "blistering_ingot_3");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");
        SlimefunItemId androidMiner = catalogId(catalog, "programmable_android_miner");
        SlimefunItemId bigCap = catalogId(catalog, "big_capacitor");
        SlimefunItemId advancedCircuit = catalogId(catalog, "advanced_circuit_board");
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");
        SlimefunItemId silicon = catalogId(catalog, "silicon");

        recipes.register(SlimefunRecipe.ofIngredients(
                GOLD_TRANSMUTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                sf(silverIngot),
                RecipeIngredient.EMPTY_SLOT,
                sf(motor),
                sf(gold24kBlock),
                sf(motor),
                v("minecraft:golden_pickaxe"),
                sf(mediumCap),
                v("minecraft:golden_pickaxe")));

        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_COMPOSTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(gildedIron),
                sf(magnesium),
                sf(gildedIron),
                sf(motor),
                sf(composter),
                sf(motor),
                v("minecraft:iron_hoe"),
                sf(mediumCap),
                v("minecraft:iron_hoe")));

        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_COMPOSTER_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(hardenedMetal),
                sf(blistering3),
                sf(hardenedMetal),
                sf(motor),
                sf(ELECTRIC_COMPOSTER),
                sf(motor),
                v("minecraft:diamond_hoe"),
                sf(largeCap),
                v("minecraft:diamond_hoe")));

        recipes.register(SlimefunRecipe.ofIngredients(
                COBBLESTONE_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(androidMiner),
                sf(magnesium),
                sf(androidMiner),
                v("minecraft:water_bucket"),
                sf(blistering3),
                v("minecraft:lava_bucket"),
                sf(androidMiner),
                sf(bigCap),
                sf(androidMiner)));

        recipes.register(SlimefunRecipe.ofIngredients(
                VAPORIZER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                v("minecraft:magma_block"),
                sf(motor),
                v("minecraft:magma_block"),
                sf(heating),
                sf(fluidPump),
                sf(heating),
                v("minecraft:magma_block"),
                sf(mediumCap),
                v("minecraft:magma_block")));

        recipes.register(SlimefunRecipe.ofIngredients(
                CONCRETE_FACTORY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                v("minecraft:water_bucket"),
                sf(gildedIron),
                v("minecraft:water_bucket"),
                sf(advancedCircuit),
                sf(motor),
                sf(advancedCircuit),
                v("minecraft:water_bucket"),
                sf(smallCap),
                v("minecraft:water_bucket")));

        recipes.register(SlimefunRecipe.ofIngredients(
                PULVERIZER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(silicon),
                sf(hardenedMetal),
                sf(silicon),
                sf(motor),
                sf(steelPlate),
                sf(motor),
                v("minecraft:iron_pickaxe"),
                sf(mediumCap),
                v("minecraft:iron_pickaxe")));
    }

    private static RecipeIngredient sf(SlimefunItemId id) {
        return RecipeIngredient.ofSlimefun(id);
    }

    private static RecipeIngredient v(String vanillaId) {
        return RecipeIngredient.ofVanilla(vanillaId);
    }

    private static void registerMachine(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundMachine(items, new SlimefunItem(itemId, name));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExtraTools.MOD_ID, path);
    }
}