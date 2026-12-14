package io.github.imazere.exoticgarden.items;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * ExoticGarden recipe types, ice cube, and full FoodRegistry drink/food/misc roster.
 *
 * <p>Hunger / potion effects are not wired yet. Recipes that need vanilla or Slimefun-core stacks
 * use EG-only inputs where possible; otherwise empty stubs.
 */
public final class Foods {
    public static final RecipeType HARVEST_BUSH =
            new RecipeType(ExoticGarden.MOD_ID, "harvest_bush");
    public static final RecipeType HARVEST_TREE =
            new RecipeType(ExoticGarden.MOD_ID, "harvest_tree");
    public static final RecipeType BREAKING_GRASS =
            new RecipeType(ExoticGarden.MOD_ID, "breaking_grass");
    public static final RecipeType JUICER =
            new RecipeType(ExoticGarden.MOD_ID, "juicer");
    public static final RecipeType KITCHEN =
            new RecipeType(ExoticGarden.MOD_ID, "kitchen");

    public static final SlimefunItemId ICE_CUBE = EgIds.id("ice_cube");
    public static final SlimefunItemId LIME_SMOOTHIE = EgIds.id("lime_smoothie");
    public static final SlimefunItemId TOMATO_JUICE = EgIds.id("tomato_juice");
    public static final SlimefunItemId WINE = EgIds.id("wine");
    public static final SlimefunItemId LEMON_ICED_TEA = EgIds.id("lemon_iced_tea");
    public static final SlimefunItemId RASPBERRY_ICED_TEA = EgIds.id("raspberry_iced_tea");
    public static final SlimefunItemId PEACH_ICED_TEA = EgIds.id("peach_iced_tea");
    public static final SlimefunItemId STRAWBERRY_ICED_TEA = EgIds.id("strawberry_iced_tea");
    public static final SlimefunItemId CHERRY_ICED_TEA = EgIds.id("cherry_iced_tea");
    public static final SlimefunItemId THAI_TEA = EgIds.id("thai_tea");
    public static final SlimefunItemId PUMPKIN_BREAD = EgIds.id("pumpkin_bread");
    public static final SlimefunItemId MAYO = EgIds.id("mayo");
    public static final SlimefunItemId MUSTARD = EgIds.id("mustard");
    public static final SlimefunItemId BBQ_SAUCE = EgIds.id("bbq_sauce");
    public static final SlimefunItemId VEGETABLE_OIL = EgIds.id("vegetable_oil");
    public static final SlimefunItemId CORNMEAL = EgIds.id("cornmeal");
    public static final SlimefunItemId YEAST = EgIds.id("yeast");
    public static final SlimefunItemId MOLASSES = EgIds.id("molasses");
    public static final SlimefunItemId BROWN_SUGAR = EgIds.id("brown_sugar");
    public static final SlimefunItemId COUNTRY_GRAVY = EgIds.id("country_gravy");
    public static final SlimefunItemId CHOCOLATE_BAR = EgIds.id("chocolate_bar");
    public static final SlimefunItemId POTATO_SALAD = EgIds.id("potato_salad");
    public static final SlimefunItemId CHICKEN_SANDWICH = EgIds.id("chicken_sandwich");
    public static final SlimefunItemId FISH_SANDWICH = EgIds.id("fish_sandwich");
    public static final SlimefunItemId BAGEL = EgIds.id("bagel");
    public static final SlimefunItemId EGG_SALAD = EgIds.id("egg_salad");
    public static final SlimefunItemId TOMATO_SOUP = EgIds.id("tomato_soup");
    public static final SlimefunItemId STRAWBERRY_SALAD = EgIds.id("strawberry_salad");
    public static final SlimefunItemId GRAPE_SALAD = EgIds.id("grape_salad");
    public static final SlimefunItemId CHICKEN_CURRY = EgIds.id("chicken_curry");
    public static final SlimefunItemId COCONUT_CHICKEN_CURRY = EgIds.id("coconut_chicken_curry");
    public static final SlimefunItemId BISCUIT = EgIds.id("biscuit");
    public static final SlimefunItemId BISCUITS_GRAVY = EgIds.id("biscuits_gravy");
    public static final SlimefunItemId CHEESECAKE = EgIds.id("cheesecake");
    public static final SlimefunItemId CHERRY_CHEESECAKE = EgIds.id("cherry_cheesecake");
    public static final SlimefunItemId BLUEBERRY_CHEESECAKE = EgIds.id("blueberry_cheesecake");
    public static final SlimefunItemId PUMPKIN_CHEESECAKE = EgIds.id("pumpkin_cheesecake");
    public static final SlimefunItemId SWEETENED_PEAR_CHEESECAKE = EgIds.id("sweetened_pear_cheesecake");
    public static final SlimefunItemId BLACKBERRY_COBBLER = EgIds.id("blackberry_cobbler");
    public static final SlimefunItemId PAVLOVA = EgIds.id("pavlova");
    public static final SlimefunItemId CORN_ON_THE_COB = EgIds.id("corn_on_the_cob");
    public static final SlimefunItemId CREAMED_CORN = EgIds.id("creamed_corn");
    public static final SlimefunItemId BACON = EgIds.id("bacon");
    public static final SlimefunItemId SANDWICH = EgIds.id("sandwich");
    public static final SlimefunItemId BLT = EgIds.id("blt");
    public static final SlimefunItemId LEAFY_CHICKEN_SANDWICH = EgIds.id("leafy_chicken_sandwich");
    public static final SlimefunItemId LEAFY_FISH_SANDWICH = EgIds.id("leafy_fish_sandwich");
    public static final SlimefunItemId HAMBURGER = EgIds.id("hamburger");
    public static final SlimefunItemId CHEESEBURGER = EgIds.id("cheeseburger");
    public static final SlimefunItemId BACON_CHEESEBURGER = EgIds.id("bacon_cheeseburger");
    public static final SlimefunItemId DELUXE_CHEESEBURGER = EgIds.id("deluxe_cheeseburger");
    public static final SlimefunItemId GARLIC_BREAD = EgIds.id("garlic_bread");
    public static final SlimefunItemId GARLIC_CHEESE_BREAD = EgIds.id("garlic_cheese_bread");
    public static final SlimefunItemId CARROT_CAKE = EgIds.id("carrot_cake");
    public static final SlimefunItemId CHICKEN_BURGER = EgIds.id("chicken_burger");
    public static final SlimefunItemId CHICKEN_CHEESEBURGER = EgIds.id("chicken_cheeseburger");
    public static final SlimefunItemId BACON_BURGER = EgIds.id("bacon_burger");
    public static final SlimefunItemId BACON_SANDWICH = EgIds.id("bacon_sandwich");
    public static final SlimefunItemId TACO = EgIds.id("taco");
    public static final SlimefunItemId FISH_TACO = EgIds.id("fish_taco");
    public static final SlimefunItemId STREET_TACO = EgIds.id("street_taco");
    public static final SlimefunItemId JAMMY_DODGER = EgIds.id("jammy_dodger");
    public static final SlimefunItemId PANCAKES = EgIds.id("pancakes");
    public static final SlimefunItemId BLUEBERRY_PANCAKES = EgIds.id("blueberry_pancakes");
    public static final SlimefunItemId SWEET_BERRY_PANCAKES = EgIds.id("sweet_berry_pancakes");
    public static final SlimefunItemId FRIES = EgIds.id("fries");
    public static final SlimefunItemId POPCORN = EgIds.id("popcorn");
    public static final SlimefunItemId SWEET_POPCORN = EgIds.id("sweet_popcorn");
    public static final SlimefunItemId SALTY_POPCORN = EgIds.id("salty_popcorn");
    public static final SlimefunItemId SHEPARDS_PIE = EgIds.id("shepards_pie");
    public static final SlimefunItemId CHICKEN_POT_PIE = EgIds.id("chicken_pot_pie");
    public static final SlimefunItemId CHOCOLATE_CAKE = EgIds.id("chocolate_cake");
    public static final SlimefunItemId CREAM_COOKIE = EgIds.id("cream_cookie");
    public static final SlimefunItemId BLUEBERRY_MUFFIN = EgIds.id("blueberry_muffin");
    public static final SlimefunItemId PUMPKIN_MUFFIN = EgIds.id("pumpkin_muffin");
    public static final SlimefunItemId CHOCOLATE_CHIP_MUFFIN = EgIds.id("chocolate_chip_muffin");
    public static final SlimefunItemId BOSTON_CREAM_PIE = EgIds.id("boston_cream_pie");
    public static final SlimefunItemId HOT_DOG = EgIds.id("hot_dog");
    public static final SlimefunItemId BACON_WRAPPED_CHEESE_FILLED_HOT_DOG = EgIds.id("bacon_wrapped_cheese_filled_hot_dog");
    public static final SlimefunItemId BBQ_BACON_WRAPPED_HOT_DOG = EgIds.id("bbq_bacon_wrapped_hot_dog");
    public static final SlimefunItemId BBQ_DOUBLE_BACON_WRAPPED_HOT_DOG_IN_A_TORTILLA_WITH_CHEESE = EgIds.id("bbq_double_bacon_wrapped_hot_dog_in_a_tortilla_with_cheese");
    public static final SlimefunItemId SWEETENED_TEA = EgIds.id("sweetened_tea");
    public static final SlimefunItemId HOT_CHOCOLATE = EgIds.id("hot_chocolate");
    public static final SlimefunItemId PINACOLADA = EgIds.id("pinacolada");
    public static final SlimefunItemId CHOCOLATE_STRAWBERRY = EgIds.id("chocolate_strawberry");
    public static final SlimefunItemId LEMONADE = EgIds.id("lemonade");
    public static final SlimefunItemId SWEET_POTATO_PIE = EgIds.id("sweet_potato_pie");
    public static final SlimefunItemId LAMINGTON = EgIds.id("lamington");
    public static final SlimefunItemId WAFFLES = EgIds.id("waffles");
    public static final SlimefunItemId CLUB_SANDWICH = EgIds.id("club_sandwich");
    public static final SlimefunItemId BURRITO = EgIds.id("burrito");
    public static final SlimefunItemId CHICKEN_BURRITO = EgIds.id("chicken_burrito");
    public static final SlimefunItemId GRILLED_SANDWICH = EgIds.id("grilled_sandwich");
    public static final SlimefunItemId LASAGNA = EgIds.id("lasagna");
    public static final SlimefunItemId ICE_CREAM = EgIds.id("ice_cream");
    public static final SlimefunItemId PINEAPPLE_JUICE = EgIds.id("pineapple_juice");
    public static final SlimefunItemId PINEAPPLE_SMOOTHIE = EgIds.id("pineapple_smoothie");
    public static final SlimefunItemId TIRAMISU = EgIds.id("tiramisu");
    public static final SlimefunItemId TIRAMISU_WITH_STRAWBERRIES = EgIds.id("tiramisu_with_strawberries");
    public static final SlimefunItemId TIRAMISU_WITH_RASPBERRIES = EgIds.id("tiramisu_with_raspberries");
    public static final SlimefunItemId TIRAMISU_WITH_BLACKBERRIES = EgIds.id("tiramisu_with_blackberries");
    public static final SlimefunItemId CHOCOLATE_PEAR_CAKE = EgIds.id("chocolate_pear_cake");
    public static final SlimefunItemId APPLE_PEAR_CAKE = EgIds.id("apple_pear_cake");
    public static final SlimefunItemId STUFFED_RED_BELL_PEPPER = EgIds.id("stuffed_red_bell_pepper");

    private Foods() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(HARVEST_BUSH);
        recipes.registerType(HARVEST_TREE);
        recipes.registerType(BREAKING_GRASS);
        recipes.registerType(JUICER);
        recipes.registerType(KITCHEN);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, EgIds.item(ICE_CUBE, "Ice Cube"));
        bridge.registerBoundItem(items, EgIds.item(LIME_SMOOTHIE, "Lime Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(TOMATO_JUICE, "Tomato Juice"));
        bridge.registerBoundItem(items, EgIds.item(WINE, "Wine"));
        bridge.registerBoundItem(items, EgIds.item(LEMON_ICED_TEA, "Lemon Iced Tea"));
        bridge.registerBoundItem(items, EgIds.item(RASPBERRY_ICED_TEA, "Raspberry Iced Tea"));
        bridge.registerBoundItem(items, EgIds.item(PEACH_ICED_TEA, "Peach Iced Tea"));
        bridge.registerBoundItem(items, EgIds.item(STRAWBERRY_ICED_TEA, "Strawberry Iced Tea"));
        bridge.registerBoundItem(items, EgIds.item(CHERRY_ICED_TEA, "Cherry Iced Tea"));
        bridge.registerBoundItem(items, EgIds.item(THAI_TEA, "Thai Tea"));
        bridge.registerBoundItem(items, EgIds.item(PUMPKIN_BREAD, "Pumpkin Bread"));
        bridge.registerBoundItem(items, EgIds.item(MAYO, "Mayo"));
        bridge.registerBoundItem(items, EgIds.item(MUSTARD, "Mustard"));
        bridge.registerBoundItem(items, EgIds.item(BBQ_SAUCE, "BBQ Sauce"));
        bridge.registerBoundItem(items, EgIds.item(VEGETABLE_OIL, "Vegetable Oil"));
        bridge.registerBoundItem(items, EgIds.item(CORNMEAL, "Cornmeal"));
        bridge.registerBoundItem(items, EgIds.item(YEAST, "Yeast"));
        bridge.registerBoundItem(items, EgIds.item(MOLASSES, "Molasses"));
        bridge.registerBoundItem(items, EgIds.item(BROWN_SUGAR, "Brown Sugar"));
        bridge.registerBoundItem(items, EgIds.item(COUNTRY_GRAVY, "Country Gravy"));
        bridge.registerBoundItem(items, EgIds.item(CHOCOLATE_BAR, "Chocolate Bar"));
        bridge.registerBoundItem(items, EgIds.item(POTATO_SALAD, "Potato Salad"));
        bridge.registerBoundItem(items, EgIds.item(CHICKEN_SANDWICH, "Chicken Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(FISH_SANDWICH, "Fish Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(BAGEL, "Bagel"));
        bridge.registerBoundItem(items, EgIds.item(EGG_SALAD, "Egg Salad"));
        bridge.registerBoundItem(items, EgIds.item(TOMATO_SOUP, "Tomato Soup"));
        bridge.registerBoundItem(items, EgIds.item(STRAWBERRY_SALAD, "Strawberry Salad"));
        bridge.registerBoundItem(items, EgIds.item(GRAPE_SALAD, "Grape Salad"));
        bridge.registerBoundItem(items, EgIds.item(CHICKEN_CURRY, "Chicken Curry"));
        bridge.registerBoundItem(items, EgIds.item(COCONUT_CHICKEN_CURRY, "Coconut Chicken Curry"));
        bridge.registerBoundItem(items, EgIds.item(BISCUIT, "Biscuit"));
        bridge.registerBoundItem(items, EgIds.item(BISCUITS_GRAVY, "Biscuits and Country Gravy"));
        bridge.registerBoundItem(items, EgIds.item(CHEESECAKE, "Cheesecake"));
        bridge.registerBoundItem(items, EgIds.item(CHERRY_CHEESECAKE, "Cherry Cheesecake"));
        bridge.registerBoundItem(items, EgIds.item(BLUEBERRY_CHEESECAKE, "Blueberry Cheesecake"));
        bridge.registerBoundItem(items, EgIds.item(PUMPKIN_CHEESECAKE, "Pumpkin Cheesecake"));
        bridge.registerBoundItem(items, EgIds.item(SWEETENED_PEAR_CHEESECAKE, "Sweetened Pear Cheesecake"));
        bridge.registerBoundItem(items, EgIds.item(BLACKBERRY_COBBLER, "Blackberry Cobbler"));
        bridge.registerBoundItem(items, EgIds.item(PAVLOVA, "Pavlova"));
        bridge.registerBoundItem(items, EgIds.item(CORN_ON_THE_COB, "Corn on the Cob"));
        bridge.registerBoundItem(items, EgIds.item(CREAMED_CORN, "Creamed Corn"));
        bridge.registerBoundItem(items, EgIds.item(BACON, "Bacon"));
        bridge.registerBoundItem(items, EgIds.item(SANDWICH, "Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(BLT, "BLT"));
        bridge.registerBoundItem(items, EgIds.item(LEAFY_CHICKEN_SANDWICH, "Leafy Chicken Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(LEAFY_FISH_SANDWICH, "Leafy Fish Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(HAMBURGER, "Hamburger"));
        bridge.registerBoundItem(items, EgIds.item(CHEESEBURGER, "Cheeseburger"));
        bridge.registerBoundItem(items, EgIds.item(BACON_CHEESEBURGER, "Bacon Cheeseburger"));
        bridge.registerBoundItem(items, EgIds.item(DELUXE_CHEESEBURGER, "Deluxe Cheeseburger"));
        bridge.registerBoundItem(items, EgIds.item(GARLIC_BREAD, "Garlic Bread"));
        bridge.registerBoundItem(items, EgIds.item(GARLIC_CHEESE_BREAD, "Garlic Cheese Bread"));
        bridge.registerBoundItem(items, EgIds.item(CARROT_CAKE, "Carrot Cake"));
        bridge.registerBoundItem(items, EgIds.item(CHICKEN_BURGER, "Chickenburger"));
        bridge.registerBoundItem(items, EgIds.item(CHICKEN_CHEESEBURGER, "Chicken Cheeseburger"));
        bridge.registerBoundItem(items, EgIds.item(BACON_BURGER, "Bacon Burger"));
        bridge.registerBoundItem(items, EgIds.item(BACON_SANDWICH, "Bacon Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(TACO, "Taco"));
        bridge.registerBoundItem(items, EgIds.item(FISH_TACO, "Fish Taco"));
        bridge.registerBoundItem(items, EgIds.item(STREET_TACO, "Street Taco"));
        bridge.registerBoundItem(items, EgIds.item(JAMMY_DODGER, "Jammy Dodger"));
        bridge.registerBoundItem(items, EgIds.item(PANCAKES, "Pancakes"));
        bridge.registerBoundItem(items, EgIds.item(BLUEBERRY_PANCAKES, "Blueberry Pancakes"));
        bridge.registerBoundItem(items, EgIds.item(SWEET_BERRY_PANCAKES, "Sweet Berry Pancakes"));
        bridge.registerBoundItem(items, EgIds.item(FRIES, "Fries"));
        bridge.registerBoundItem(items, EgIds.item(POPCORN, "Popcorn"));
        bridge.registerBoundItem(items, EgIds.item(SWEET_POPCORN, "Sweet Popcorn"));
        bridge.registerBoundItem(items, EgIds.item(SALTY_POPCORN, "Salty Popcorn"));
        bridge.registerBoundItem(items, EgIds.item(SHEPARDS_PIE, "Shepard's Pie"));
        bridge.registerBoundItem(items, EgIds.item(CHICKEN_POT_PIE, "Chicken Pot Pie"));
        bridge.registerBoundItem(items, EgIds.item(CHOCOLATE_CAKE, "Chocolate Cake"));
        bridge.registerBoundItem(items, EgIds.item(CREAM_COOKIE, "Cream Cookie"));
        bridge.registerBoundItem(items, EgIds.item(BLUEBERRY_MUFFIN, "Blueberry Muffin"));
        bridge.registerBoundItem(items, EgIds.item(PUMPKIN_MUFFIN, "Pumpkin Muffin"));
        bridge.registerBoundItem(items, EgIds.item(CHOCOLATE_CHIP_MUFFIN, "Chocolate Chip Muffin"));
        bridge.registerBoundItem(items, EgIds.item(BOSTON_CREAM_PIE, "Boston Cream Pie"));
        bridge.registerBoundItem(items, EgIds.item(HOT_DOG, "Hot Dog"));
        bridge.registerBoundItem(items, EgIds.item(BACON_WRAPPED_CHEESE_FILLED_HOT_DOG, "Bacon Wrapped Cheese Filled Hot Dog"));
        bridge.registerBoundItem(items, EgIds.item(BBQ_BACON_WRAPPED_HOT_DOG, "BBQ Bacon Wrapped Hot Dog"));
        bridge.registerBoundItem(items, EgIds.item(BBQ_DOUBLE_BACON_WRAPPED_HOT_DOG_IN_A_TORTILLA_WITH_CHEESE, "BBQ Double Bacon Wrapped Hot Dog in a Tortilla with Cheese"));
        bridge.registerBoundItem(items, EgIds.item(SWEETENED_TEA, "Sweetened Tea"));
        bridge.registerBoundItem(items, EgIds.item(HOT_CHOCOLATE, "Hot Chocolate"));
        bridge.registerBoundItem(items, EgIds.item(PINACOLADA, "Pinacolada"));
        bridge.registerBoundItem(items, EgIds.item(CHOCOLATE_STRAWBERRY, "Chocolate Strawberry"));
        bridge.registerBoundItem(items, EgIds.item(LEMONADE, "Lemonade"));
        bridge.registerBoundItem(items, EgIds.item(SWEET_POTATO_PIE, "Sweet Potato Pie"));
        bridge.registerBoundItem(items, EgIds.item(LAMINGTON, "Lamington"));
        bridge.registerBoundItem(items, EgIds.item(WAFFLES, "Waffles"));
        bridge.registerBoundItem(items, EgIds.item(CLUB_SANDWICH, "Club Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(BURRITO, "Burrito"));
        bridge.registerBoundItem(items, EgIds.item(CHICKEN_BURRITO, "Chicken Burrito"));
        bridge.registerBoundItem(items, EgIds.item(GRILLED_SANDWICH, "Grilled Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(LASAGNA, "Lasagna"));
        bridge.registerBoundItem(items, EgIds.item(ICE_CREAM, "Ice Cream"));
        bridge.registerBoundItem(items, EgIds.item(PINEAPPLE_JUICE, "Pineapple Juice"));
        bridge.registerBoundItem(items, EgIds.item(PINEAPPLE_SMOOTHIE, "Pineapple Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(TIRAMISU, "Tiramisu"));
        bridge.registerBoundItem(items, EgIds.item(TIRAMISU_WITH_STRAWBERRIES, "Tiramisu with Strawberries"));
        bridge.registerBoundItem(items, EgIds.item(TIRAMISU_WITH_RASPBERRIES, "Tiramisu with Raspberries"));
        bridge.registerBoundItem(items, EgIds.item(TIRAMISU_WITH_BLACKBERRIES, "Tiramisu with Blackberries"));
        bridge.registerBoundItem(items, EgIds.item(CHOCOLATE_PEAR_CAKE, "Chocolate Pear Cake"));
        bridge.registerBoundItem(items, EgIds.item(APPLE_PEAR_CAKE, "Apple Pear Cake"));
        bridge.registerBoundItem(items, EgIds.item(STUFFED_RED_BELL_PEPPER, "Stuffed Red Bell Pepper"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
    }
}
