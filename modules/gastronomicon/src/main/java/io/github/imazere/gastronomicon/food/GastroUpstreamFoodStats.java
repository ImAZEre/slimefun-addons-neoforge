package io.github.imazere.gastronomicon.food;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Hunger/saturation from upstream FoodItemStackBuilder (saturation = hunger * ratio). */
public final class GastroUpstreamFoodStats {
    public record Stats(int hunger, float saturation) {}

    private static final Map<SlimefunItemId, Stats> STATS = new HashMap<>();

    static {
        STATS.put(Foods.PBJ_SANDWICH, new Stats(8, 8.0f));
        STATS.put(Foods.MARMALADE_SANDWICH, new Stats(8, 8.0f));
        STATS.put(Foods.BAKED_BEANS_AND_TOAST, new Stats(8, 8.0f));
        STATS.put(Foods.AVOCADO_TOAST, new Stats(8, 8.0f));
        STATS.put(Foods.TUNA_SANDWICH, new Stats(8, 8.0f));
        STATS.put(Foods.BREAKFAST_SANDWICH, new Stats(8, 8.0f));
        STATS.put(Foods.HAM_SANDWICH, new Stats(8, 8.0f));
        STATS.put(Foods.EGG_SALAD_SANDWICH, new Stats(8, 8.0f));
        STATS.put(Foods.ROAST_BEEF_SANDWICH, new Stats(8, 8.0f));
        STATS.put(Foods.GREEK_SALAD, new Stats(7, 7.0f));
        STATS.put(Foods.CAESAR_SALAD, new Stats(7, 7.0f));
        STATS.put(Foods.FIDDLEHEAD_SALAD, new Stats(7, 7.0f));
        STATS.put(Foods.PAN_SEARED_SALMON, new Stats(7, 7.0f));
        STATS.put(Foods.FRIED_SHRIMP, new Stats(3, 3.0f));
        STATS.put(Foods.TEMPURA_SHRIMP, new Stats(4, 4.0f));
        STATS.put(Foods.TEMPURA_BROCCOLI, new Stats(3, 3.0f));
        STATS.put(Foods.FRIED_CALAMARI, new Stats(5, 5.0f));
        STATS.put(Foods.CHICKEN_PESTO_PASTA, new Stats(14, 14.0f));
        STATS.put(Foods.SQUID_INK_PASTA, new Stats(14, 14.0f));
        STATS.put(Foods.GLOWING_SQUID_INK_PASTA, new Stats(14, 14.0f));
        STATS.put(Foods.TUNA_CASSEROLE, new Stats(14, 14.0f));
        STATS.put(Foods.CHICKEN_RAVIOLI, new Stats(12, 12.0f));
        STATS.put(Foods.MUSHROOM_RAVIOLI, new Stats(12, 12.0f));
        STATS.put(Foods.OATMEAL, new Stats(10, 12.5f));
        STATS.put(Foods.BARLEY_PORRIDGE, new Stats(10, 12.5f));
        STATS.put(Foods.CONGEE, new Stats(10, 12.5f));
        STATS.put(Foods.CHICKEN_SOUP, new Stats(12, 15.0f));
        STATS.put(Foods.CHICKEN_AND_QUINOA_SOUP, new Stats(14, 17.5f));
        STATS.put(Foods.CHICKEN_NOODLE_SOUP, new Stats(14, 24.5f));
        STATS.put(Foods.CHICKEN_NOODLE_SOUP_WITH_BOK_CHOY, new Stats(16, 28.0f));
        STATS.put(Foods.SPLIT_PEA_SOUP, new Stats(10, 17.5f));
        STATS.put(Foods.HAM_AND_SPLIT_PEA_SOUP, new Stats(14, 24.5f));
        STATS.put(Foods.LENTIL_SOUP, new Stats(10, 17.5f));
        STATS.put(Foods.BEEF_AND_LENTIL_SOUP, new Stats(14, 24.5f));
        STATS.put(Foods.CARROT_SOUP, new Stats(12, 21.0f));
        STATS.put(Foods.MUSHROOM_BARLEY_SOUP, new Stats(12, 24.0f));
        STATS.put(Foods.CHICKEN_BARLEY_SOUP, new Stats(14, 28.0f));
        STATS.put(Foods.BEEF_BARLEY_SOUP, new Stats(14, 28.0f));
        STATS.put(Foods.CREAM_OF_MUSHROOM_SOUP, new Stats(9, 15.8f));
        STATS.put(Foods.CREAM_OF_BROCCOLI_SOUP, new Stats(9, 15.8f));
        STATS.put(RemainingDishes.CREAM_OF_ASPARAGUS_SOUP, new Stats(9, 15.8f));
        STATS.put(RemainingDishes.CREAM_OF_CAULIFLOWER_SOUP, new Stats(9, 15.8f));
        STATS.put(RemainingDishes.MISO_SOUP, new Stats(7, 12.2f));
        STATS.put(RemainingDishes.GUARDIAN_FIN_SOUP, new Stats(12, 21.0f));
        STATS.put(RemainingDishes.BROCCOLI_CHOWDER, new Stats(10, 17.5f));
        STATS.put(RemainingDishes.SALMON_CHOWDER, new Stats(12, 21.0f));
        STATS.put(RemainingDishes.POTATO_CHOWDER, new Stats(10, 17.5f));
        STATS.put(RemainingDishes.CORN_CHOWDER, new Stats(10, 17.5f));
        STATS.put(RemainingDishes.BEEF_STEW, new Stats(16, 28.0f));
        STATS.put(RemainingDishes.CLAM_STEW, new Stats(14, 24.5f));
        STATS.put(RemainingDishes.CRAB_HOTPOT, new Stats(17, 29.8f));
        STATS.put(RemainingDishes.BBQ_STEAK, new Stats(9, 13.5f));
        STATS.put(RemainingDishes.BBQ_PORK, new Stats(9, 13.5f));
        STATS.put(RemainingDishes.BBQ_CHICKEN, new Stats(7, 10.5f));
        STATS.put(RemainingDishes.BBQ_MUTTON, new Stats(7, 10.5f));
        STATS.put(RemainingDishes.BUTTER_CHICKEN, new Stats(7, 7.0f));
        STATS.put(RemainingDishes.BUTTER_CHICKEN_WITH_NAAN_BREAD, new Stats(12, 12.0f));
        STATS.put(RemainingDishes.SHRIMP_FRIED_RICE, new Stats(10, 10.0f));
        STATS.put(RemainingDishes.CURRY_RICE, new Stats(10, 10.0f));
        STATS.put(RemainingDishes.RICE_OMELETTE, new Stats(8, 8.0f));
        STATS.put(RemainingDishes.RICE_BALL, new Stats(4, 4.0f));
        STATS.put(RemainingDishes.BEEF_UDON, new Stats(13, 13.0f));
        STATS.put(RemainingDishes.CHICKEN_UDON, new Stats(11, 11.0f));
        STATS.put(RemainingDishes.VEGETABLE_UDON, new Stats(11, 11.0f));
        STATS.put(RemainingDishes.STIR_FRY_NOODLES, new Stats(10, 10.0f));
        STATS.put(RemainingDishes.SHRIMP_DUMPLINGS, new Stats(5, 5.0f));
        STATS.put(RemainingDishes.CHICKEN_POTSTICKERS, new Stats(9, 9.0f));
        STATS.put(RemainingDishes.BEEF_POTSTICKERS, new Stats(11, 11.0f));
        STATS.put(RemainingDishes.PIEROGIES, new Stats(9, 9.0f));
        STATS.put(RemainingDishes.BACON_PIEROGIES, new Stats(10, 10.0f));
        STATS.put(RemainingDishes.CUSTARD_BUNS, new Stats(7, 7.0f));
        STATS.put(RemainingDishes.RED_BEAN_BUNS, new Stats(7, 7.0f));
        STATS.put(RemainingDishes.TAIYAKI, new Stats(6, 6.0f));
        STATS.put(RemainingDishes.TEMPURA_SHRIMP_ROLL, new Stats(7, 5.2f));
        STATS.put(RemainingDishes.DYNAMITE_ROLL, new Stats(7, 5.2f));
        STATS.put(RemainingDishes.KAPPA_ROLL, new Stats(7, 5.2f));
        STATS.put(RemainingDishes.CALIFORNIA_ROLL, new Stats(7, 5.2f));
        STATS.put(RemainingDishes.SALMON_ROE_SUSHI_ROLL, new Stats(6, 4.5f));
        STATS.put(RemainingDishes.RED_BEAN_GLUTINOUS_RICE_BALLS, new Stats(7, 5.2f));
        STATS.put(RemainingDishes.PEANUT_GLUTINOUS_RICE_BALLS, new Stats(7, 5.2f));
        STATS.put(RemainingDishes.SESAME_GLUTINOUS_RICE_BALLS, new Stats(7, 5.2f));
        STATS.put(RemainingDishes.MASHED_POTATOES, new Stats(5, 5.0f));
        STATS.put(RemainingDishes.MASHED_TURNIPS, new Stats(5, 5.0f));
        STATS.put(RemainingDishes.FISH_AND_CHIPS, new Stats(10, 7.5f));
        STATS.put(RemainingDishes.TURKEY_ROAST, new Stats(12, 9.0f));
        STATS.put(RemainingDishes.CHOCOLATE_TRUFFLE, new Stats(5, 3.8f));
        STATS.put(RemainingDishes.DOUBLE_CHOCOLATE_MUFFIN, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.CARROT_MUFFIN, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.CRANBERRY_MUFFIN, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.RAISIN_MUFFIN, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.VANILLA_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.CHOCOLATE_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.MINT_CHOCOLATE_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.COOKIE_DOUGH_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.PEANUT_BUTTER_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.RED_BEAN_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.GREEN_TEA_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.STRAWBERRY_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.BLUEBERRY_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.CRANBERRY_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.COWBERRY_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.COCONUT_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.CHERRY_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.RASPBERRY_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.CARAMEL_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.ORANGE_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.PEACH_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.PINEAPPLE_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.CHORUS_ICE_CREAM, new Stats(3, 2.2f));
        STATS.put(RemainingDishes.SHAVED_ICE, new Stats(2, 1.5f));
        STATS.put(RemainingDishes.STRAWBERRY_SHAVED_ICE, new Stats(2, 1.5f));
        STATS.put(RemainingDishes.BANANA_SHAVED_ICE, new Stats(2, 1.5f));
        STATS.put(RemainingDishes.LEMON_SHAVED_ICE, new Stats(2, 1.5f));
        STATS.put(RemainingDishes.CANDY_APPLE, new Stats(7, 5.2f));
        STATS.put(RemainingDishes.DONUT, new Stats(6, 4.5f));
        STATS.put(RemainingDishes.HONEY_DIP_DONUT, new Stats(6, 4.5f));
        STATS.put(RemainingDishes.GOLDEN_CHOCOLATE_DONUT, new Stats(6, 4.5f));
        STATS.put(RemainingDishes.STRAWBERRY_CHEESECAKE, new Stats(8, 6.0f));
        STATS.put(RemainingDishes.STRAWBERRY_CUPCAKE, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.LEMON_TART, new Stats(6, 3.0f));
        STATS.put(RemainingDishes.CHORUS_PIE, new Stats(8, 4.0f));
        STATS.put(RemainingDishes.POPPED_SORGHUM, new Stats(2, 1.0f));
        STATS.put(RemainingDishes.ENCHANTED_GOLDEN_CARROT, new Stats(8, 4.0f));
        STATS.put(RemainingDishes.ENCHANTED_GLISTERING_MELON_SLICE, new Stats(4, 2.0f));
        STATS.put(RemainingDishes.V7, new Stats(6, 4.5f));
        STATS.put(RemainingDishes.BUBBLE_MILK_TEA, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.CANTALOUPE_BUBBLE_TEA, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.HONEYDEW_MELON_BUBBLE_TEA, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.APPLE_BUBBLE_TEA, new Stats(4, 3.0f));
        STATS.put(RemainingDishes.RED_WINE, new Stats(3, 1.5f));
        STATS.put(RemainingDishes.BEER, new Stats(3, 1.5f));
        STATS.put(RemainingDishes.APPLE_CIDER, new Stats(3, 1.5f));
        STATS.put(RemainingDishes.RICE_WINE, new Stats(3, 1.5f));
        STATS.put(RemainingDishes.VODKA, new Stats(3, 1.5f));
        STATS.put(RemainingDishes.RUM, new Stats(3, 1.5f));
        STATS.put(RemainingDishes.WHISKEY, new Stats(3, 1.5f));
    }

    private GastroUpstreamFoodStats() {}

    public static Optional<Stats> get(SlimefunItemId id) {
        return Optional.ofNullable(STATS.get(id));
    }
}
