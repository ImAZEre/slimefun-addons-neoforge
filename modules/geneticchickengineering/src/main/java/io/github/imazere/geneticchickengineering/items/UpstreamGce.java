package io.github.imazere.geneticchickengineering.items;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import io.github.imazere.geneticchickengineering.GeneticChickengineering;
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
 * Upstream GeneticChickengineering-Reborn items from
 * https://github.com/GuizhanCraft/GeneticChickengineering-Reborn GCEItems / setup.Items.
 */
public final class UpstreamGce {
    public static final int ITEM_COUNT = 11;

    public static final SlimefunItemId POCKET_CHICKEN = id("pocket_chicken");
    public static final SlimefunItemId CHICKEN_NET = id("chicken_net");
    public static final SlimefunItemId WATER_EGG = id("water_egg");
    public static final SlimefunItemId LAVA_EGG = id("lava_egg");
    public static final SlimefunItemId GENETIC_SEQUENCER = id("genetic_sequencer");
    public static final SlimefunItemId EXCITATION_CHAMBER = id("excitation_chamber");
    public static final SlimefunItemId EXCITATION_CHAMBER_2 = id("excitation_chamber_2");
    public static final SlimefunItemId EXCITATION_CHAMBER_3 = id("excitation_chamber_3");
    public static final SlimefunItemId PRIVATE_COOP = id("private_coop");
    public static final SlimefunItemId RESTORATION_CHAMBER = id("restoration_chamber");
    public static final SlimefunItemId GROWTH_CHAMBER = id("growth_chamber");

    public static final Set<SlimefunItemId> ALL =
            Set.of(
                    POCKET_CHICKEN,
                    CHICKEN_NET,
                    WATER_EGG,
                    LAVA_EGG,
                    GENETIC_SEQUENCER,
                    EXCITATION_CHAMBER,
                    EXCITATION_CHAMBER_2,
                    EXCITATION_CHAMBER_3,
                    PRIVATE_COOP,
                    RESTORATION_CHAMBER,
                    GROWTH_CHAMBER);

    private UpstreamGce() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(POCKET_CHICKEN, "Pocket Chicken"));
        bridge.registerBoundItem(items, new SlimefunItem(CHICKEN_NET, "Chicken Net"));
        bridge.registerBoundItem(items, new SlimefunItem(WATER_EGG, "Water Egg"));
        bridge.registerBoundItem(items, new SlimefunItem(LAVA_EGG, "Lava Egg"));
        bridge.registerBoundMachine(items, new SlimefunItem(GENETIC_SEQUENCER, "Genetic Sequencer"));
        bridge.registerBoundMachine(items, new SlimefunItem(EXCITATION_CHAMBER, "Excitation Chamber"));
        bridge.registerBoundMachine(items, new SlimefunItem(EXCITATION_CHAMBER_2, "Excitation Chamber II"));
        bridge.registerBoundMachine(items, new SlimefunItem(EXCITATION_CHAMBER_3, "Excitation Chamber III"));
        bridge.registerBoundMachine(items, new SlimefunItem(PRIVATE_COOP, "Private Coop"));
        bridge.registerBoundMachine(items, new SlimefunItem(RESTORATION_CHAMBER, "Restoration Chamber"));
        bridge.registerBoundMachine(items, new SlimefunItem(GROWTH_CHAMBER, "Growth Chamber"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId heating = catalogId(catalog, "heating_coil");
        SlimefunItemId lead = catalogId(catalog, "lead_ingot");
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");
        SlimefunItemId advancedBoard = catalogId(catalog, "advanced_circuit_board");
        SlimefunItemId blistering3 = catalogId(catalog, "blistering_ingot_3");
        SlimefunItemId magic3 = catalogId(catalog, "magic_lump_3");
        SlimefunItemId nuclearReactor = catalogId(catalog, "nuclear_reactor");
        SlimefunItemId reinforcedPlate = catalogId(catalog, "reinforced_plate");
        SlimefunItemId uranium = catalogId(catalog, "uranium");
        SlimefunItemId bandage = catalogId(catalog, "bandage");
        SlimefunItemId medicine = catalogId(catalog, "medicine");
        SlimefunItemId gold24k = catalogId(catalog, "gold_24k");
        SlimefunItemId tinCan = catalogId(catalog, "can");
        SlimefunItemId foodFabricator = catalogId(catalog, "food_fabricator");

        recipes.register(new SlimefunRecipe(POCKET_CHICKEN, RecipeType.NULL, Collections.emptyList()));
        recipes.register(SlimefunRecipe.ofIngredients(
                CHICKEN_NET,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:string"),
                RecipeIngredient.ofVanilla("minecraft:string"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:stick"),
                RecipeIngredient.ofVanilla("minecraft:string"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:stick"),
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(new SlimefunRecipe(WATER_EGG, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LAVA_EGG, RecipeType.NULL, Collections.emptyList()));
        recipes.register(SlimefunRecipe.ofIngredients(
                GENETIC_SEQUENCER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:oak_planks"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:oak_planks"),
                RecipeIngredient.ofVanilla("minecraft:cobblestone"),
                RecipeIngredient.ofVanilla("minecraft:observer"),
                RecipeIngredient.ofVanilla("minecraft:cobblestone"),
                RecipeIngredient.ofVanilla("minecraft:cobblestone"),
                RecipeIngredient.ofSlimefun(advancedBoard),
                RecipeIngredient.ofVanilla("minecraft:cobblestone")));
        recipes.register(SlimefunRecipe.ofIngredients(
                EXCITATION_CHAMBER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:blackstone"),
                RecipeIngredient.ofSlimefun(smallCap),
                RecipeIngredient.ofVanilla("minecraft:blackstone"),
                RecipeIngredient.ofVanilla("minecraft:chain"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:chain"),
                RecipeIngredient.ofVanilla("minecraft:stone"),
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofVanilla("minecraft:stone")));
        recipes.register(SlimefunRecipe.ofIngredients(
                EXCITATION_CHAMBER_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(blistering3),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(blistering3),
                RecipeIngredient.ofSlimefun(EXCITATION_CHAMBER),
                RecipeIngredient.ofSlimefun(blistering3),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(blistering3),
                RecipeIngredient.ofSlimefun(lead)));
        recipes.register(SlimefunRecipe.ofIngredients(
                EXCITATION_CHAMBER_3,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(magic3),
                RecipeIngredient.ofSlimefun(nuclearReactor),
                RecipeIngredient.ofSlimefun(magic3),
                RecipeIngredient.ofSlimefun(reinforcedPlate),
                RecipeIngredient.ofSlimefun(EXCITATION_CHAMBER_2),
                RecipeIngredient.ofSlimefun(reinforcedPlate),
                RecipeIngredient.ofSlimefun(magic3),
                RecipeIngredient.ofSlimefun(uranium),
                RecipeIngredient.ofSlimefun(magic3)));
        recipes.register(SlimefunRecipe.ofIngredients(
                PRIVATE_COOP,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:birch_planks"),
                RecipeIngredient.ofVanilla("minecraft:birch_planks"),
                RecipeIngredient.ofVanilla("minecraft:birch_planks"),
                RecipeIngredient.ofVanilla("minecraft:jukebox"),
                RecipeIngredient.ofVanilla("minecraft:red_bed"),
                RecipeIngredient.ofVanilla("minecraft:poppy"),
                RecipeIngredient.ofVanilla("minecraft:birch_planks"),
                RecipeIngredient.ofSlimefun(heating),
                RecipeIngredient.ofVanilla("minecraft:birch_planks")));
        recipes.register(SlimefunRecipe.ofIngredients(
                RESTORATION_CHAMBER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:pink_terracotta"),
                RecipeIngredient.ofVanilla("minecraft:pink_terracotta"),
                RecipeIngredient.ofVanilla("minecraft:pink_terracotta"),
                RecipeIngredient.ofSlimefun(bandage),
                RecipeIngredient.ofVanilla("minecraft:white_bed"),
                RecipeIngredient.ofSlimefun(medicine),
                RecipeIngredient.ofVanilla("minecraft:pink_terracotta"),
                RecipeIngredient.ofSlimefun(heating),
                RecipeIngredient.ofVanilla("minecraft:pink_terracotta")));
        recipes.register(SlimefunRecipe.ofIngredients(
                GROWTH_CHAMBER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(gold24k),
                RecipeIngredient.ofSlimefun(tinCan),
                RecipeIngredient.ofSlimefun(gold24k),
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofVanilla("minecraft:hay_block"),
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(lead),
                RecipeIngredient.ofSlimefun(foodFabricator),
                RecipeIngredient.ofSlimefun(lead)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(GeneticChickengineering.MOD_ID, path);
    }
}