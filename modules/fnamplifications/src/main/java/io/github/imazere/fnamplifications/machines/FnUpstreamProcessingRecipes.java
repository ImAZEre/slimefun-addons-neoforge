package io.github.imazere.fnamplifications.machines;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Generated from upstream FN Electric* machines; do not edit by hand. */
public final class FnUpstreamProcessingRecipes {
    private FnUpstreamProcessingRecipes() {}

    private static FnMachineRecipe recipe(RecipeIngredient input, LogicalItemStack output) {
        return new FnMachineRecipe(List.of(input), output);
    }

    private static FnMachineRecipe recipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
        return new FnMachineRecipe(inputs, output);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id).map(entry -> entry.id()).orElse(id);
    }
    public static List<FnMachineRecipe> compressorRecipes(IngredientCatalog catalog) {
        List<FnMachineRecipe> list = new ArrayList<>();
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "reinforced_alloy_ingot"), 8), LogicalItemStack.ofSlimefun(catalogId(catalog, "reinforced_plate"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "steel_ingot"), 8), LogicalItemStack.ofSlimefun(catalogId(catalog, "steel_plate"), 1)));
        list.add(recipe(RecipeIngredient.ofVanilla("minecraft:coal_block", 11), LogicalItemStack.ofSlimefun(catalogId(catalog, "carbon"), 12)));
        list.add(recipe(RecipeIngredient.ofVanilla("minecraft:coal", 8), LogicalItemStack.ofSlimefun(catalogId(catalog, "carbon"), 1)));
        list.add(recipe(RecipeIngredient.ofVanilla("minecraft:charcoal", 4), LogicalItemStack.ofVanilla("minecraft:coal", 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "small_uranium"), 4), LogicalItemStack.ofSlimefun(catalogId(catalog, "uranium"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "uranium"), 64), LogicalItemStack.ofSlimefun(catalogId(catalog, "neptunium"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "magnesium_salt"), 8), LogicalItemStack.ofSlimefun(catalogId(catalog, "magnesium_ingot"), 1)));
        return list;
    }
    public static List<FnMachineRecipe> condenserRecipes(IngredientCatalog catalog) {
        List<FnMachineRecipe> list = new ArrayList<>();
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_10k"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_14k"), 1)), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_24k"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "blistering_ingot"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "uranium"), 9)), LogicalItemStack.ofSlimefun(catalogId(catalog, "blistering_ingot_3"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "damascus_steel_ingot"), 2), RecipeIngredient.ofSlimefun(catalogId(catalog, "compressed_carbon"), 1)), LogicalItemStack.ofSlimefun(catalogId(catalog, "hardened_metal_ingot"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "steel_ingot"), 2), RecipeIngredient.ofSlimefun(catalogId(catalog, "carbon"), 1)), LogicalItemStack.ofSlimefun(catalogId(catalog, "damascus_steel_ingot"), 2)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "bronze_ingot"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "copper_ingot"))), LogicalItemStack.ofSlimefun(catalogId(catalog, "corinthian_bronze_ingot"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofVanilla("minecraft:iron_ingot", 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "copper_ingot"))), LogicalItemStack.ofSlimefun(catalogId(catalog, "nickel_ingot"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "nickel_ingot"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "copper_ingot"))), LogicalItemStack.ofSlimefun(catalogId(catalog, "cobalt_ingot"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "aluminum_ingot"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "copper_ingot"))), LogicalItemStack.ofSlimefun(catalogId(catalog, "duralumin_ingot"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "aluminum_ingot"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "bronze_ingot"), 1)), LogicalItemStack.ofSlimefun(catalogId(catalog, "aluminum_bronze_ingot"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "aluminum_ingot"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "brass_ingot"), 1)), LogicalItemStack.ofSlimefun(catalogId(catalog, "aluminum_brass_ingot"), 1)));
        return list;
    }
    public static List<FnMachineRecipe> recyclerRecipes(IngredientCatalog catalog) {
        List<FnMachineRecipe> list = new ArrayList<>();
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "uranium"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "small_uranium"), 4)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "neptunium"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "uranium"), 48)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "boosted_uranium"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "neptunium"), 2)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_24k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_22k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_22k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_20k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_20k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_18k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_18k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_16k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_16k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_14k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_14k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_12k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_12k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_10k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_10k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_8k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_8k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_6k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_6k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_4k"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "gold_4k"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "gold_dust"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "blistering_ingot_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "blistering_ingot_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "blistering_ingot_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "blistering_ingot"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "magic_lump_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "magic_lump_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "magic_lump_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "magic_lump_1"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "ender_lump_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "ender_lump_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "ender_lump_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "ender_lump_1"), 1)));
        return list;
    }
    public static List<FnMachineRecipe> transformerRecipes(IngredientCatalog catalog) {
        List<FnMachineRecipe> list = new ArrayList<>();
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "auto_enchanter"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "carbonado"), 6)), LogicalItemStack.ofSlimefun(catalogId(catalog, "auto_enchanter_2"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "auto_disenchanter"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "carbonado"), 8)), LogicalItemStack.ofSlimefun(catalogId(catalog, "auto_disenchanter_2"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "auto_anvil"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_motor"), 12)), LogicalItemStack.ofSlimefun(catalogId(catalog, "auto_anvil_2"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "electro_magnet"), 3), RecipeIngredient.ofSlimefun(catalogId(catalog, "bronze_ingot"), 4)), LogicalItemStack.ofSlimefun(catalogId(catalog, "cargo_connector_node"), 4)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "cargo_connector_node"), 1), RecipeIngredient.ofVanilla("minecraft:hopper", 2)), LogicalItemStack.ofSlimefun(catalogId(catalog, "cargo_input_node"), 2)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "cargo_output_node"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "cargo_motor"), 2)), LogicalItemStack.ofSlimefun(catalogId(catalog, "cargo_output_node_2"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "programmable_android"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "android_memory_core"), 2)), LogicalItemStack.ofSlimefun(catalogId(catalog, "programmable_android_2"), 1)));
        list.add(recipe(List.of(RecipeIngredient.ofSlimefun(catalogId(catalog, "programmable_android_2"), 1), RecipeIngredient.ofSlimefun(catalogId(catalog, "android_memory_core"), 4)), LogicalItemStack.ofSlimefun(catalogId(catalog, "programmable_android_3"), 1)));
        return list;
    }
    public static List<FnMachineRecipe> slimefunDowngraderRecipes(IngredientCatalog catalog) {
        List<FnMachineRecipe> list = new ArrayList<>();
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_gold_pan_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_gold_pan_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_gold_pan_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_gold_pan"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_smeltery_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_smeltery"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_ingot_factory_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_ingot_factory_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_ingot_factory_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_ingot_factory"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_dust_washer_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_dust_washer_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_dust_washer_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_dust_washer"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_ore_grinder_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_ore_grinder_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_ore_grinder_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_ore_grinder"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_furnace_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_furnace_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_furnace_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_furnace"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "heated_pressure_chamber_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "heated_pressure_chamber"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electrified_crucible_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electrified_crucible_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electrified_crucible_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electrified_crucible"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "carbon_press_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "carbon_press_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "carbon_press_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "carbon_press"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "freezer_3"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "freezer_2"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "freezer_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "freezer"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "food_fabricator_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "food_fabricator"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "lava_generator_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "lava_generator"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "coal_generator_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "coal_generator"), 1)));
        list.add(recipe(RecipeIngredient.ofSlimefun(catalogId(catalog, "electric_press_2"), 1), LogicalItemStack.ofSlimefun(catalogId(catalog, "electric_press"), 1)));
        return list;
    }
}
