package io.github.imazere.geneticchickengineering.items;

import java.util.Collections;
import java.util.List;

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

        recipes.register(new SlimefunRecipe(POCKET_CHICKEN, RecipeType.NULL, Collections.emptyList()));
        recipes.register(SlimefunRecipe.ofIngredients(
                CHICKEN_NET,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        RecipeIngredient.ofVanilla("minecraft:string"),
                        RecipeIngredient.ofVanilla("minecraft:stick"))));
        recipes.register(new SlimefunRecipe(WATER_EGG, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LAVA_EGG, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GENETIC_SEQUENCER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor)));
        recipes.register(new SlimefunRecipe(EXCITATION_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(smallCap, motor)));
        recipes.register(new SlimefunRecipe(EXCITATION_CHAMBER_2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(EXCITATION_CHAMBER, lead)));
        recipes.register(new SlimefunRecipe(EXCITATION_CHAMBER_3, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(EXCITATION_CHAMBER_2, lead)));
        recipes.register(new SlimefunRecipe(PRIVATE_COOP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(heating)));
        recipes.register(new SlimefunRecipe(RESTORATION_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(heating)));
        recipes.register(new SlimefunRecipe(GROWTH_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor, heating)));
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
