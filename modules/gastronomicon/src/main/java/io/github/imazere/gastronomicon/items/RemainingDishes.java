package io.github.imazere.gastronomicon.items;

import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Remaining Gastronomicon dishes/ingredients from upstream GastroStacks (Wave 2 leftovers).
 *
 * <p>Cross-addon fruit flavours (blueberry/cherry/etc.) use vanilla stand-ins when Gastro has no crop.
 */
public final class RemainingDishes {
    public static final int ITEM_COUNT = 98;

    public static final SlimefunItemId RICE = GastroIds.id("rice");
    public static final SlimefunItemId COOKED_RICE = GastroIds.id("cooked_rice");
    public static final SlimefunItemId CHOCOLATE_TRUFFLE = GastroIds.id("chocolate_truffle");
    public static final SlimefunItemId ENCHANTED_GLISTERING_MELON_SLICE = GastroIds.id("enchanted_glistering_melon_slice");
    public static final SlimefunItemId ENCHANTED_GOLDEN_CARROT = GastroIds.id("enchanted_golden_carrot");
    public static final SlimefunItemId APPLE_BUBBLE_TEA = GastroIds.id("apple_bubble_tea");
    public static final SlimefunItemId APPLE_CIDER = GastroIds.id("apple_cider");
    public static final SlimefunItemId BACON_PIEROGIES = GastroIds.id("bacon_pierogies");
    public static final SlimefunItemId BANANA_SHAVED_ICE = GastroIds.id("banana_shaved_ice");
    public static final SlimefunItemId BBQ_CHICKEN = GastroIds.id("bbq_chicken");
    public static final SlimefunItemId BBQ_MUTTON = GastroIds.id("bbq_mutton");
    public static final SlimefunItemId BBQ_PORK = GastroIds.id("bbq_pork");
    public static final SlimefunItemId BBQ_STEAK = GastroIds.id("bbq_steak");
    public static final SlimefunItemId BEEF_POTSTICKERS = GastroIds.id("beef_potstickers");
    public static final SlimefunItemId BEEF_STEW = GastroIds.id("beef_stew");
    public static final SlimefunItemId BEEF_UDON = GastroIds.id("beef_udon");
    public static final SlimefunItemId BEER = GastroIds.id("beer");
    public static final SlimefunItemId BLUEBERRY_ICE_CREAM = GastroIds.id("blueberry_ice_cream");
    public static final SlimefunItemId BROCCOLI_CHOWDER = GastroIds.id("broccoli_chowder");
    public static final SlimefunItemId BUBBLE_MILK_TEA = GastroIds.id("bubble_milk_tea");
    public static final SlimefunItemId BUTTER_CHICKEN = GastroIds.id("butter_chicken");
    public static final SlimefunItemId BUTTER_CHICKEN_WITH_NAAN_BREAD = GastroIds.id("butter_chicken_with_naan_bread");
    public static final SlimefunItemId CALIFORNIA_ROLL = GastroIds.id("california_roll");
    public static final SlimefunItemId CANDY_APPLE = GastroIds.id("candy_apple");
    public static final SlimefunItemId CANTALOUPE_BUBBLE_TEA = GastroIds.id("cantaloupe_bubble_tea");
    public static final SlimefunItemId CARAMEL_ICE_CREAM = GastroIds.id("caramel_ice_cream");
    public static final SlimefunItemId CARROT_MUFFIN = GastroIds.id("carrot_muffin");
    public static final SlimefunItemId CHERRY_ICE_CREAM = GastroIds.id("cherry_ice_cream");
    public static final SlimefunItemId CHICKEN_POTSTICKERS = GastroIds.id("chicken_potstickers");
    public static final SlimefunItemId CHICKEN_UDON = GastroIds.id("chicken_udon");
    public static final SlimefunItemId CHOCOLATE_ICE_CREAM = GastroIds.id("chocolate_ice_cream");
    public static final SlimefunItemId CHORUS_ICE_CREAM = GastroIds.id("chorus_ice_cream");
    public static final SlimefunItemId CHORUS_PIE = GastroIds.id("chorus_pie");
    public static final SlimefunItemId CLAM_STEW = GastroIds.id("clam_stew");
    public static final SlimefunItemId COCONUT_ICE_CREAM = GastroIds.id("coconut_ice_cream");
    public static final SlimefunItemId COOKIE_DOUGH_ICE_CREAM = GastroIds.id("cookie_dough_ice_cream");
    public static final SlimefunItemId CORN_CHOWDER = GastroIds.id("corn_chowder");
    public static final SlimefunItemId COWBERRY_ICE_CREAM = GastroIds.id("cowberry_ice_cream");
    public static final SlimefunItemId CRAB_HOTPOT = GastroIds.id("crab_hotpot");
    public static final SlimefunItemId CRANBERRY_ICE_CREAM = GastroIds.id("cranberry_ice_cream");
    public static final SlimefunItemId CRANBERRY_MUFFIN = GastroIds.id("cranberry_muffin");
    public static final SlimefunItemId CREAM_OF_ASPARAGUS_SOUP = GastroIds.id("cream_of_asparagus_soup");
    public static final SlimefunItemId CREAM_OF_CAULIFLOWER_SOUP = GastroIds.id("cream_of_cauliflower_soup");
    public static final SlimefunItemId CURRY_RICE = GastroIds.id("curry_rice");
    public static final SlimefunItemId CUSTARD_BUNS = GastroIds.id("custard_buns");
    public static final SlimefunItemId DONUT = GastroIds.id("donut");
    public static final SlimefunItemId DOUBLE_CHOCOLATE_MUFFIN = GastroIds.id("double_chocolate_muffin");
    public static final SlimefunItemId DYNAMITE_ROLL = GastroIds.id("dynamite_roll");
    public static final SlimefunItemId FISH_AND_CHIPS = GastroIds.id("fish_and_chips");
    public static final SlimefunItemId GOLDEN_CHOCOLATE_DONUT = GastroIds.id("golden_chocolate_donut");
    public static final SlimefunItemId GREEN_TEA_ICE_CREAM = GastroIds.id("green_tea_ice_cream");
    public static final SlimefunItemId GUARDIAN_FIN_SOUP = GastroIds.id("guardian_fin_soup");
    public static final SlimefunItemId HONEYDEW_MELON_BUBBLE_TEA = GastroIds.id("honeydew_melon_bubble_tea");
    public static final SlimefunItemId HONEY_DIP_DONUT = GastroIds.id("honey_dip_donut");
    public static final SlimefunItemId KAPPA_ROLL = GastroIds.id("kappa_roll");
    public static final SlimefunItemId LEMON_SHAVED_ICE = GastroIds.id("lemon_shaved_ice");
    public static final SlimefunItemId LEMON_TART = GastroIds.id("lemon_tart");
    public static final SlimefunItemId MASHED_POTATOES = GastroIds.id("mashed_potatoes");
    public static final SlimefunItemId MASHED_TURNIPS = GastroIds.id("mashed_turnips");
    public static final SlimefunItemId MINT_CHOCOLATE_ICE_CREAM = GastroIds.id("mint_chocolate_ice_cream");
    public static final SlimefunItemId MISO_SOUP = GastroIds.id("miso_soup");
    public static final SlimefunItemId ORANGE_ICE_CREAM = GastroIds.id("orange_ice_cream");
    public static final SlimefunItemId PEACH_ICE_CREAM = GastroIds.id("peach_ice_cream");
    public static final SlimefunItemId PEANUT_BUTTER_ICE_CREAM = GastroIds.id("peanut_butter_ice_cream");
    public static final SlimefunItemId PEANUT_GLUTINOUS_RICE_BALLS = GastroIds.id("peanut_glutinous_rice_balls");
    public static final SlimefunItemId PIEROGIES = GastroIds.id("pierogies");
    public static final SlimefunItemId PINEAPPLE_ICE_CREAM = GastroIds.id("pineapple_ice_cream");
    public static final SlimefunItemId POPPED_SORGHUM = GastroIds.id("popped_sorghum");
    public static final SlimefunItemId POTATO_CHOWDER = GastroIds.id("potato_chowder");
    public static final SlimefunItemId RAISIN_MUFFIN = GastroIds.id("raisin_muffin");
    public static final SlimefunItemId RASPBERRY_ICE_CREAM = GastroIds.id("raspberry_ice_cream");
    public static final SlimefunItemId RED_BEAN_BUNS = GastroIds.id("red_bean_buns");
    public static final SlimefunItemId RED_BEAN_GLUTINOUS_RICE_BALLS = GastroIds.id("red_bean_glutinous_rice_balls");
    public static final SlimefunItemId RED_BEAN_ICE_CREAM = GastroIds.id("red_bean_ice_cream");
    public static final SlimefunItemId RED_WINE = GastroIds.id("red_wine");
    public static final SlimefunItemId RICE_BALL = GastroIds.id("rice_ball");
    public static final SlimefunItemId RICE_OMELETTE = GastroIds.id("rice_omelette");
    public static final SlimefunItemId RICE_WINE = GastroIds.id("rice_wine");
    public static final SlimefunItemId RUM = GastroIds.id("rum");
    public static final SlimefunItemId SALMON_CHOWDER = GastroIds.id("salmon_chowder");
    public static final SlimefunItemId SALMON_ROE_SUSHI_ROLL = GastroIds.id("salmon_roe_sushi_roll");
    public static final SlimefunItemId SESAME_GLUTINOUS_RICE_BALLS = GastroIds.id("sesame_glutinous_rice_balls");
    public static final SlimefunItemId SHAVED_ICE = GastroIds.id("shaved_ice");
    public static final SlimefunItemId SHRIMP_DUMPLINGS = GastroIds.id("shrimp_dumplings");
    public static final SlimefunItemId SHRIMP_FRIED_RICE = GastroIds.id("shrimp_fried_rice");
    public static final SlimefunItemId STIR_FRY_NOODLES = GastroIds.id("stir_fry_noodles");
    public static final SlimefunItemId STRAWBERRY_CHEESECAKE = GastroIds.id("strawberry_cheesecake");
    public static final SlimefunItemId STRAWBERRY_CUPCAKE = GastroIds.id("strawberry_cupcake");
    public static final SlimefunItemId STRAWBERRY_ICE_CREAM = GastroIds.id("strawberry_ice_cream");
    public static final SlimefunItemId STRAWBERRY_SHAVED_ICE = GastroIds.id("strawberry_shaved_ice");
    public static final SlimefunItemId TAIYAKI = GastroIds.id("taiyaki");
    public static final SlimefunItemId TEMPURA_SHRIMP_ROLL = GastroIds.id("tempura_shrimp_roll");
    public static final SlimefunItemId TURKEY_ROAST = GastroIds.id("turkey_roast");
    public static final SlimefunItemId V7 = GastroIds.id("v7");
    public static final SlimefunItemId VANILLA_ICE_CREAM = GastroIds.id("vanilla_ice_cream");
    public static final SlimefunItemId VEGETABLE_UDON = GastroIds.id("vegetable_udon");
    public static final SlimefunItemId VODKA = GastroIds.id("vodka");
    public static final SlimefunItemId WHISKEY = GastroIds.id("whiskey");

    private RemainingDishes() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, GastroIds.item(RICE, "Rice"));
        bridge.registerBoundItem(items, GastroIds.item(COOKED_RICE, "Cooked Rice"));
        bridge.registerBoundItem(items, GastroIds.item(CHOCOLATE_TRUFFLE, "Chocolate Truffle"));
        bridge.registerBoundItem(items, GastroIds.item(ENCHANTED_GLISTERING_MELON_SLICE, "Enchanted Glistering Melon Slice"));
        bridge.registerBoundItem(items, GastroIds.item(ENCHANTED_GOLDEN_CARROT, "Enchanted Golden Carrot"));
        bridge.registerBoundItem(items, GastroIds.item(APPLE_BUBBLE_TEA, "Apple Bubble Tea"));
        bridge.registerBoundItem(items, GastroIds.item(APPLE_CIDER, "Apple Cider"));
        bridge.registerBoundItem(items, GastroIds.item(BACON_PIEROGIES, "Bacon Pierogies"));
        bridge.registerBoundItem(items, GastroIds.item(BANANA_SHAVED_ICE, "Banana Shaved Ice"));
        bridge.registerBoundItem(items, GastroIds.item(BBQ_CHICKEN, "BBQ Chicken"));
        bridge.registerBoundItem(items, GastroIds.item(BBQ_MUTTON, "BBQ Mutton"));
        bridge.registerBoundItem(items, GastroIds.item(BBQ_PORK, "BBQ Pork"));
        bridge.registerBoundItem(items, GastroIds.item(BBQ_STEAK, "BBQ Steak"));
        bridge.registerBoundItem(items, GastroIds.item(BEEF_POTSTICKERS, "Beef Potstickers"));
        bridge.registerBoundItem(items, GastroIds.item(BEEF_STEW, "Beef Stew"));
        bridge.registerBoundItem(items, GastroIds.item(BEEF_UDON, "Beef Udon"));
        bridge.registerBoundItem(items, GastroIds.item(BEER, "Beer"));
        bridge.registerBoundItem(items, GastroIds.item(BLUEBERRY_ICE_CREAM, "Blueberry Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(BROCCOLI_CHOWDER, "Broccoli Chowder"));
        bridge.registerBoundItem(items, GastroIds.item(BUBBLE_MILK_TEA, "Bubble Milk Tea"));
        bridge.registerBoundItem(items, GastroIds.item(BUTTER_CHICKEN, "Butter Chicken"));
        bridge.registerBoundItem(items, GastroIds.item(BUTTER_CHICKEN_WITH_NAAN_BREAD, "Butter Chicken with Naan Bread"));
        bridge.registerBoundItem(items, GastroIds.item(CALIFORNIA_ROLL, "California Roll"));
        bridge.registerBoundItem(items, GastroIds.item(CANDY_APPLE, "Candy Apple"));
        bridge.registerBoundItem(items, GastroIds.item(CANTALOUPE_BUBBLE_TEA, "Cantaloupe Bubble Tea"));
        bridge.registerBoundItem(items, GastroIds.item(CARAMEL_ICE_CREAM, "Caramel Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(CARROT_MUFFIN, "Carrot Muffin"));
        bridge.registerBoundItem(items, GastroIds.item(CHERRY_ICE_CREAM, "Cherry Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_POTSTICKERS, "Chicken Potstickers"));
        bridge.registerBoundItem(items, GastroIds.item(CHICKEN_UDON, "Chicken Udon"));
        bridge.registerBoundItem(items, GastroIds.item(CHOCOLATE_ICE_CREAM, "Chocolate Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(CHORUS_ICE_CREAM, "Chorus Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(CHORUS_PIE, "Chorus Pie"));
        bridge.registerBoundItem(items, GastroIds.item(CLAM_STEW, "Clam Stew"));
        bridge.registerBoundItem(items, GastroIds.item(COCONUT_ICE_CREAM, "Coconut Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(COOKIE_DOUGH_ICE_CREAM, "Cookie Dough Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(CORN_CHOWDER, "Corn Chowder"));
        bridge.registerBoundItem(items, GastroIds.item(COWBERRY_ICE_CREAM, "Cowberry Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(CRAB_HOTPOT, "Crab Hotpot"));
        bridge.registerBoundItem(items, GastroIds.item(CRANBERRY_ICE_CREAM, "Cranberry Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(CRANBERRY_MUFFIN, "Cranberry Muffin"));
        bridge.registerBoundItem(items, GastroIds.item(CREAM_OF_ASPARAGUS_SOUP, "Cream of Asparagus Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CREAM_OF_CAULIFLOWER_SOUP, "Cream of Cauliflower Soup"));
        bridge.registerBoundItem(items, GastroIds.item(CURRY_RICE, "Curry Rice"));
        bridge.registerBoundItem(items, GastroIds.item(CUSTARD_BUNS, "Custard Buns"));
        bridge.registerBoundItem(items, GastroIds.item(DONUT, "Donut"));
        bridge.registerBoundItem(items, GastroIds.item(DOUBLE_CHOCOLATE_MUFFIN, "Double Chocolate Muffin"));
        bridge.registerBoundItem(items, GastroIds.item(DYNAMITE_ROLL, "Dynamite Roll"));
        bridge.registerBoundItem(items, GastroIds.item(FISH_AND_CHIPS, "Fish and Chips"));
        bridge.registerBoundItem(items, GastroIds.item(GOLDEN_CHOCOLATE_DONUT, "Golden Chocolate Donut"));
        bridge.registerBoundItem(items, GastroIds.item(GREEN_TEA_ICE_CREAM, "Green Tea Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(GUARDIAN_FIN_SOUP, "Guardian Fin Soup"));
        bridge.registerBoundItem(items, GastroIds.item(HONEYDEW_MELON_BUBBLE_TEA, "Honeydew Melon Bubble Tea"));
        bridge.registerBoundItem(items, GastroIds.item(HONEY_DIP_DONUT, "Honey Dip Donut"));
        bridge.registerBoundItem(items, GastroIds.item(KAPPA_ROLL, "Kappa Roll"));
        bridge.registerBoundItem(items, GastroIds.item(LEMON_SHAVED_ICE, "Lemon Shaved Ice"));
        bridge.registerBoundItem(items, GastroIds.item(LEMON_TART, "Lemon Tart"));
        bridge.registerBoundItem(items, GastroIds.item(MASHED_POTATOES, "Mashed Potatoes"));
        bridge.registerBoundItem(items, GastroIds.item(MASHED_TURNIPS, "Mashed Turnips"));
        bridge.registerBoundItem(items, GastroIds.item(MINT_CHOCOLATE_ICE_CREAM, "Mint Chocolate Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(MISO_SOUP, "Miso Soup"));
        bridge.registerBoundItem(items, GastroIds.item(ORANGE_ICE_CREAM, "Orange Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(PEACH_ICE_CREAM, "Peach Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(PEANUT_BUTTER_ICE_CREAM, "Peanut Butter Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(PEANUT_GLUTINOUS_RICE_BALLS, "Peanut Glutinous Rice Balls"));
        bridge.registerBoundItem(items, GastroIds.item(PIEROGIES, "Pierogies"));
        bridge.registerBoundItem(items, GastroIds.item(PINEAPPLE_ICE_CREAM, "Pineapple Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(POPPED_SORGHUM, "Popped Sorghum"));
        bridge.registerBoundItem(items, GastroIds.item(POTATO_CHOWDER, "Potato Chowder"));
        bridge.registerBoundItem(items, GastroIds.item(RAISIN_MUFFIN, "Raisin Muffin"));
        bridge.registerBoundItem(items, GastroIds.item(RASPBERRY_ICE_CREAM, "Raspberry Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(RED_BEAN_BUNS, "Red Bean Buns"));
        bridge.registerBoundItem(items, GastroIds.item(RED_BEAN_GLUTINOUS_RICE_BALLS, "Red Bean Glutinous Rice Balls"));
        bridge.registerBoundItem(items, GastroIds.item(RED_BEAN_ICE_CREAM, "Red Bean Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(RED_WINE, "Red Wine"));
        bridge.registerBoundItem(items, GastroIds.item(RICE_BALL, "Rice Ball"));
        bridge.registerBoundItem(items, GastroIds.item(RICE_OMELETTE, "Rice Omelette"));
        bridge.registerBoundItem(items, GastroIds.item(RICE_WINE, "Rice Wine"));
        bridge.registerBoundItem(items, GastroIds.item(RUM, "Rum"));
        bridge.registerBoundItem(items, GastroIds.item(SALMON_CHOWDER, "Salmon Chowder"));
        bridge.registerBoundItem(items, GastroIds.item(SALMON_ROE_SUSHI_ROLL, "Salmon Roe Sushi Roll"));
        bridge.registerBoundItem(items, GastroIds.item(SESAME_GLUTINOUS_RICE_BALLS, "Sesame Glutinous Rice Balls"));
        bridge.registerBoundItem(items, GastroIds.item(SHAVED_ICE, "Shaved Ice"));
        bridge.registerBoundItem(items, GastroIds.item(SHRIMP_DUMPLINGS, "Shrimp Dumplings"));
        bridge.registerBoundItem(items, GastroIds.item(SHRIMP_FRIED_RICE, "Shrimp Fried Rice"));
        bridge.registerBoundItem(items, GastroIds.item(STIR_FRY_NOODLES, "Stir Fry Noodles"));
        bridge.registerBoundItem(items, GastroIds.item(STRAWBERRY_CHEESECAKE, "Strawberry Cheesecake"));
        bridge.registerBoundItem(items, GastroIds.item(STRAWBERRY_CUPCAKE, "Strawberry Cupcake"));
        bridge.registerBoundItem(items, GastroIds.item(STRAWBERRY_ICE_CREAM, "Strawberry Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(STRAWBERRY_SHAVED_ICE, "Strawberry Shaved Ice"));
        bridge.registerBoundItem(items, GastroIds.item(TAIYAKI, "Taiyaki"));
        bridge.registerBoundItem(items, GastroIds.item(TEMPURA_SHRIMP_ROLL, "Tempura Shrimp Roll"));
        bridge.registerBoundItem(items, GastroIds.item(TURKEY_ROAST, "Turkey Roast"));
        bridge.registerBoundItem(items, GastroIds.item(V7, "V7"));
        bridge.registerBoundItem(items, GastroIds.item(VANILLA_ICE_CREAM, "Vanilla Ice Cream"));
        bridge.registerBoundItem(items, GastroIds.item(VEGETABLE_UDON, "Vegetable Udon"));
        bridge.registerBoundItem(items, GastroIds.item(VODKA, "Vodka"));
        bridge.registerBoundItem(items, GastroIds.item(WHISKEY, "Whiskey"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(RICE, RecipeType.NULL, java.util.Collections.emptyList()));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(COOKED_RICE, Machines.MULTI_STOVE_TYPE, List.of(RICE)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CHOCOLATE_TRUFFLE, Machines.MULTI_STOVE_TYPE, List.of(Crops.TRUFFLE, Foods.CARAMEL)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                ENCHANTED_GLISTERING_MELON_SLICE, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:glistering_melon_slice")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                ENCHANTED_GOLDEN_CARROT, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:golden_carrot")));

        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                APPLE_BUBBLE_TEA, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:apple"), RecipeIngredient.ofSlimefun(Foods.TAPIOCA_PEARLS)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                APPLE_CIDER, Machines.FERMENTER_TYPE, RecipeIngredient.ofVanilla("minecraft:apple")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BACON_PIEROGIES, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_porkchop"), RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BANANA_SHAVED_ICE, Machines.REFRIGERATOR_TYPE, List.of(Crops.BANANA, SHAVED_ICE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BBQ_CHICKEN, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_chicken")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BBQ_MUTTON, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_mutton")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BBQ_PORK, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_porkchop")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BBQ_STEAK, Machines.MULTI_STOVE_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_beef")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BEEF_POTSTICKERS, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_beef"), RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BEEF_STEW, Machines.ELECTRIC_KITCHEN_TYPE, RecipeIngredient.ofVanilla("minecraft:cooked_beef")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BEEF_UDON, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_beef"), RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BEER,
                Machines.FERMENTER_TYPE,
                RecipeIngredient.ofSlimefun(Crops.BARLEY),
                RecipeIngredient.ofVanilla("minecraft:water_bucket"),
                RecipeIngredient.ofVanilla("minecraft:sugar")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BLUEBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BROCCOLI_CHOWDER, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.BROCCOLI, Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BUBBLE_MILK_TEA, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Foods.TAPIOCA_PEARLS, Foods.CARAMEL)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                BUTTER_CHICKEN, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Materials.BUTTER),
                RecipeIngredient.ofSlimefun(Crops.TURMERIC)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(BUTTER_CHICKEN_WITH_NAAN_BREAD, Machines.ELECTRIC_KITCHEN_TYPE, List.of(BUTTER_CHICKEN, Foods.NAAN_BREAD)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CALIFORNIA_ROLL, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Crops.AVOCADO, Crops.RAW_TUNA)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CANDY_APPLE, Machines.MULTI_STOVE_TYPE,
                RecipeIngredient.ofVanilla("minecraft:apple"), RecipeIngredient.ofVanilla("minecraft:sugar")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CANTALOUPE_BUBBLE_TEA, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.CANTALOUPE, Foods.TAPIOCA_PEARLS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CARAMEL_ICE_CREAM, Machines.REFRIGERATOR_TYPE, List.of(Foods.CARAMEL)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CARROT_MUFFIN, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:carrot"), RecipeIngredient.ofSlimefun(Foods.BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_POTSTICKERS, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHICKEN_UDON, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_chicken"), RecipeIngredient.ofSlimefun(Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHOCOLATE_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cocoa_beans"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHORUS_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:chorus_fruit"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CHORUS_PIE, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:chorus_fruit"), RecipeIngredient.ofSlimefun(Foods.BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CLAM_STEW, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.CLAM)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                COCONUT_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:milk_bucket"), RecipeIngredient.ofSlimefun(Crops.BANANA)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                COOKIE_DOUGH_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cookie"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CORN_CHOWDER, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:wheat"), RecipeIngredient.ofSlimefun(Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                COWBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CRAB_HOTPOT, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.CRAB, Crops.BOK_CHOY)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CRANBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                CRANBERRY_MUFFIN, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofSlimefun(Foods.BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CREAM_OF_ASPARAGUS_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.ASPARAGUS, Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CREAM_OF_CAULIFLOWER_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.CAULIFLOWER, Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CURRY_RICE, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Crops.TURMERIC)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(CUSTARD_BUNS, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Foods.CUSTARD, Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(DONUT, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Foods.BARLEY_FLOUR, Foods.CARAMEL)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                DOUBLE_CHOCOLATE_MUFFIN, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cocoa_beans"), RecipeIngredient.ofSlimefun(Foods.BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(DYNAMITE_ROLL, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Crops.SHRIMP, Crops.CHILI_PEPPER)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                FISH_AND_CHIPS, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:cooked_cod"), RecipeIngredient.ofVanilla("minecraft:potato")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(GOLDEN_CHOCOLATE_DONUT, Machines.ELECTRIC_KITCHEN_TYPE, List.of(DONUT, CHOCOLATE_TRUFFLE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                GREEN_TEA_ICE_CREAM,
                Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:milk_bucket"),
                RecipeIngredient.ofSlimefun(Materials.BUTTER),
                RecipeIngredient.ofVanilla("minecraft:sugar"),
                RecipeIngredient.ofSlimefun(Crops.MINT)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(GUARDIAN_FIN_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.GUARDIAN_FIN)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(HONEYDEW_MELON_BUBBLE_TEA, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.HONEYDEW_MELON, Foods.TAPIOCA_PEARLS)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                HONEY_DIP_DONUT, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofSlimefun(DONUT), RecipeIngredient.ofVanilla("minecraft:honey_bottle")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(KAPPA_ROLL, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Crops.CUCUMBER)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                LEMON_SHAVED_ICE, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:yellow_dye"), RecipeIngredient.ofSlimefun(SHAVED_ICE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                LEMON_TART, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:yellow_dye"), RecipeIngredient.ofSlimefun(Foods.BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                MASHED_POTATOES, Machines.MULTI_STOVE_TYPE,
                RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofSlimefun(Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(MASHED_TURNIPS, Machines.MULTI_STOVE_TYPE, List.of(Crops.TURNIP, Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                MINT_CHOCOLATE_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofSlimefun(Crops.MINT), RecipeIngredient.ofVanilla("minecraft:cocoa_beans")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(MISO_SOUP, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Foods.MISO, Foods.TOFU)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                ORANGE_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:orange_dye"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                PEACH_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:orange_dye"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                PEANUT_BUTTER_ICE_CREAM,
                Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:milk_bucket"),
                RecipeIngredient.ofSlimefun(Materials.BUTTER),
                RecipeIngredient.ofVanilla("minecraft:sugar"),
                RecipeIngredient.ofSlimefun(Foods.PEANUT_BUTTER)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(PEANUT_GLUTINOUS_RICE_BALLS, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Crops.PEANUTS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(PIEROGIES, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Materials.DOUGH, Materials.CHEESE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                PINEAPPLE_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:yellow_dye"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(POPPED_SORGHUM, Machines.MULTI_STOVE_TYPE, List.of(Crops.SORGHUM)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                POTATO_CHOWDER, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:potato"), RecipeIngredient.ofSlimefun(Materials.BUTTER)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                RAISIN_MUFFIN, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofSlimefun(Foods.BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                RASPBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(RED_BEAN_BUNS, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Foods.RED_BEAN_PASTE, Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(RED_BEAN_GLUTINOUS_RICE_BALLS, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Foods.RED_BEAN_PASTE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                RED_BEAN_ICE_CREAM,
                Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:milk_bucket"),
                RecipeIngredient.ofSlimefun(Materials.BUTTER),
                RecipeIngredient.ofVanilla("minecraft:sugar"),
                RecipeIngredient.ofSlimefun(Foods.RED_BEAN_PASTE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                RED_WINE, Machines.FERMENTER_TYPE, RecipeIngredient.ofVanilla("minecraft:sweet_berries")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(RICE_BALL, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                RICE_OMELETTE, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofSlimefun(COOKED_RICE), RecipeIngredient.ofVanilla("minecraft:egg")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(RICE_WINE, Machines.FERMENTER_TYPE, List.of(RICE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                RUM,
                Machines.FERMENTER_TYPE,
                RecipeIngredient.ofSlimefun(Crops.SORGHUM),
                RecipeIngredient.ofVanilla("minecraft:sugar"),
                RecipeIngredient.ofVanilla("minecraft:water_bucket")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                SALMON_CHOWDER, Machines.ELECTRIC_KITCHEN_TYPE, RecipeIngredient.ofVanilla("minecraft:salmon")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(SALMON_ROE_SUSHI_ROLL, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Crops.SALMON_ROE)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(SESAME_GLUTINOUS_RICE_BALLS, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Crops.SESAME_SEEDS)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                SHAVED_ICE, Machines.REFRIGERATOR_TYPE, RecipeIngredient.ofVanilla("minecraft:ice")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(SHRIMP_DUMPLINGS, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Crops.SHRIMP, Materials.DOUGH)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(SHRIMP_FRIED_RICE, Machines.ELECTRIC_KITCHEN_TYPE, List.of(COOKED_RICE, Crops.SHRIMP)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(STIR_FRY_NOODLES, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Materials.DOUGH, Crops.BOK_CHOY, Crops.GREEN_ONION)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                STRAWBERRY_CHEESECAKE, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofSlimefun(Materials.CHEESE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                STRAWBERRY_CUPCAKE, Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofSlimefun(Foods.BARLEY_FLOUR)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                STRAWBERRY_ICE_CREAM, Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:sweet_berries"), RecipeIngredient.ofVanilla("minecraft:milk_bucket")));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(STRAWBERRY_SHAVED_ICE, Machines.REFRIGERATOR_TYPE, List.of(SHAVED_ICE)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TAIYAKI, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Foods.BARLEY_FLOUR, Foods.RED_BEAN_PASTE)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                TEMPURA_SHRIMP_ROLL,
                Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofSlimefun(COOKED_RICE),
                RecipeIngredient.ofSlimefun(Foods.TEMPURA_SHRIMP),
                RecipeIngredient.ofSlimefun(Foods.TEMPURA_SHRIMP),
                RecipeIngredient.ofSlimefun(Foods.TEMPURA_SHRIMP),
                RecipeIngredient.ofSlimefun(Crops.AVOCADO)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(TURKEY_ROAST, Machines.MULTI_STOVE_TYPE, List.of(Crops.COOKED_TURKEY)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                V7,
                Machines.ELECTRIC_KITCHEN_TYPE,
                RecipeIngredient.ofSlimefun(Materials.TOMATO),
                RecipeIngredient.ofVanilla("minecraft:carrot"),
                RecipeIngredient.ofSlimefun(Crops.CELERY),
                RecipeIngredient.ofVanilla("minecraft:beetroot"),
                // Upstream LETTUCE is ExoticGarden cross-addon; local leafy stand-in.
                RecipeIngredient.ofSlimefun(Crops.BOK_CHOY),
                RecipeIngredient.ofSlimefun(Crops.PARSLEY),
                RecipeIngredient.ofSlimefun(Crops.SPINACH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                VANILLA_ICE_CREAM,
                Machines.REFRIGERATOR_TYPE,
                RecipeIngredient.ofVanilla("minecraft:milk_bucket"),
                RecipeIngredient.ofSlimefun(Materials.BUTTER),
                RecipeIngredient.ofVanilla("minecraft:sugar"),
                RecipeIngredient.ofSlimefun(Crops.VANILLA_BEANS)));
        GastroRecipeRegistration.register(recipes, new SlimefunRecipe(VEGETABLE_UDON, Machines.ELECTRIC_KITCHEN_TYPE, List.of(Materials.DOUGH, Crops.BOK_CHOY, Crops.SPINACH)));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                VODKA, Machines.FERMENTER_TYPE, RecipeIngredient.ofVanilla("minecraft:potato")));
        GastroRecipeRegistration.register(recipes, SlimefunRecipe.ofIngredients(
                WHISKEY,
                Machines.FERMENTER_TYPE,
                RecipeIngredient.ofSlimefun(Crops.BARLEY),
                RecipeIngredient.ofVanilla("minecraft:water_bucket"),
                RecipeIngredient.ofVanilla("minecraft:sugar")));
    }
}
