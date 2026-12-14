package io.github.imazere.fastmachines.machines;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Recipe families used by upstream fast machines that are not on {@link RecipeType} constants,
 * plus display-loader stand-ins for optional addon integrations.
 */
public final class FastMachineRecipeTypes {
    public static final RecipeType COMPOSTER = type("slimefun", "composter");
    public static final RecipeType TABLE_SAW = type("slimefun", "table_saw");
    public static final RecipeType INFINITY_FORGE = type("infinityexpansion", "infinity_forge");
    public static final RecipeType MOB_DATA_INFUSER = type("infinityexpansion", "mob_data_infuser");
    public static final RecipeType IE_INFINITY_FORGE = type("infinityexpansion2", "infinity_workbench");
    public static final RecipeType IE_MOB_DATA_INFUSER = type("infinityexpansion2", "mob_data_infuser");
    public static final RecipeType SLIMEFRAME_FOUNDRY = type("slimeframe", "foundry");

    private FastMachineRecipeTypes() {}

    public static void registerTypes(RecipeRegistry recipes) {
        registerIfAbsent(recipes, COMPOSTER);
        registerIfAbsent(recipes, TABLE_SAW);
        registerIfAbsent(recipes, INFINITY_FORGE);
        registerIfAbsent(recipes, MOB_DATA_INFUSER);
        registerIfAbsent(recipes, IE_INFINITY_FORGE);
        registerIfAbsent(recipes, IE_MOB_DATA_INFUSER);
        registerIfAbsent(recipes, SLIMEFRAME_FOUNDRY);
    }

    /** Sample recipes so ProcessingConsumerLogic can craft in unit tests without other addons loaded. */
    public static void registerDisplaySamples(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId dirt = SlimefunItemId.parse("slimefun:dirt");
        SlimefunItemId fertilizer = SlimefunItemId.parse("slimefun:fertilizer");
        recipes.register(SlimefunRecipe.ofIngredients(
                dirt, COMPOSTER, RecipeIngredient.ofVanilla("minecraft:oak_leaves", 8)));
        recipes.register(SlimefunRecipe.ofIngredients(
                SlimefunItemId.parse("slimefun:oak_wood"),
                TABLE_SAW,
                RecipeIngredient.ofVanilla("minecraft:oak_log")));
        recipes.register(SlimefunRecipe.ofIngredients(
                UpstreamFastMachines.FAST_CORE,
                INFINITY_FORGE,
                RecipeIngredient.ofSlimefun(catalogId(catalog, "large_capacitor"), 2)));
        recipes.register(SlimefunRecipe.ofIngredients(
                fertilizer,
                MOB_DATA_INFUSER,
                RecipeIngredient.ofVanilla("minecraft:rotten_flesh", 64)));
        recipes.register(SlimefunRecipe.ofIngredients(
                UpstreamFastMachines.FAST_CORE,
                IE_INFINITY_FORGE,
                RecipeIngredient.ofSlimefun(UpstreamFastMachines.FAST_INFINITY_WORKBENCH)));
        recipes.register(SlimefunRecipe.ofIngredients(
                fertilizer,
                IE_MOB_DATA_INFUSER,
                RecipeIngredient.ofSlimefun(UpstreamFastMachines.FAST_MOB_DATA_INFUSER)));
        recipes.register(SlimefunRecipe.ofIngredients(
                UpstreamFastMachines.FAST_CORE,
                SLIMEFRAME_FOUNDRY,
                RecipeIngredient.ofVanilla("minecraft:iron_ingot", 8)));
        recipes.register(SlimefunRecipe.ofIngredients(
                UpstreamFastMachines.FAST_CORE,
                RecipeType.ANCIENT_ALTAR,
                RecipeIngredient.ofSlimefun(catalogId(catalog, "ancient_pedestal"), 8),
                RecipeIngredient.ofVanilla("minecraft:book")));
        recipes.register(SlimefunRecipe.ofIngredients(
                SlimefunItemId.parse("slimefun:apple_juice"),
                RecipeType.MAGIC_WORKBENCH,
                RecipeIngredient.ofVanilla("minecraft:apple")));
        recipes.register(SlimefunRecipe.ofIngredients(
                SlimefunItemId.parse("slimefun:basic_circuit_board"),
                new RecipeType("slimefun", "pressure_chamber"),
                RecipeIngredient.ofVanilla("minecraft:copper_ingot", 3)));
    }

    private static void registerIfAbsent(RecipeRegistry recipes, RecipeType type) {
        if (recipes.getType(type.id()).isEmpty()) {
            recipes.registerType(type);
        }
    }

    private static RecipeType type(String namespace, String path) {
        return new RecipeType(namespace, path);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}