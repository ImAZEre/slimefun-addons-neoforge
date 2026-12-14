package io.github.imazere.gastronomicon.items;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Workstation recipes generated from upstream ItemSetup (SchnTgaiSpock/Gastronomicon).
 * Tools are omitted from ingredient lists (checked via GastroRecipeMeta); containers
 * are consumed inputs. Shapeless flattening matches core RecipeMatcher.
 */
public final class GastroUpstreamRecipes {
    private GastroUpstreamRecipes() {}

    public static void register(RecipeRegistry recipes) {
        add(recipes, Crops.COOKED_CHEVON, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_CHEVON));
        add(recipes, Crops.COOKED_SQUID, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_SQUID));
        add(recipes, Crops.COOKED_MACKEREL, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_MACKEREL));
        add(recipes, Crops.COOKED_EEL, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_EEL));
        add(recipes, Crops.COOKED_TROUT, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_TROUT));
        add(recipes, Crops.COOKED_BASS, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_BASS));
        add(recipes, Crops.COOKED_CARP, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_CARP));
        add(recipes, Crops.COOKED_PIKE, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_PIKE));
        add(recipes, Crops.COOKED_TUNA, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_TUNA));
        add(recipes, Crops.COOKED_TURKEY, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_TURKEY));
        add(recipes, RemainingDishes.COOKED_RICE, Machines.MULTI_STOVE_TYPE, g(RemainingDishes.RICE));
        add(recipes, Foods.BARLEY_FLOUR, Machines.GRAIN_MILL_TYPE, g(Crops.BARLEY));
        add(recipes, Foods.SORGHUM_FLOUR, Machines.GRAIN_MILL_TYPE, g(Crops.SORGHUM));
        add(recipes, Foods.RYE_FLOUR, Machines.GRAIN_MILL_TYPE, g(Crops.RYE));
        add(recipes, Materials.DOUGH, Machines.CULINARY_WORKBENCH_TYPE, s("wheat_flour"), v("minecraft:potion"));
        add(recipes, Foods.TOAST, Machines.MULTI_STOVE_TYPE, v("minecraft:bread"));
        add(recipes, Foods.NAAN_BREAD, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH));
        add(recipes, Foods.PEANUT_BUTTER, Machines.MULTI_STOVE_TYPE, g(Crops.PEANUTS));
        add(recipes, Foods.FRIED_EGG, Machines.MULTI_STOVE_TYPE, v("minecraft:egg"));
        add(recipes, Foods.HARD_BOILED_EGG, Machines.MULTI_STOVE_TYPE, v("minecraft:egg"), v("minecraft:water_bucket"));
        add(recipes, Foods.SCRAMBLED_EGGS, Machines.MULTI_STOVE_TYPE, v("minecraft:egg"));
        add(recipes, Foods.CUSTARD, Machines.MULTI_STOVE_TYPE, v("minecraft:egg"), v("minecraft:milk_bucket"), v("minecraft:sugar"));
        add(recipes, Foods.CARAMEL, Machines.MULTI_STOVE_TYPE, v("minecraft:sugar"));
        add(recipes, Foods.MARMALADE, Machines.MULTI_STOVE_TYPE, x("orange"), v("minecraft:sugar"), v("minecraft:potion"));
        add(recipes, Foods.KETCHUP, Machines.MULTI_STOVE_TYPE, x("tomato"), v("minecraft:sugar"), v("minecraft:potion"));
        add(recipes, Foods.PULLED_PORK, Machines.CULINARY_WORKBENCH_TYPE, v("minecraft:cooked_porkchop"));
        add(recipes, Foods.GROUND_BEEF, Machines.CULINARY_WORKBENCH_TYPE, v("minecraft:cooked_beef"));
        add(recipes, Foods.BAKED_BEANS, Machines.MULTI_STOVE_TYPE, g(Crops.BEANS));
        add(recipes, Foods.MISO, Machines.FERMENTER_TYPE, g(Crops.SOYBEANS), s("salt"), g(RemainingDishes.RICE));
        add(recipes, Foods.TOFU, Machines.MULTI_STOVE_TYPE, g(Crops.SOYBEANS), v("minecraft:water_bucket"));
        add(recipes, Foods.SOY_SAUCE, Machines.FERMENTER_TYPE, g(Crops.SOYBEANS));
        add(recipes, Foods.TURMERIC_POWDER, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.TURMERIC));
        add(recipes, Foods.RED_BEAN_PASTE, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.RED_BEANS));
        add(recipes, Foods.TAPIOCA_STARCH, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.CASSAVA));
        add(recipes, Foods.TAPIOCA_PEARLS, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TAPIOCA_STARCH), v("minecraft:water_bucket"));
        add(recipes, Foods.PBJ_SANDWICH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TOAST), g(Foods.PEANUT_BUTTER), v("minecraft:apple"), g(Foods.PEANUT_BUTTER), g(Foods.TOAST));
        add(recipes, Foods.MARMALADE_SANDWICH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TOAST), g(Foods.MARMALADE), g(Foods.MARMALADE), g(Foods.MARMALADE), g(Foods.TOAST));
        add(recipes, Foods.BAKED_BEANS_AND_TOAST, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.BAKED_BEANS), g(Foods.TOAST));
        add(recipes, Foods.AVOCADO_TOAST, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.AVOCADO), g(Foods.TOAST));
        add(recipes, Foods.TUNA_SANDWICH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TOAST), g(Crops.COOKED_TUNA), x("lettuce"), x("mayo"), g(Foods.TOAST));
        add(recipes, Foods.BREAKFAST_SANDWICH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TOAST), g(Foods.FRIED_EGG), v("minecraft:cooked_porkchop"), g(Foods.FRIED_EGG), g(Foods.TOAST));
        add(recipes, Foods.HAM_SANDWICH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TOAST), x("lettuce"), v("minecraft:cooked_porkchop"), x("mayo"), g(Foods.TOAST));
        add(recipes, Foods.ROAST_BEEF_SANDWICH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TOAST), g(Foods.FRIED_EGG), v("minecraft:cooked_beef"), g(Foods.FRIED_EGG), g(Foods.TOAST));
        add(recipes, Foods.EGG_SALAD_SANDWICH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TOAST), x("lettuce"), g(Foods.SCRAMBLED_EGGS), x("mayo"), g(Foods.TOAST));
        add(recipes, Foods.GREEK_SALAD, Machines.CULINARY_WORKBENCH_TYPE, x("tomato"), g(Crops.CUCUMBER), x("onion"), s("cheese"), v("minecraft:bowl"));
        add(recipes, Foods.CAESAR_SALAD, Machines.CULINARY_WORKBENCH_TYPE, x("lettuce"), g(Foods.TOAST), x("bacon"), s("cheese"), v("minecraft:bowl"));
        add(recipes, Foods.FIDDLEHEAD_SALAD, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.FIDDLEHEADS), g(Crops.MINT), g(Crops.ASPARAGUS), v("minecraft:bowl"));
        add(recipes, Foods.PAN_SEARED_SALMON, Machines.MULTI_STOVE_TYPE, v("minecraft:salmon"));
        add(recipes, Foods.FRIED_SHRIMP, Machines.MULTI_STOVE_TYPE, g(Crops.SHRIMP));
        add(recipes, Foods.TEMPURA_SHRIMP, Machines.MULTI_STOVE_TYPE, g(Crops.SHRIMP), v("minecraft:bread"));
        add(recipes, Foods.TEMPURA_BROCCOLI, Machines.MULTI_STOVE_TYPE, g(Crops.BROCCOLI), v("minecraft:bread"));
        add(recipes, Foods.CHICKEN_PESTO_PASTA, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Crops.BASIL), v("minecraft:chicken"), s("cheese"), v("minecraft:water_bucket"), v("minecraft:bowl"));
        add(recipes, Foods.SQUID_INK_PASTA, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Crops.BASIL), v("minecraft:ink_sac"), s("cheese"), v("minecraft:water_bucket"), v("minecraft:bowl"));
        add(recipes, Foods.GLOWING_SQUID_INK_PASTA, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Crops.BASIL), v("minecraft:glow_ink_sac"), s("cheese"), v("minecraft:water_bucket"), v("minecraft:bowl"));
        add(recipes, Foods.TUNA_CASSEROLE, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Crops.RAW_TUNA), g(Foods.CREAM_OF_MUSHROOM_SOUP), g(Crops.PEAS));
        add(recipes, Foods.CHICKEN_RAVIOLI, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Crops.BASIL), v("minecraft:chicken"), s("cheese"), x("tomato"), v("minecraft:water_bucket"), v("minecraft:bowl"));
        add(recipes, Foods.MUSHROOM_RAVIOLI, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Crops.BASIL), g(Crops.BUTTON_MUSHROOM), s("cheese"), x("tomato"), v("minecraft:water_bucket"), v("minecraft:bowl"));
        add(recipes, Foods.OATMEAL, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(Crops.OATS), v("minecraft:bowl"));
        add(recipes, Foods.BARLEY_PORRIDGE, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(Crops.BARLEY), v("minecraft:bowl"));
        add(recipes, Foods.CONGEE, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(RemainingDishes.RICE), v("minecraft:bowl"));
        add(recipes, Foods.CHICKEN_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:chicken"), v("minecraft:carrot"), g(Crops.PEAS), v("minecraft:bowl"));
        add(recipes, Foods.CHICKEN_AND_QUINOA_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:chicken"), v("minecraft:carrot"), g(Crops.PEAS), g(Crops.QUINOA), v("minecraft:bowl"));
        add(recipes, Foods.CHICKEN_NOODLE_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:chicken"), v("minecraft:carrot"), g(Crops.PEAS), g(Materials.DOUGH), v("minecraft:bowl"));
        add(recipes, Foods.CHICKEN_NOODLE_SOUP_WITH_BOK_CHOY, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:chicken"), v("minecraft:carrot"), g(Crops.PEAS), g(Materials.DOUGH), g(Crops.BOK_CHOY), v("minecraft:bowl"));
        add(recipes, Foods.SPLIT_PEA_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:carrot"), g(Crops.PEAS), x("onion"), v("minecraft:bowl"));
        add(recipes, Foods.HAM_AND_SPLIT_PEA_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:carrot"), g(Crops.PEAS), x("onion"), v("minecraft:porkchop"), v("minecraft:bowl"));
        add(recipes, Foods.LENTIL_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:carrot"), g(Crops.LENTILS), g(Crops.CELERY), g(Crops.BASIL), v("minecraft:bowl"));
        add(recipes, Foods.BEEF_AND_LENTIL_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:carrot"), g(Crops.LENTILS), g(Crops.CELERY), g(Crops.BASIL), v("minecraft:beef"), v("minecraft:bowl"));
        add(recipes, Foods.CARROT_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:carrot"), v("minecraft:potato"), g(Crops.PEAS), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, Foods.MUSHROOM_BARLEY_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(Crops.BARLEY), g(Crops.BUTTON_MUSHROOM), g(Crops.PEAS), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, Foods.CHICKEN_BARLEY_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(Crops.BARLEY), v("minecraft:chicken"), g(Crops.PEAS), v("minecraft:carrot"), v("minecraft:bowl"));
        add(recipes, Foods.BEEF_BARLEY_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(Crops.BARLEY), v("minecraft:cooked_beef"), g(Crops.BROCCOLI), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, Foods.CREAM_OF_MUSHROOM_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), s("butter"), g(Crops.BUTTON_MUSHROOM), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, Foods.CREAM_OF_BROCCOLI_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), s("butter"), g(Crops.BROCCOLI), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, RemainingDishes.CREAM_OF_ASPARAGUS_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), s("butter"), g(Crops.ASPARAGUS), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, RemainingDishes.CREAM_OF_CAULIFLOWER_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), s("butter"), g(Crops.CAULIFLOWER), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, RemainingDishes.MISO_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:kelp"), g(Foods.MISO), v("minecraft:bowl"));
        add(recipes, RemainingDishes.GUARDIAN_FIN_SOUP, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:carrot"), g(Crops.PEAS), g(Crops.GUARDIAN_FIN), v("minecraft:bowl"));
        add(recipes, RemainingDishes.BROCCOLI_CHOWDER, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), g(Crops.SHRIMP), g(Crops.BASIL), g(Crops.BROCCOLI), v("minecraft:bowl"));
        add(recipes, RemainingDishes.SALMON_CHOWDER, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), g(Crops.SHRIMP), g(Crops.BASIL), v("minecraft:salmon"), v("minecraft:bowl"));
        add(recipes, RemainingDishes.POTATO_CHOWDER, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), g(Crops.SHRIMP), g(Crops.BASIL), v("minecraft:potato"), v("minecraft:bowl"));
        add(recipes, RemainingDishes.CORN_CHOWDER, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), g(Crops.SHRIMP), g(Crops.BASIL), x("corn"), v("minecraft:bowl"));
        add(recipes, RemainingDishes.BEEF_STEW, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:potato"), v("minecraft:carrot"), v("minecraft:beef"), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, RemainingDishes.CLAM_STEW, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), v("minecraft:potato"), v("minecraft:carrot"), g(Crops.CLAM), g(Crops.CELERY), v("minecraft:bowl"));
        add(recipes, RemainingDishes.CRAB_HOTPOT, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(Crops.ENOKI_MUSHROOMS), g(Crops.KING_OYSTER_MUSHROOM), v("minecraft:carrot"), g(Crops.CRAB), v("minecraft:egg"), g(Crops.GREEN_ONION), v("minecraft:bowl"));
        add(recipes, RemainingDishes.BBQ_STEAK, Machines.MULTI_STOVE_TYPE, x("bbq_sauce"), v("minecraft:beef"));
        add(recipes, RemainingDishes.BBQ_PORK, Machines.MULTI_STOVE_TYPE, x("bbq_sauce"), v("minecraft:porkchop"));
        add(recipes, RemainingDishes.BBQ_CHICKEN, Machines.MULTI_STOVE_TYPE, x("bbq_sauce"), v("minecraft:chicken"));
        add(recipes, RemainingDishes.BBQ_MUTTON, Machines.MULTI_STOVE_TYPE, x("bbq_sauce"), v("minecraft:mutton"));
        add(recipes, RemainingDishes.BUTTER_CHICKEN, Machines.MULTI_STOVE_TYPE, v("minecraft:chicken"), v("minecraft:carrot"), g(Foods.TURMERIC_POWDER), x("garlic"), x("tomato"), g(Crops.CUMIN_SEEDS), g(Crops.CHILI_PEPPER), v("minecraft:bowl"));
        add(recipes, RemainingDishes.BUTTER_CHICKEN_WITH_NAAN_BREAD, Machines.CULINARY_WORKBENCH_TYPE, g(RemainingDishes.BUTTER_CHICKEN), x("cilantro"), g(Foods.NAAN_BREAD));
        add(recipes, RemainingDishes.SHRIMP_FRIED_RICE, Machines.MULTI_STOVE_TYPE, g(Crops.SHRIMP), g(RemainingDishes.COOKED_RICE), v("minecraft:carrot"), g(Crops.PEAS), x("corn"), g(Crops.GREEN_ONION), v("minecraft:bowl"));
        add(recipes, RemainingDishes.CURRY_RICE, Machines.MULTI_STOVE_TYPE, v("minecraft:potato"), g(RemainingDishes.COOKED_RICE), v("minecraft:carrot"), x("curry_leaf"), v("minecraft:cooked_beef"), v("minecraft:bowl"));
        add(recipes, RemainingDishes.RICE_OMELETTE, Machines.MULTI_STOVE_TYPE, g(RemainingDishes.COOKED_RICE), v("minecraft:egg"), g(Foods.KETCHUP), v("minecraft:bowl"));
        add(recipes, RemainingDishes.RICE_BALL, Machines.CULINARY_WORKBENCH_TYPE, g(RemainingDishes.COOKED_RICE), v("minecraft:dried_kelp"));
        add(recipes, RemainingDishes.BEEF_UDON, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), v("minecraft:beef"), g(Foods.SOY_SAUCE), g(Crops.GREEN_ONION), v("minecraft:bowl"));
        add(recipes, RemainingDishes.CHICKEN_UDON, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), v("minecraft:chicken"), g(Foods.SOY_SAUCE), g(Crops.GREEN_ONION), v("minecraft:bowl"));
        add(recipes, RemainingDishes.VEGETABLE_UDON, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Crops.BROCCOLI), v("minecraft:carrot"), g(Foods.SOY_SAUCE), g(Crops.GREEN_ONION), v("minecraft:bowl"));
        add(recipes, RemainingDishes.STIR_FRY_NOODLES, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), v("minecraft:chicken"), g(Crops.BROCCOLI), v("minecraft:carrot"), g(Crops.BUTTON_MUSHROOM), g(Crops.GREEN_ONION), v("minecraft:bowl"));
        add(recipes, RemainingDishes.SHRIMP_DUMPLINGS, Machines.MULTI_STOVE_TYPE, g(RemainingDishes.COOKED_RICE), g(Crops.SHRIMP), g(Crops.GREEN_ONION));
        add(recipes, RemainingDishes.CHICKEN_POTSTICKERS, Machines.MULTI_STOVE_TYPE, v("minecraft:chicken"), g(Materials.DOUGH), g(Foods.SOY_SAUCE), g(Crops.GREEN_ONION));
        add(recipes, RemainingDishes.BEEF_POTSTICKERS, Machines.MULTI_STOVE_TYPE, v("minecraft:beef"), g(Materials.DOUGH), g(Foods.SOY_SAUCE), g(Crops.GREEN_ONION));
        add(recipes, RemainingDishes.PIEROGIES, Machines.MULTI_STOVE_TYPE, v("minecraft:potato"), g(Materials.DOUGH), s("butter"));
        add(recipes, RemainingDishes.BACON_PIEROGIES, Machines.MULTI_STOVE_TYPE, x("bacon"), v("minecraft:potato"), g(Materials.DOUGH), s("butter"));
        add(recipes, RemainingDishes.CUSTARD_BUNS, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Foods.CUSTARD));
        add(recipes, RemainingDishes.RED_BEAN_BUNS, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Foods.RED_BEAN_PASTE));
        add(recipes, RemainingDishes.TAIYAKI, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), g(Foods.RED_BEAN_PASTE), v("minecraft:sugar"));
        add(recipes, RemainingDishes.TEMPURA_SHRIMP_ROLL, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TEMPURA_SHRIMP), g(Foods.TEMPURA_SHRIMP), g(Foods.TEMPURA_SHRIMP), g(RemainingDishes.COOKED_RICE), g(RemainingDishes.COOKED_RICE), g(RemainingDishes.COOKED_RICE), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"));
        add(recipes, RemainingDishes.DYNAMITE_ROLL, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.TEMPURA_SHRIMP), g(Crops.AVOCADO), g(Crops.CUCUMBER), g(RemainingDishes.COOKED_RICE), g(RemainingDishes.COOKED_RICE), g(RemainingDishes.COOKED_RICE), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"));
        add(recipes, RemainingDishes.KAPPA_ROLL, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.CUCUMBER), g(Crops.AVOCADO), g(Crops.CUCUMBER), g(RemainingDishes.COOKED_RICE), g(RemainingDishes.COOKED_RICE), g(RemainingDishes.COOKED_RICE), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"));
        add(recipes, RemainingDishes.CALIFORNIA_ROLL, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.CRAB), g(Crops.AVOCADO), g(Crops.CUCUMBER), g(RemainingDishes.COOKED_RICE), g(RemainingDishes.COOKED_RICE), g(RemainingDishes.COOKED_RICE), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"));
        add(recipes, RemainingDishes.SALMON_ROE_SUSHI_ROLL, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.SALMON_ROE), g(Crops.SALMON_ROE), g(Crops.SALMON_ROE), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"), v("minecraft:dried_kelp"));
        add(recipes, RemainingDishes.RED_BEAN_GLUTINOUS_RICE_BALLS, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(RemainingDishes.COOKED_RICE), g(Foods.RED_BEAN_PASTE), v("minecraft:sugar"));
        add(recipes, RemainingDishes.PEANUT_GLUTINOUS_RICE_BALLS, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(RemainingDishes.COOKED_RICE), g(Crops.PEANUTS), v("minecraft:sugar"));
        add(recipes, RemainingDishes.SESAME_GLUTINOUS_RICE_BALLS, Machines.MULTI_STOVE_TYPE, v("minecraft:water_bucket"), g(RemainingDishes.COOKED_RICE), g(Crops.SESAME_SEEDS), v("minecraft:sugar"));
        add(recipes, RemainingDishes.MASHED_POTATOES, Machines.CULINARY_WORKBENCH_TYPE, v("minecraft:potato"), v("minecraft:milk_bucket"));
        add(recipes, RemainingDishes.MASHED_TURNIPS, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.TURNIP), v("minecraft:milk_bucket"));
        add(recipes, RemainingDishes.FISH_AND_CHIPS, Machines.MULTI_STOVE_TYPE, v("minecraft:cod"), v("minecraft:potato"), s("salt"));
        add(recipes, RemainingDishes.TURKEY_ROAST, Machines.MULTI_STOVE_TYPE, g(Crops.RAW_TURKEY), g(RemainingDishes.MASHED_POTATOES), g(Crops.BRUSSLES_SPROUTS));
        add(recipes, RemainingDishes.CHOCOLATE_TRUFFLE, Machines.CULINARY_WORKBENCH_TYPE, g(Crops.TRUFFLE), v("minecraft:cocoa_beans"));
        add(recipes, RemainingDishes.DOUBLE_CHOCOLATE_MUFFIN, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), v("minecraft:milk_bucket"), s("butter"), v("minecraft:egg"), v("minecraft:sugar"), v("minecraft:cocoa_beans"), v("minecraft:cocoa_beans"));
        add(recipes, RemainingDishes.CARROT_MUFFIN, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), v("minecraft:milk_bucket"), s("butter"), v("minecraft:egg"), v("minecraft:sugar"), v("minecraft:carrot"));
        add(recipes, RemainingDishes.CRANBERRY_MUFFIN, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), v("minecraft:milk_bucket"), s("butter"), v("minecraft:egg"), v("minecraft:sugar"), x("cranberry"));
        add(recipes, RemainingDishes.RAISIN_MUFFIN, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), v("minecraft:milk_bucket"), s("butter"), v("minecraft:egg"), v("minecraft:sugar"), x("grape"));
        add(recipes, RemainingDishes.VANILLA_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), g(Crops.VANILLA_BEANS));
        add(recipes, RemainingDishes.CHOCOLATE_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), v("minecraft:cocoa_beans"));
        add(recipes, RemainingDishes.MINT_CHOCOLATE_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), g(Crops.MINT), v("minecraft:cocoa_beans"));
        add(recipes, RemainingDishes.COOKIE_DOUGH_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), g(Materials.DOUGH));
        add(recipes, RemainingDishes.PEANUT_BUTTER_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), g(Foods.PEANUT_BUTTER));
        add(recipes, RemainingDishes.RED_BEAN_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), g(Foods.RED_BEAN_PASTE));
        add(recipes, RemainingDishes.GREEN_TEA_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("tea_leaf"));
        add(recipes, RemainingDishes.STRAWBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("strawberry"));
        add(recipes, RemainingDishes.BLUEBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("blueberry"));
        add(recipes, RemainingDishes.CRANBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("cranberry"));
        add(recipes, RemainingDishes.COWBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("cowberry"));
        add(recipes, RemainingDishes.COCONUT_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("coconut"));
        add(recipes, RemainingDishes.CHERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("cherry"));
        add(recipes, RemainingDishes.RASPBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("raspberry"));
        add(recipes, RemainingDishes.CARAMEL_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), g(Foods.CARAMEL));
        add(recipes, RemainingDishes.ORANGE_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("orange"));
        add(recipes, RemainingDishes.PEACH_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("peach"));
        add(recipes, RemainingDishes.PINEAPPLE_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), x("pineapple"));
        add(recipes, RemainingDishes.CHORUS_ICE_CREAM, Machines.REFRIGERATOR_TYPE, v("minecraft:milk_bucket"), s("heavy_cream"), v("minecraft:sugar"), v("minecraft:chorus_fruit"));
        add(recipes, RemainingDishes.SHAVED_ICE, Machines.CULINARY_WORKBENCH_TYPE, v("minecraft:ice"), g(Tools.STEEL_BOWL));
        add(recipes, RemainingDishes.STRAWBERRY_SHAVED_ICE, Machines.CULINARY_WORKBENCH_TYPE, v("minecraft:ice"), x("strawberry"), g(Tools.STEEL_BOWL));
        add(recipes, RemainingDishes.BANANA_SHAVED_ICE, Machines.CULINARY_WORKBENCH_TYPE, v("minecraft:ice"), g(Crops.BANANA), g(Tools.STEEL_BOWL));
        add(recipes, RemainingDishes.LEMON_SHAVED_ICE, Machines.CULINARY_WORKBENCH_TYPE, v("minecraft:ice"), x("lemon"), g(Tools.STEEL_BOWL));
        add(recipes, RemainingDishes.CANDY_APPLE, Machines.CULINARY_WORKBENCH_TYPE, v("minecraft:honey_bottle"), v("minecraft:apple"), v("minecraft:stick"));
        add(recipes, RemainingDishes.DONUT, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), x("yeast"), v("minecraft:milk_bucket"), s("butter"), v("minecraft:sugar"), v("minecraft:pink_dye"));
        add(recipes, RemainingDishes.HONEY_DIP_DONUT, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), x("yeast"), v("minecraft:milk_bucket"), s("butter"), v("minecraft:sugar"), v("minecraft:honey_bottle"));
        add(recipes, RemainingDishes.GOLDEN_CHOCOLATE_DONUT, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), x("yeast"), v("minecraft:milk_bucket"), s("butter"), v("minecraft:sugar"), v("minecraft:honey_bottle"), v("minecraft:cocoa_beans"));
        add(recipes, RemainingDishes.STRAWBERRY_CHEESECAKE, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), x("yeast"), v("minecraft:milk_bucket"), s("butter"), v("minecraft:sugar"), s("cheese"), x("strawberry"));
        add(recipes, RemainingDishes.STRAWBERRY_CUPCAKE, Machines.MULTI_STOVE_TYPE, g(Materials.DOUGH), x("yeast"), v("minecraft:milk_bucket"), s("butter"), v("minecraft:sugar"), x("strawberry"));
        add(recipes, RemainingDishes.LEMON_TART, Machines.MULTI_STOVE_TYPE, x("lemon"), v("minecraft:sugar"), v("minecraft:egg"));
        add(recipes, RemainingDishes.CHORUS_PIE, Machines.MULTI_STOVE_TYPE, v("minecraft:chorus_fruit"), v("minecraft:sugar"), v("minecraft:egg"));
        add(recipes, RemainingDishes.POPPED_SORGHUM, Machines.MULTI_STOVE_TYPE, g(Crops.SORGHUM));
        add(recipes, RemainingDishes.ENCHANTED_GOLDEN_CARROT, Machines.CULINARY_WORKBENCH_TYPE, s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), v("minecraft:carrot"));
        add(recipes, RemainingDishes.ENCHANTED_GLISTERING_MELON_SLICE, Machines.CULINARY_WORKBENCH_TYPE, s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), s("gold_24k_block"), v("minecraft:melon_slice"));
        add(recipes, RemainingDishes.V7, Machines.CULINARY_WORKBENCH_TYPE, x("tomato"), v("minecraft:carrot"), g(Crops.CELERY), v("minecraft:beetroot"), x("lettuce"), g(Crops.PARSLEY), g(Crops.SPINACH), s("tin_can"));
        add(recipes, RemainingDishes.BUBBLE_MILK_TEA, Machines.CULINARY_WORKBENCH_TYPE, x("tea_leaf"), v("minecraft:milk_bucket"), x("brown_sugar"), g(Foods.TAPIOCA_PEARLS), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.APPLE_BUBBLE_TEA, Machines.CULINARY_WORKBENCH_TYPE, x("tea_leaf"), v("minecraft:apple"), g(Foods.TAPIOCA_PEARLS), g(Crops.LYCHEE), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.CANTALOUPE_BUBBLE_TEA, Machines.CULINARY_WORKBENCH_TYPE, x("tea_leaf"), g(Crops.CANTALOUPE), g(Foods.TAPIOCA_PEARLS), g(Crops.LYCHEE), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.HONEYDEW_MELON_BUBBLE_TEA, Machines.CULINARY_WORKBENCH_TYPE, x("tea_leaf"), g(Crops.HONEYDEW_MELON), g(Foods.TAPIOCA_PEARLS), g(Crops.LYCHEE), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.RED_WINE, Machines.FERMENTER_TYPE, x("grape"), x("yeast"), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.BEER, Machines.FERMENTER_TYPE, g(Crops.BARLEY), x("yeast"), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.APPLE_CIDER, Machines.FERMENTER_TYPE, v("minecraft:apple"), x("yeast"), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.RICE_WINE, Machines.FERMENTER_TYPE, g(RemainingDishes.RICE), x("yeast"), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.VODKA, Machines.FERMENTER_TYPE, v("minecraft:potato"), x("yeast"), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.RUM, Machines.FERMENTER_TYPE, v("minecraft:sugar"), x("yeast"), v("minecraft:glass_bottle"));
        add(recipes, RemainingDishes.WHISKEY, Machines.FERMENTER_TYPE, g(Crops.RYE), x("yeast"), v("minecraft:glass_bottle"));
        add(recipes, Materials.DOUGH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.BARLEY_FLOUR), v("minecraft:potion"));
        add(recipes, Materials.DOUGH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.RYE_FLOUR), v("minecraft:potion"));
        add(recipes, Materials.DOUGH, Machines.CULINARY_WORKBENCH_TYPE, g(Foods.SORGHUM_FLOUR), v("minecraft:potion"));
        add(recipes, Foods.OATMEAL, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), g(Crops.OATS), v("minecraft:bowl"));
        add(recipes, Foods.BARLEY_PORRIDGE, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), g(Crops.BARLEY), v("minecraft:bowl"));
        add(recipes, Foods.CONGEE, Machines.MULTI_STOVE_TYPE, v("minecraft:milk_bucket"), g(RemainingDishes.RICE), v("minecraft:bowl"));
    }

    private static void add(
            RecipeRegistry recipes, SlimefunItemId result, RecipeType type, RecipeIngredient... ingredients) {
        recipes.register(SlimefunRecipe.ofIngredients(result, type, ingredients));
    }

    private static RecipeIngredient v(String vanillaId) {
        return RecipeIngredient.ofVanilla(vanillaId);
    }

    private static RecipeIngredient s(String path) {
        return RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun(path));
    }

    private static RecipeIngredient x(String path) {
        return RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic(path));
    }

    private static RecipeIngredient g(SlimefunItemId id) {
        return RecipeIngredient.ofSlimefun(id);
    }
}
