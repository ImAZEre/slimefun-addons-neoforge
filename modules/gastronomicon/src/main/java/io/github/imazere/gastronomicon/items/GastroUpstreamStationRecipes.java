package io.github.imazere.gastronomicon.items;

import java.util.List;

import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Upstream ItemSetup station recipes (generated — do not edit by hand).
 * Regenerate: modules/gastronomicon/scripts/gen_gastro_upstream_station_recipes.py
 */
public final class GastroUpstreamStationRecipes {
    private GastroUpstreamStationRecipes() {}

    public static void register(RecipeRegistry recipes) {
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("apple_bubble_tea"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tea_leaf")), RecipeIngredient.ofSlimefun(GastroIds.id("lychee")), RecipeIngredient.ofSlimefun(GastroIds.id("tapioca_pearls")), RecipeIngredient.ofVanilla("minecraft:apple")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("apple_cider"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofVanilla("minecraft:apple")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("avocado_toast"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("avocado")), RecipeIngredient.ofSlimefun(GastroIds.id("toast"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("bacon_pierogies"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("bacon")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("baked_beans"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("beans"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("baked_beans_and_toast"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("baked_beans")), RecipeIngredient.ofSlimefun(GastroIds.id("toast"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("banana_shaved_ice"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("banana")), RecipeIngredient.ofVanilla("minecraft:ice")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("barley_flour"), Machines.GRAIN_MILL_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("barley"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("barley_porridge"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("barley")), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("bbq_chicken"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("bbq_sauce")), RecipeIngredient.ofVanilla("minecraft:chicken")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("bbq_mutton"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("bbq_sauce")), RecipeIngredient.ofVanilla("minecraft:mutton")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("bbq_pork"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("bbq_sauce")), RecipeIngredient.ofVanilla("minecraft:porkchop")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("bbq_steak"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("bbq_sauce")), RecipeIngredient.ofVanilla("minecraft:beef")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("beef_and_lentil_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofSlimefun(GastroIds.id("lentils")), RecipeIngredient.ofVanilla("minecraft:beef"), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("beef_barley_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("barley")), RecipeIngredient.ofSlimefun(GastroIds.id("broccoli")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofVanilla("minecraft:cooked_beef"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("beef_potstickers"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofSlimefun(GastroIds.id("soy_sauce")), RecipeIngredient.ofVanilla("minecraft:beef")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("beef_stew"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofVanilla("minecraft:beef"), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("beef_udon"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofSlimefun(GastroIds.id("soy_sauce")), RecipeIngredient.ofVanilla("minecraft:beef")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("beer"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofSlimefun(GastroIds.id("barley"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("blueberry_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("blueberry")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("breakfast_sandwich"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("fried_egg")), RecipeIngredient.ofSlimefun(GastroIds.id("fried_egg")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofVanilla("minecraft:cooked_porkchop")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("broccoli_chowder"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("broccoli")), RecipeIngredient.ofSlimefun(GastroIds.id("shrimp")), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("bubble_milk_tea"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("brown_sugar")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tea_leaf")), RecipeIngredient.ofSlimefun(GastroIds.id("tapioca_pearls")), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("butter_chicken"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("garlic")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tomato")), RecipeIngredient.ofSlimefun(GastroIds.id("chili_pepper")), RecipeIngredient.ofSlimefun(GastroIds.id("cumin_seeds")), RecipeIngredient.ofSlimefun(GastroIds.id("turmeric_powder")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:chicken")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("butter_chicken_with_naan_bread"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("cilantro")), RecipeIngredient.ofSlimefun(GastroIds.id("butter_chicken")), RecipeIngredient.ofSlimefun(GastroIds.id("naan_bread"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("caesar_salad"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("bacon")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("lettuce")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("cheese"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("california_roll"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("avocado")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("crab")), RecipeIngredient.ofSlimefun(GastroIds.id("cucumber")), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("candy_apple"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofVanilla("minecraft:apple"), RecipeIngredient.ofVanilla("minecraft:honey_bottle"), RecipeIngredient.ofVanilla("minecraft:stick")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cantaloupe_bubble_tea"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tea_leaf")), RecipeIngredient.ofSlimefun(GastroIds.id("cantaloupe")), RecipeIngredient.ofSlimefun(GastroIds.id("lychee")), RecipeIngredient.ofSlimefun(GastroIds.id("tapioca_pearls"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("caramel"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:sugar")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("caramel_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("caramel")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("carrot_muffin"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("carrot_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cherry_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("cherry")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_and_quinoa_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofSlimefun(GastroIds.id("quinoa")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:chicken"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_barley_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("barley")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:chicken"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_noodle_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:chicken"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_noodle_soup_with_bok_choy"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("bok_choy")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:chicken"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_pesto_pasta"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:chicken"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("cheese"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_potstickers"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofSlimefun(GastroIds.id("soy_sauce")), RecipeIngredient.ofVanilla("minecraft:chicken")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_ravioli"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tomato")), RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:chicken"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("cheese"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:chicken"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chicken_udon"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofSlimefun(GastroIds.id("soy_sauce")), RecipeIngredient.ofVanilla("minecraft:chicken")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chocolate_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofVanilla("minecraft:cocoa_beans"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chocolate_truffle"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("truffle")), RecipeIngredient.ofVanilla("minecraft:cocoa_beans")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chorus_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofVanilla("minecraft:chorus_fruit"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("chorus_pie"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:chorus_fruit"), RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:sugar")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("clam_stew"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofSlimefun(GastroIds.id("clam")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("coconut_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("coconut")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("congee"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("rice")), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_bass"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_bass"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_carp"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_carp"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_chevon"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_chevon"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_eel"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_eel"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_mackerel"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_mackerel"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_pike"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_pike"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_rice"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("rice"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_squid"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_squid"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_trout"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_trout"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_tuna"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_tuna"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cooked_turkey"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("raw_turkey"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cookie_dough_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("corn_chowder"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("corn")), RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("shrimp")), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cowberry_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("cowberry")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("crab_hotpot"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("crab")), RecipeIngredient.ofSlimefun(GastroIds.id("enoki_mushrooms")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofSlimefun(GastroIds.id("king_oyster_mushroom")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cranberry_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("cranberry")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cranberry_muffin"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("cranberry")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cream_of_asparagus_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("asparagus")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cream_of_broccoli_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("broccoli")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cream_of_cauliflower_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cauliflower")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("cream_of_mushroom_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("button_mushroom")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("curry_rice"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("curry_leaf")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:cooked_beef"), RecipeIngredient.ofVanilla("minecraft:potato")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("custard"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("custard_buns"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("custard")), RecipeIngredient.ofSlimefun(GastroIds.id("dough"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("donut"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:pink_dye"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("double_chocolate_muffin"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:cocoa_beans"), RecipeIngredient.ofVanilla("minecraft:cocoa_beans"), RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("dough"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofVanilla("minecraft:potion"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("wheat_flour"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("dynamite_roll"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("avocado")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cucumber")), RecipeIngredient.ofSlimefun(GastroIds.id("tempura_shrimp")), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("egg_salad_sandwich"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("lettuce")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("mayo")), RecipeIngredient.ofSlimefun(GastroIds.id("scrambled_eggs")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofSlimefun(GastroIds.id("toast"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("enchanted_glistering_melon_slice"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofVanilla("minecraft:melon_slice"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("enchanted_golden_carrot"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("gold_24k_block"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("fiddlehead_salad"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("asparagus")), RecipeIngredient.ofSlimefun(GastroIds.id("fiddleheads")), RecipeIngredient.ofSlimefun(GastroIds.id("mint"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("fish_and_chips"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:cod"), RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("salt"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("fried_egg"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:egg")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("fried_shrimp"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("shrimp"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("glowing_squid_ink_pasta"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:glow_ink_sac"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("cheese"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("golden_chocolate_donut"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:cocoa_beans"), RecipeIngredient.ofVanilla("minecraft:honey_bottle"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("greek_salad"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("onion")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tomato")), RecipeIngredient.ofSlimefun(GastroIds.id("cucumber")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("cheese"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("green_tea_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tea_leaf")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("ground_beef"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_beef")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("guardian_fin_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("guardian_fin")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("ham_and_split_pea_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("onion")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:porkchop"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("ham_sandwich"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("lettuce")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("mayo")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofVanilla("minecraft:cooked_porkchop")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("hard_boiled_egg"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("honey_dip_donut"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:honey_bottle"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("honeydew_melon_bubble_tea"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tea_leaf")), RecipeIngredient.ofSlimefun(GastroIds.id("honeydew_melon")), RecipeIngredient.ofSlimefun(GastroIds.id("lychee")), RecipeIngredient.ofSlimefun(GastroIds.id("tapioca_pearls"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("kappa_roll"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("avocado")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cucumber")), RecipeIngredient.ofSlimefun(GastroIds.id("cucumber")), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("ketchup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tomato")), RecipeIngredient.ofVanilla("minecraft:sugar")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("lemon_shaved_ice"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("lemon")), RecipeIngredient.ofVanilla("minecraft:ice")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("lemon_tart"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("lemon")), RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:sugar")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("lentil_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofSlimefun(GastroIds.id("lentils")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("marmalade"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("orange")), RecipeIngredient.ofVanilla("minecraft:sugar")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("marmalade_sandwich"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("marmalade")), RecipeIngredient.ofSlimefun(GastroIds.id("marmalade")), RecipeIngredient.ofSlimefun(GastroIds.id("marmalade")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofSlimefun(GastroIds.id("toast"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("mashed_potatoes"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("mashed_turnips"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("turnip")), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("mint_chocolate_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("mint")), RecipeIngredient.ofVanilla("minecraft:cocoa_beans"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("miso"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("rice")), RecipeIngredient.ofSlimefun(GastroIds.id("soybeans")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("salt"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("miso_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("miso")), RecipeIngredient.ofVanilla("minecraft:kelp"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("mushroom_barley_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("barley")), RecipeIngredient.ofSlimefun(GastroIds.id("button_mushroom")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("mushroom_ravioli"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tomato")), RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("button_mushroom")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("cheese"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("naan_bread"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("oatmeal"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("oats")), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("orange_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("orange")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("pan_seared_salmon"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:salmon")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("pbj_sandwich"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("peanut_butter")), RecipeIngredient.ofSlimefun(GastroIds.id("peanut_butter")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofVanilla("minecraft:apple")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("peach_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("peach")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("peanut_butter"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("peanuts"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("peanut_butter_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("peanut_butter")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("peanut_glutinous_rice_balls"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("peanuts")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("pierogies"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("pineapple_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("pineapple")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("popped_sorghum"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("sorghum"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("potato_chowder"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("shrimp")), RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("pulled_pork"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_porkchop")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("raisin_muffin"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("grape")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("raspberry_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("raspberry")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("red_bean_buns"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("red_bean_paste"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("red_bean_glutinous_rice_balls"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("red_bean_paste")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("red_bean_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("red_bean_paste")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("red_bean_paste"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("red_beans"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("red_wine"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("grape")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("rice_ball"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofVanilla("minecraft:dried_kelp")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("rice_omelette"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("ketchup")), RecipeIngredient.ofVanilla("minecraft:egg")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("rice_wine"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofSlimefun(GastroIds.id("rice"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("roast_beef_sandwich"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("fried_egg")), RecipeIngredient.ofSlimefun(GastroIds.id("fried_egg")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofVanilla("minecraft:cooked_beef")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("rum"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofVanilla("minecraft:sugar")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("rye_flour"), Machines.GRAIN_MILL_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("rye"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("salmon_chowder"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("shrimp")), RecipeIngredient.ofVanilla("minecraft:salmon"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("salmon_roe_sushi_roll"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("salmon_roe")), RecipeIngredient.ofSlimefun(GastroIds.id("salmon_roe")), RecipeIngredient.ofSlimefun(GastroIds.id("salmon_roe")), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("scrambled_eggs"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:egg")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("sesame_glutinous_rice_balls"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("sesame_seeds")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("shaved_ice"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofVanilla("minecraft:ice")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("shrimp_dumplings"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofSlimefun(GastroIds.id("shrimp"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("shrimp_fried_rice"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("corn")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofSlimefun(GastroIds.id("shrimp")), RecipeIngredient.ofVanilla("minecraft:carrot")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("sorghum_flour"), Machines.GRAIN_MILL_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("sorghum"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("soy_sauce"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("soybeans"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("split_pea_soup"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("onion")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("squid_ink_pasta"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("basil")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:ink_sac"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("cheese"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("stir_fry_noodles"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("broccoli")), RecipeIngredient.ofSlimefun(GastroIds.id("button_mushroom")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofVanilla("minecraft:chicken")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("strawberry_cheesecake"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("strawberry")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("cheese"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("strawberry_cupcake"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("strawberry")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("butter"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("strawberry_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("strawberry")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("strawberry_shaved_ice"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("strawberry")), RecipeIngredient.ofVanilla("minecraft:ice")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("taiyaki"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("red_bean_paste")), RecipeIngredient.ofVanilla("minecraft:sugar")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("tapioca_pearls"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("tapioca_starch")), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("tapioca_starch"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cassava"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("tempura_broccoli"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("broccoli")), RecipeIngredient.ofVanilla("minecraft:bread")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("tempura_shrimp"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("shrimp")), RecipeIngredient.ofVanilla("minecraft:bread")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("tempura_shrimp_roll"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_rice")), RecipeIngredient.ofSlimefun(GastroIds.id("tempura_shrimp")), RecipeIngredient.ofSlimefun(GastroIds.id("tempura_shrimp")), RecipeIngredient.ofSlimefun(GastroIds.id("tempura_shrimp")), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp"), RecipeIngredient.ofVanilla("minecraft:dried_kelp")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("toast"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:bread")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("tofu"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("soybeans")), RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("tuna_casserole"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("cream_of_mushroom_soup")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("peas")), RecipeIngredient.ofSlimefun(GastroIds.id("raw_tuna"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("tuna_sandwich"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("lettuce")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("mayo")), RecipeIngredient.ofSlimefun(GastroIds.id("cooked_tuna")), RecipeIngredient.ofSlimefun(GastroIds.id("toast")), RecipeIngredient.ofSlimefun(GastroIds.id("toast"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("turkey_roast"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("brussles_sprouts")), RecipeIngredient.ofSlimefun(GastroIds.id("mashed_potatoes")), RecipeIngredient.ofSlimefun(GastroIds.id("raw_turkey"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("turmeric_powder"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("turmeric"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("v7"), Machines.CULINARY_WORKBENCH_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("lettuce")), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("tomato")), RecipeIngredient.ofSlimefun(GastroIds.id("celery")), RecipeIngredient.ofSlimefun(GastroIds.id("parsley")), RecipeIngredient.ofSlimefun(GastroIds.id("spinach")), RecipeIngredient.ofVanilla("minecraft:beetroot"), RecipeIngredient.ofVanilla("minecraft:carrot")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("vanilla_ice_cream"), Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("vanilla_beans")), RecipeIngredient.ofVanilla("minecraft:sugar"), RecipeIngredient.ofVanilla("minecraft:water_bucket"), RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("heavy_cream"))));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("vegetable_udon"), Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofSlimefun(GastroIds.id("broccoli")), RecipeIngredient.ofSlimefun(GastroIds.id("dough")), RecipeIngredient.ofSlimefun(GastroIds.id("green_onion")), RecipeIngredient.ofSlimefun(GastroIds.id("soy_sauce")), RecipeIngredient.ofVanilla("minecraft:carrot")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("vodka"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofVanilla("minecraft:potato")));
        recipes.register(SlimefunRecipe.ofIngredients(GastroIds.id("whiskey"), Machines.FERMENTER_TYPE, RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("yeast")), RecipeIngredient.ofSlimefun(GastroIds.id("rye"))));
    }

    public static boolean definesStationRecipe(String resultPath) {
        return UPSTREAM_STATION_RESULTS.contains(resultPath);
    }

    private static final java.util.Set<String> UPSTREAM_STATION_RESULTS = java.util.Set.of(
            "apple_bubble_tea",
            "apple_cider",
            "avocado_toast",
            "bacon_pierogies",
            "baked_beans",
            "baked_beans_and_toast",
            "banana_shaved_ice",
            "barley_flour",
            "barley_porridge",
            "bbq_chicken",
            "bbq_mutton",
            "bbq_pork",
            "bbq_steak",
            "beef_and_lentil_soup",
            "beef_barley_soup",
            "beef_potstickers",
            "beef_stew",
            "beef_udon",
            "beer",
            "blueberry_ice_cream",
            "breakfast_sandwich",
            "broccoli_chowder",
            "bubble_milk_tea",
            "butter_chicken",
            "butter_chicken_with_naan_bread",
            "caesar_salad",
            "california_roll",
            "candy_apple",
            "cantaloupe_bubble_tea",
            "caramel",
            "caramel_ice_cream",
            "carrot_muffin",
            "carrot_soup",
            "cherry_ice_cream",
            "chicken_and_quinoa_soup",
            "chicken_barley_soup",
            "chicken_noodle_soup",
            "chicken_noodle_soup_with_bok_choy",
            "chicken_pesto_pasta",
            "chicken_potstickers",
            "chicken_ravioli",
            "chicken_soup",
            "chicken_udon",
            "chocolate_ice_cream",
            "chocolate_truffle",
            "chorus_ice_cream",
            "chorus_pie",
            "clam_stew",
            "coconut_ice_cream",
            "congee",
            "cooked_bass",
            "cooked_carp",
            "cooked_chevon",
            "cooked_eel",
            "cooked_mackerel",
            "cooked_pike",
            "cooked_rice",
            "cooked_squid",
            "cooked_trout",
            "cooked_tuna",
            "cooked_turkey",
            "cookie_dough_ice_cream",
            "corn_chowder",
            "cowberry_ice_cream",
            "crab_hotpot",
            "cranberry_ice_cream",
            "cranberry_muffin",
            "cream_of_asparagus_soup",
            "cream_of_broccoli_soup",
            "cream_of_cauliflower_soup",
            "cream_of_mushroom_soup",
            "curry_rice",
            "custard",
            "custard_buns",
            "donut",
            "double_chocolate_muffin",
            "dough",
            "dynamite_roll",
            "egg_salad_sandwich",
            "enchanted_glistering_melon_slice",
            "enchanted_golden_carrot",
            "fiddlehead_salad",
            "fish_and_chips",
            "fried_egg",
            "fried_shrimp",
            "glowing_squid_ink_pasta",
            "golden_chocolate_donut",
            "greek_salad",
            "green_tea_ice_cream",
            "ground_beef",
            "guardian_fin_soup",
            "ham_and_split_pea_soup",
            "ham_sandwich",
            "hard_boiled_egg",
            "honey_dip_donut",
            "honeydew_melon_bubble_tea",
            "kappa_roll",
            "ketchup",
            "lemon_shaved_ice",
            "lemon_tart",
            "lentil_soup",
            "marmalade",
            "marmalade_sandwich",
            "mashed_potatoes",
            "mashed_turnips",
            "mint_chocolate_ice_cream",
            "miso",
            "miso_soup",
            "mushroom_barley_soup",
            "mushroom_ravioli",
            "naan_bread",
            "oatmeal",
            "orange_ice_cream",
            "pan_seared_salmon",
            "pbj_sandwich",
            "peach_ice_cream",
            "peanut_butter",
            "peanut_butter_ice_cream",
            "peanut_glutinous_rice_balls",
            "pierogies",
            "pineapple_ice_cream",
            "popped_sorghum",
            "potato_chowder",
            "pulled_pork",
            "raisin_muffin",
            "raspberry_ice_cream",
            "red_bean_buns",
            "red_bean_glutinous_rice_balls",
            "red_bean_ice_cream",
            "red_bean_paste",
            "red_wine",
            "rice_ball",
            "rice_omelette",
            "rice_wine",
            "roast_beef_sandwich",
            "rum",
            "rye_flour",
            "salmon_chowder",
            "salmon_roe_sushi_roll",
            "scrambled_eggs",
            "sesame_glutinous_rice_balls",
            "shaved_ice",
            "shrimp_dumplings",
            "shrimp_fried_rice",
            "sorghum_flour",
            "soy_sauce",
            "split_pea_soup",
            "squid_ink_pasta",
            "stir_fry_noodles",
            "strawberry_cheesecake",
            "strawberry_cupcake",
            "strawberry_ice_cream",
            "strawberry_shaved_ice",
            "taiyaki",
            "tapioca_pearls",
            "tapioca_starch",
            "tempura_broccoli",
            "tempura_shrimp",
            "tempura_shrimp_roll",
            "toast",
            "tofu",
            "tuna_casserole",
            "tuna_sandwich",
            "turkey_roast",
            "turmeric_powder",
            "v7",
            "vanilla_ice_cream",
            "vegetable_udon",
            "vodka",
            "whiskey"
    );

    public static final int UPSTREAM_STATION_RECIPE_COUNT = 170;
}
