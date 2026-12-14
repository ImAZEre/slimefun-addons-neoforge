package io.github.imazere.gastronomicon.items;

import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Processed ingredients and representative cooked dishes. */
public final class Foods {
    public static final SlimefunItemId BARLEY_FLOUR = GastroIds.id("barley_flour");
    public static final SlimefunItemId SORGHUM_FLOUR = GastroIds.id("sorghum_flour");
    public static final SlimefunItemId RYE_FLOUR = GastroIds.id("rye_flour");
    public static final SlimefunItemId TOAST = GastroIds.id("toast");
    public static final SlimefunItemId NAAN_BREAD = GastroIds.id("naan_bread");
    public static final SlimefunItemId PEANUT_BUTTER = GastroIds.id("peanut_butter");
    public static final SlimefunItemId FRIED_EGG = GastroIds.id("fried_egg");
    public static final SlimefunItemId HARD_BOILED_EGG = GastroIds.id("hard_boiled_egg");
    public static final SlimefunItemId SCRAMBLED_EGGS = GastroIds.id("scrambled_eggs");
    public static final SlimefunItemId CUSTARD = GastroIds.id("custard");
    public static final SlimefunItemId CARAMEL = GastroIds.id("caramel");
    public static final SlimefunItemId MARMALADE = GastroIds.id("marmalade");
    public static final SlimefunItemId KETCHUP = GastroIds.id("ketchup");
    public static final SlimefunItemId PULLED_PORK = GastroIds.id("pulled_pork");
    public static final SlimefunItemId GROUND_BEEF = GastroIds.id("ground_beef");
    public static final SlimefunItemId BAKED_BEANS = GastroIds.id("baked_beans");
    public static final SlimefunItemId MISO = GastroIds.id("miso");
    public static final SlimefunItemId TOFU = GastroIds.id("tofu");
    public static final SlimefunItemId SOY_SAUCE = GastroIds.id("soy_sauce");
    public static final SlimefunItemId TURMERIC_POWDER = GastroIds.id("turmeric_powder");
    public static final SlimefunItemId RED_BEAN_PASTE = GastroIds.id("red_bean_paste");
    public static final SlimefunItemId TAPIOCA_STARCH = GastroIds.id("tapioca_starch");
    public static final SlimefunItemId TAPIOCA_PEARLS = GastroIds.id("tapioca_pearls");
    public static final SlimefunItemId PBJ_SANDWICH = GastroIds.id("pbj_sandwich");
    public static final SlimefunItemId MARMALADE_SANDWICH = GastroIds.id("marmalade_sandwich");
    public static final SlimefunItemId BAKED_BEANS_AND_TOAST = GastroIds.id("baked_beans_and_toast");
    public static final SlimefunItemId AVOCADO_TOAST = GastroIds.id("avocado_toast");
    public static final SlimefunItemId TUNA_SANDWICH = GastroIds.id("tuna_sandwich");
    public static final SlimefunItemId BREAKFAST_SANDWICH = GastroIds.id("breakfast_sandwich");
    public static final SlimefunItemId HAM_SANDWICH = GastroIds.id("ham_sandwich");
    public static final SlimefunItemId EGG_SALAD_SANDWICH = GastroIds.id("egg_salad_sandwich");
    public static final SlimefunItemId ROAST_BEEF_SANDWICH = GastroIds.id("roast_beef_sandwich");
    public static final SlimefunItemId GREEK_SALAD = GastroIds.id("greek_salad");
    public static final SlimefunItemId CAESAR_SALAD = GastroIds.id("caesar_salad");
    public static final SlimefunItemId FIDDLEHEAD_SALAD = GastroIds.id("fiddlehead_salad");
    public static final SlimefunItemId PAN_SEARED_SALMON = GastroIds.id("pan_seared_salmon");
    public static final SlimefunItemId FRIED_SHRIMP = GastroIds.id("fried_shrimp");
    public static final SlimefunItemId TEMPURA_SHRIMP = GastroIds.id("tempura_shrimp");
    public static final SlimefunItemId TEMPURA_BROCCOLI = GastroIds.id("tempura_broccoli");
    public static final SlimefunItemId FRIED_CALAMARI = GastroIds.id("fried_calamari");
    public static final SlimefunItemId CHICKEN_PESTO_PASTA = GastroIds.id("chicken_pesto_pasta");
    public static final SlimefunItemId SQUID_INK_PASTA = GastroIds.id("squid_ink_pasta");
    public static final SlimefunItemId GLOWING_SQUID_INK_PASTA = GastroIds.id("glowing_squid_ink_pasta");
    public static final SlimefunItemId TUNA_CASSEROLE = GastroIds.id("tuna_casserole");
    public static final SlimefunItemId CHICKEN_RAVIOLI = GastroIds.id("chicken_ravioli");
    public static final SlimefunItemId MUSHROOM_RAVIOLI = GastroIds.id("mushroom_ravioli");
    public static final SlimefunItemId OATMEAL = GastroIds.id("oatmeal");
    public static final SlimefunItemId BARLEY_PORRIDGE = GastroIds.id("barley_porridge");
    public static final SlimefunItemId CONGEE = GastroIds.id("congee");
    public static final SlimefunItemId CHICKEN_SOUP = GastroIds.id("chicken_soup");
    public static final SlimefunItemId CHICKEN_AND_QUINOA_SOUP = GastroIds.id("chicken_and_quinoa_soup");
    public static final SlimefunItemId CHICKEN_NOODLE_SOUP = GastroIds.id("chicken_noodle_soup");
    public static final SlimefunItemId CHICKEN_NOODLE_SOUP_WITH_BOK_CHOY = GastroIds.id("chicken_noodle_soup_with_bok_choy");
    public static final SlimefunItemId SPLIT_PEA_SOUP = GastroIds.id("split_pea_soup");
    public static final SlimefunItemId HAM_AND_SPLIT_PEA_SOUP = GastroIds.id("ham_and_split_pea_soup");
    public static final SlimefunItemId LENTIL_SOUP = GastroIds.id("lentil_soup");
    public static final SlimefunItemId BEEF_AND_LENTIL_SOUP = GastroIds.id("beef_and_lentil_soup");
    public static final SlimefunItemId CARROT_SOUP = GastroIds.id("carrot_soup");
    public static final SlimefunItemId MUSHROOM_BARLEY_SOUP = GastroIds.id("mushroom_barley_soup");
    public static final SlimefunItemId CHICKEN_BARLEY_SOUP = GastroIds.id("chicken_barley_soup");
    public static final SlimefunItemId BEEF_BARLEY_SOUP = GastroIds.id("beef_barley_soup");
    public static final SlimefunItemId CREAM_OF_MUSHROOM_SOUP = GastroIds.id("cream_of_mushroom_soup");
    public static final SlimefunItemId CREAM_OF_BROCCOLI_SOUP = GastroIds.id("cream_of_broccoli_soup");

    private Foods() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, GastroIds.item(BARLEY_FLOUR, "Barley Flour"));
        bridge.registerBoundItem(items, GastroIds.item(SORGHUM_FLOUR, "Sorghum Flour"));
        bridge.registerBoundItem(items, GastroIds.item(RYE_FLOUR, "Rye Flour"));
        bridge.registerBoundItem(items, GastroIds.item(TOAST, "Toast"));
        bridge.registerBoundItem(items, GastroIds.item(NAAN_BREAD, "Naan Bread"));
        bridge.registerBoundItem(items, GastroIds.item(PEANUT_BUTTER, "Peanut Butter"));
        bridge.registerBoundItem(items, GastroIds.item(FRIED_EGG, "Fried Egg"));
        bridge.registerBoundItem(items, GastroIds.item(HARD_BOILED_EGG, "Hard-boiled Egg"));
        bridge.registerBoundItem(items, GastroIds.item(SCRAMBLED_EGGS, "Scrambled Eggs"));
        bridge.registerBoundItem(items, GastroIds.item(CUSTARD, "Custard"));
        bridge.registerBoundItem(items, GastroIds.item(CARAMEL, "Caramel"));
        bridge.registerBoundItem(items, GastroIds.item(MARMALADE, "Marmalade"));
        bridge.registerBoundItem(items, GastroIds.item(KETCHUP, "Ketchup"));
        bridge.registerBoundItem(items, GastroIds.item(PULLED_PORK, "Pulled Pork"));
        bridge.registerBoundItem(items, GastroIds.item(GROUND_BEEF, "Ground Beef"));
        bridge.registerBoundItem(items, GastroIds.item(BAKED_BEANS, "Baked Beans"));
        bridge.registerBoundItem(items, GastroIds.item(MISO, "Miso"));
        bridge.registerBoundItem(items, GastroIds.item(TOFU, "Tofu"));
        bridge.registerBoundItem(items, GastroIds.item(SOY_SAUCE, "Soy Sauce"));
        bridge.registerBoundItem(items, GastroIds.item(TURMERIC_POWDER, "Turmeric Powder"));
        bridge.registerBoundItem(items, GastroIds.item(RED_BEAN_PASTE, "Red Bean Paste"));
        bridge.registerBoundItem(items, GastroIds.item(TAPIOCA_STARCH, "Tapioca Starch"));
        bridge.registerBoundItem(items, GastroIds.item(TAPIOCA_PEARLS, "Tapioca Pearls"));
        bridge.registerBoundItem(items, GastroIds.item(PBJ_SANDWICH, "PB&J Sandwich"));
        bridge.registerBoundItem(items, GastroIds.item(MARMALADE_SANDWICH, "Marmalade Sandwich"));
        bridge.registerBoundItem(items, GastroIds.item(BAKED_BEANS_AND_TOAST, "Baked Beans and Toast"));
        bridge.registerBoundItem(items, GastroIds.item(AVOCADO_TOAST, "Avocado Toast"));
        bridge.registerBoundItem(items, GastroIds.item(TUNA_SANDWICH, "Tuna Sandwich"));
        bridge.registerBoundItem(items, GastroIds.item(BREAKFAST_SANDWICH, "Breakfast Sandwich"));
        bridge.registerBoundItem(items, GastroIds.item(HAM_SANDWICH, "Ham Sandwich"));
        bridge.registerBoundItem(items, GastroIds.item(EGG_SALAD_SANDWICH, "Egg Salad Sandwich"));
        bridge.registerBoundItem(items, GastroIds.item(ROAST_BEEF_SANDWICH, "Roast Beef Sandwich"));
        bridge.registerBoundItem(items, GastroIds.item(GREEK_SALAD, "Greek Salad"));
        bridge.registerBoundItem(items, GastroIds.item(CAESAR_SALAD, "Caesar Salad"));
        bridge.registerBoundItem(items, GastroIds.item(FIDDLEHEAD_SALAD, "Fiddlehead Salad"));
        bridge.registerBoundItem(items, GastroIds.item(PAN_SEARED_SALMON, "Pan-seared Salmon"));
        bridge.registerBoundItem(items, GastroIds.item(FRIED_SHRIMP, "Fried Shrimp"));
        bridge.registerBoundItem(items, GastroIds.item(TEMPURA_SHRIMP, "Tempura Shrimp"));
        bridge.registerBoundItem(items, GastroIds.item(TEMPURA_BROCCOLI, "Tempura Broccoli"));
        bridge.registerBoundItem(items, GastroIds.item(FRIED_CALAMARI, "Fried Calamari"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_PESTO_PASTA, "Chicken Pesto Pasta"));
        bridge.registerBoundItem(items, GastroIds.item(SQUID_INK_PASTA, "Squid Ink Pasta"));
        bridge.registerBoundItem(items, GastroIds.item(GLOWING_SQUID_INK_PASTA, "Glowing Squid Ink Pasta"));
        bridge.registerBoundItem(items, GastroIds.item(TUNA_CASSEROLE, "Tuna Casserole"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_RAVIOLI, "Chicken Ravioli"));
        bridge.registerBoundItem(items, GastroIds.item(MUSHROOM_RAVIOLI, "Mushroom Ravioli"));
        bridge.registerBoundItem(items, GastroIds.item(OATMEAL, "Oatmeal"));
        bridge.registerBoundItem(items, GastroIds.item(BARLEY_PORRIDGE, "Barley Porridge"));
        bridge.registerBoundItem(items, GastroIds.item(CONGEE, "Congee"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_SOUP, "Chicken Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_AND_QUINOA_SOUP, "Chicken and Quinoa Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_NOODLE_SOUP, "Chicken Noodle Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_NOODLE_SOUP_WITH_BOK_CHOY, "Chicken Noodle Soup w/ Bok Choy"));
        bridge.registerBoundItem(items, GastroIds.item(SPLIT_PEA_SOUP, "Split Pea Soup"));
        bridge.registerBoundItem(items, GastroIds.item(HAM_AND_SPLIT_PEA_SOUP, "Ham and Split Pea Soup"));
        bridge.registerBoundItem(items, GastroIds.item(LENTIL_SOUP, "Lentil Soup"));
        bridge.registerBoundItem(items, GastroIds.item(BEEF_AND_LENTIL_SOUP, "Beef and Lentil Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CARROT_SOUP, "Carrot Soup"));
        bridge.registerBoundItem(items, GastroIds.item(MUSHROOM_BARLEY_SOUP, "Mushroom Barley Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_BARLEY_SOUP, "Chicken Barley Soup"));
        bridge.registerBoundItem(items, GastroIds.item(BEEF_BARLEY_SOUP, "Beef Barley Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CREAM_OF_MUSHROOM_SOUP, "Cream of Mushroom Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CREAM_OF_BROCCOLI_SOUP, "Cream of Broccoli Soup"));
    }


    public static void registerRecipes(RecipeRegistry recipes) {
        // Flours / processed ingredients
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BARLEY_FLOUR, Machines.GRAIN_MILL_TYPE, List.of(Crops.BARLEY)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(SORGHUM_FLOUR, Machines.GRAIN_MILL_TYPE, List.of(Crops.SORGHUM)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(RYE_FLOUR, Machines.GRAIN_MILL_TYPE, List.of(Crops.RYE)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TOAST, Machines.MULTI_STOVE_TYPE, List.of(Materials.BREAD_LOAF)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(NAAN_BREAD, Machines.MULTI_STOVE_TYPE, List.of(Materials.DOUGH, Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(PEANUT_BUTTER, Machines.FERMENTER_TYPE, List.of(Crops.PEANUTS)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                FRIED_EGG, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:egg")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                HARD_BOILED_EGG, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:egg")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                SCRAMBLED_EGGS, Machines.MULTI_STOVE_TYPE,
                RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofSlimefun(Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CUSTARD, Machines.MULTI_STOVE_TYPE,
                RecipeIngredient.ofVanilla("minecraft:egg"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CARAMEL, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:sugar")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                MARMALADE, Machines.MULTI_STOVE_TYPE,
                RecipeIngredient.ofVanilla("minecraft:orange_dye"), RecipeIngredient.ofVanilla("minecraft:sugar")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(KETCHUP, Machines.FERMENTER_TYPE, List.of(Materials.TOMATO)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                PULLED_PORK, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_porkchop")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                GROUND_BEEF, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:beef")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BAKED_BEANS, Machines.MULTI_STOVE_TYPE, List.of(Crops.BEANS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(MISO, Machines.MULTI_STOVE_TYPE, List.of(Crops.SOYBEANS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TOFU, Machines.MULTI_STOVE_TYPE, List.of(Crops.SOYBEANS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(SOY_SAUCE, Machines.FERMENTER_TYPE, List.of(Crops.SOYBEANS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TURMERIC_POWDER, Machines.MULTI_STOVE_TYPE, List.of(Crops.TURMERIC)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(RED_BEAN_PASTE, Machines.MULTI_STOVE_TYPE, List.of(Crops.RED_BEANS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TAPIOCA_STARCH, Machines.MULTI_STOVE_TYPE, List.of(Crops.CASSAVA)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TAPIOCA_PEARLS, Machines.MULTI_STOVE_TYPE, List.of(TAPIOCA_STARCH)));

        // Sandwiches / salads / seafood / pasta / soups
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(PBJ_SANDWICH, Machines.MULTI_STOVE_TYPE, List.of(PEANUT_BUTTER, TOAST, MARMALADE)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(MARMALADE_SANDWICH, Machines.MULTI_STOVE_TYPE, List.of(MARMALADE, TOAST)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BAKED_BEANS_AND_TOAST, Machines.MULTI_STOVE_TYPE, List.of(BAKED_BEANS, TOAST)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(AVOCADO_TOAST, Machines.MULTI_STOVE_TYPE, List.of(Crops.AVOCADO, TOAST)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TUNA_SANDWICH, Machines.MULTI_STOVE_TYPE, List.of(Crops.COOKED_TUNA, TOAST)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BREAKFAST_SANDWICH, Machines.MULTI_STOVE_TYPE, List.of(FRIED_EGG, TOAST, Materials.CHEESE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                HAM_SANDWICH, Machines.MULTI_STOVE_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_porkchop"), RecipeIngredient.ofSlimefun(TOAST)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(EGG_SALAD_SANDWICH, Machines.MULTI_STOVE_TYPE, List.of(HARD_BOILED_EGG, TOAST)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                ROAST_BEEF_SANDWICH, Machines.MULTI_STOVE_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_beef"), RecipeIngredient.ofSlimefun(TOAST)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(GREEK_SALAD, Machines.MULTI_STOVE_TYPE, List.of(Crops.CUCUMBER, Materials.TOMATO, Materials.CHEESE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CAESAR_SALAD, Machines.MULTI_STOVE_TYPE,
                RecipeIngredient.ofSlimefun(Crops.SPINACH), RecipeIngredient.ofSlimefun(Materials.CHEESE)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(FIDDLEHEAD_SALAD, Machines.MULTI_STOVE_TYPE, List.of(Crops.FIDDLEHEADS, Crops.SPINACH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                PAN_SEARED_SALMON, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:salmon")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(FRIED_SHRIMP, Machines.MULTI_STOVE_TYPE, List.of(Crops.SHRIMP)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TEMPURA_SHRIMP, Machines.MULTI_STOVE_TYPE, List.of(Crops.SHRIMP, BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TEMPURA_BROCCOLI, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.BROCCOLI, BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(FRIED_CALAMARI, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.COOKED_SQUID, BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_PESTO_PASTA, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Crops.BASIL),
                RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(SQUID_INK_PASTA, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.RAW_SQUID, Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(GLOWING_SQUID_INK_PASTA, Machines.ELECTRIC_KITCHEN_TYPE, List.of(SQUID_INK_PASTA)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TUNA_CASSEROLE, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.COOKED_TUNA, Materials.CHEESE, Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_RAVIOLI, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(MUSHROOM_RAVIOLI, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.BUTTON_MUSHROOM, Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(OATMEAL, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.OATS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BARLEY_PORRIDGE, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.BARLEY)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CONGEE, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.SORGHUM)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_chicken")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_AND_QUINOA_SOUP, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Crops.QUINOA)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_NOODLE_SOUP, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_NOODLE_SOUP_WITH_BOK_CHOY, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Crops.BOK_CHOY),
                RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(SPLIT_PEA_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.PEAS)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                HAM_AND_SPLIT_PEA_SOUP, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_porkchop"), RecipeIngredient.ofSlimefun(Crops.PEAS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(LENTIL_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.LENTILS)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BEEF_AND_LENTIL_SOUP, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_beef"), RecipeIngredient.ofSlimefun(Crops.LENTILS)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CARROT_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, RecipeIngredient.ofVanilla("minecraft:carrot")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(MUSHROOM_BARLEY_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.BUTTON_MUSHROOM, Crops.BARLEY)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_BARLEY_SOUP, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Crops.BARLEY)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BEEF_BARLEY_SOUP, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_beef"), RecipeIngredient.ofSlimefun(Crops.BARLEY)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CREAM_OF_MUSHROOM_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.BUTTON_MUSHROOM, Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CREAM_OF_BROCCOLI_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.BROCCOLI, Materials.BUTTER)));
    }
}
