package io.github.imazere.gastronomicon.machines;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.GastroCrossAddonIds;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Tools, temperature, containers, and output amounts from upstream ItemSetup. */
public final class GastroRecipeMeta {
    public static final int TOOL_SLOT = 46;

    private static final Map<SlimefunItemId, List<SlimefunItemId>> TOOLS = new HashMap<>();
    private static final Map<SlimefunItemId, MultiStoveTemperature> TEMP = new HashMap<>();
    private static final Map<SlimefunItemId, LogicalItemStack> CONTAINERS = new HashMap<>();
    private static final Map<SlimefunItemId, Integer> AMOUNTS = new HashMap<>();

    static {
        TOOLS.put(Crops.COOKED_CHEVON, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_SQUID, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_MACKEREL, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_EEL, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_TROUT, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_BASS, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_CARP, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_PIKE, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_TUNA, List.of(Tools.FRYING_PAN));
        TOOLS.put(Crops.COOKED_TURKEY, List.of(Tools.FRYING_PAN));
        TOOLS.put(RemainingDishes.COOKED_RICE, List.of(Tools.STEEL_POT));
        TOOLS.put(Foods.NAAN_BREAD, List.of(Tools.ROLLING_PIN));
        TOOLS.put(Foods.FRIED_EGG, List.of(Tools.FRYING_PAN));
        TOOLS.put(Foods.HARD_BOILED_EGG, List.of(Tools.STEEL_POT));
        TOOLS.put(Foods.SCRAMBLED_EGGS, List.of(Tools.FRYING_PAN, Tools.WHISK));
        TOOLS.put(Foods.CUSTARD, List.of(Tools.FRYING_PAN));
        TOOLS.put(Foods.CARAMEL, List.of(Tools.FRYING_PAN));
        TOOLS.put(Foods.BAKED_BEANS, List.of(Tools.BAKING_TRAY));
        TOOLS.put(Foods.TOFU, List.of(Tools.BLENDER));
        TOOLS.put(Foods.TURMERIC_POWDER, List.of(Tools.MORTAR_AND_PESTLE));
        TOOLS.put(Foods.RED_BEAN_PASTE, List.of(Tools.MORTAR_AND_PESTLE));
        TOOLS.put(Foods.TAPIOCA_STARCH, List.of(Tools.MORTAR_AND_PESTLE));
        TOOLS.put(Foods.TAPIOCA_PEARLS, List.of(Machines.MULTI_STOVE));
        TOOLS.put(Foods.GREEK_SALAD, List.of(Materials.KITCHEN_KNIFE));
        TOOLS.put(Foods.CAESAR_SALAD, List.of(Materials.KITCHEN_KNIFE));
        TOOLS.put(Foods.FIDDLEHEAD_SALAD, List.of(Materials.KITCHEN_KNIFE));
        TOOLS.put(Foods.PAN_SEARED_SALMON, List.of(Tools.FRYING_PAN));
        TOOLS.put(Foods.FRIED_SHRIMP, List.of(Tools.FRYING_PAN));
        TOOLS.put(Foods.FRIED_CALAMARI, List.of(Tools.FRYING_PAN));
        TOOLS.put(Foods.TEMPURA_SHRIMP, List.of(Tools.FRYING_PAN));
        TOOLS.put(Foods.TEMPURA_BROCCOLI, List.of(Tools.FRYING_PAN));
        TOOLS.put(Foods.CHICKEN_PESTO_PASTA, List.of(Tools.STEEL_POT, Tools.ROLLING_PIN, Tools.MORTAR_AND_PESTLE));
        TOOLS.put(Foods.SQUID_INK_PASTA, List.of(Tools.FRYING_PAN, Tools.ROLLING_PIN));
        TOOLS.put(Foods.GLOWING_SQUID_INK_PASTA, List.of(Tools.FRYING_PAN, Tools.ROLLING_PIN));
        TOOLS.put(Foods.TUNA_CASSEROLE, List.of(Tools.ROLLING_PIN, Tools.BAKING_TRAY));
        TOOLS.put(Foods.CHICKEN_RAVIOLI, List.of(Tools.FRYING_PAN, Tools.ROLLING_PIN));
        TOOLS.put(Foods.MUSHROOM_RAVIOLI, List.of(Tools.STEEL_POT, Tools.ROLLING_PIN));
        TOOLS.put(Foods.OATMEAL, List.of(Tools.STEEL_POT));
        TOOLS.put(Foods.BARLEY_PORRIDGE, List.of(Tools.STEEL_POT));
        TOOLS.put(Foods.CONGEE, List.of(Tools.STEEL_POT));
        TOOLS.put(Foods.CHICKEN_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.CHICKEN_AND_QUINOA_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.CHICKEN_NOODLE_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.CHICKEN_NOODLE_SOUP_WITH_BOK_CHOY, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.SPLIT_PEA_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.HAM_AND_SPLIT_PEA_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.LENTIL_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.BEEF_AND_LENTIL_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.CARROT_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.MUSHROOM_BARLEY_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(Foods.CHICKEN_BARLEY_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(Foods.BEEF_BARLEY_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(Foods.CREAM_OF_MUSHROOM_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(Foods.CREAM_OF_BROCCOLI_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.CREAM_OF_ASPARAGUS_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.CREAM_OF_CAULIFLOWER_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.MISO_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.GUARDIAN_FIN_SOUP, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.BROCCOLI_CHOWDER, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.SALMON_CHOWDER, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.POTATO_CHOWDER, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(RemainingDishes.CORN_CHOWDER, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.BEEF_STEW, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(RemainingDishes.CLAM_STEW, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(RemainingDishes.CRAB_HOTPOT, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(RemainingDishes.BUTTER_CHICKEN, List.of(Tools.STEEL_POT, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(RemainingDishes.SHRIMP_FRIED_RICE, List.of(Tools.FRYING_PAN, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(RemainingDishes.CURRY_RICE, List.of(Tools.FRYING_PAN, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(RemainingDishes.RICE_OMELETTE, List.of(Tools.FRYING_PAN, Materials.KITCHEN_KNIFE, Tools.PEELER));
        TOOLS.put(RemainingDishes.BEEF_UDON, List.of(Tools.FRYING_PAN));
        TOOLS.put(RemainingDishes.CHICKEN_UDON, List.of(Tools.FRYING_PAN));
        TOOLS.put(RemainingDishes.VEGETABLE_UDON, List.of(Tools.FRYING_PAN, Tools.PEELER));
        TOOLS.put(RemainingDishes.STIR_FRY_NOODLES, List.of(Tools.FRYING_PAN, Tools.PEELER));
        TOOLS.put(RemainingDishes.SHRIMP_DUMPLINGS, List.of(Tools.ROLLING_PIN, Tools.STEEL_POT));
        TOOLS.put(RemainingDishes.CHICKEN_POTSTICKERS, List.of(Tools.ROLLING_PIN, Tools.FRYING_PAN));
        TOOLS.put(RemainingDishes.BEEF_POTSTICKERS, List.of(Tools.ROLLING_PIN, Tools.FRYING_PAN));
        TOOLS.put(RemainingDishes.PIEROGIES, List.of(Tools.ROLLING_PIN, Tools.PEELER, Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.BACON_PIEROGIES, List.of(Tools.ROLLING_PIN, Tools.PEELER, Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.TAIYAKI, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.TEMPURA_SHRIMP_ROLL, List.of(Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.DYNAMITE_ROLL, List.of(Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.KAPPA_ROLL, List.of(Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.CALIFORNIA_ROLL, List.of(Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.SALMON_ROE_SUSHI_ROLL, List.of(Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.RED_BEAN_GLUTINOUS_RICE_BALLS, List.of(Tools.STEEL_POT));
        TOOLS.put(RemainingDishes.PEANUT_GLUTINOUS_RICE_BALLS, List.of(Tools.STEEL_POT));
        TOOLS.put(RemainingDishes.SESAME_GLUTINOUS_RICE_BALLS, List.of(Tools.STEEL_POT));
        TOOLS.put(RemainingDishes.MASHED_POTATOES, List.of(Tools.MORTAR_AND_PESTLE));
        TOOLS.put(RemainingDishes.MASHED_TURNIPS, List.of(Tools.MORTAR_AND_PESTLE));
        TOOLS.put(RemainingDishes.DOUBLE_CHOCOLATE_MUFFIN, List.of(Tools.BAKING_TRAY, Tools.WHISK));
        TOOLS.put(RemainingDishes.CARROT_MUFFIN, List.of(Tools.BAKING_TRAY, Tools.WHISK));
        TOOLS.put(RemainingDishes.CRANBERRY_MUFFIN, List.of(Tools.BAKING_TRAY, Tools.WHISK));
        TOOLS.put(RemainingDishes.RAISIN_MUFFIN, List.of(Tools.BAKING_TRAY, Tools.WHISK));
        TOOLS.put(RemainingDishes.SHAVED_ICE, List.of(Tools.BLENDER));
        TOOLS.put(RemainingDishes.STRAWBERRY_SHAVED_ICE, List.of(Tools.BLENDER));
        TOOLS.put(RemainingDishes.BANANA_SHAVED_ICE, List.of(Tools.BLENDER));
        TOOLS.put(RemainingDishes.LEMON_SHAVED_ICE, List.of(Tools.BLENDER));
        TOOLS.put(RemainingDishes.DONUT, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.HONEY_DIP_DONUT, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.GOLDEN_CHOCOLATE_DONUT, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.STRAWBERRY_CHEESECAKE, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.STRAWBERRY_CUPCAKE, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.LEMON_TART, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.CHORUS_PIE, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.POPPED_SORGHUM, List.of(Tools.BAKING_TRAY));
        TOOLS.put(RemainingDishes.V7, List.of(Tools.BLENDER));
        TOOLS.put(RemainingDishes.APPLE_BUBBLE_TEA, List.of(Tools.BLENDER, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.CANTALOUPE_BUBBLE_TEA, List.of(Tools.BLENDER, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.HONEYDEW_MELON_BUBBLE_TEA, List.of(Tools.BLENDER, Materials.KITCHEN_KNIFE));
        TOOLS.put(RemainingDishes.RED_WINE, List.of(Tools.DISTILLATION_CHAMBER));
        TOOLS.put(RemainingDishes.BEER, List.of(Tools.DISTILLATION_CHAMBER));
        TOOLS.put(RemainingDishes.APPLE_CIDER, List.of(Tools.DISTILLATION_CHAMBER));
        TOOLS.put(RemainingDishes.RICE_WINE, List.of(Tools.DISTILLATION_CHAMBER));
        TOOLS.put(RemainingDishes.VODKA, List.of(Tools.DISTILLATION_CHAMBER));
        TOOLS.put(RemainingDishes.RUM, List.of(Tools.DISTILLATION_CHAMBER));
        TOOLS.put(RemainingDishes.WHISKEY, List.of(Tools.DISTILLATION_CHAMBER));
        TEMP.put(Foods.TOAST, MultiStoveTemperature.LOW);
        TEMP.put(Foods.PEANUT_BUTTER, MultiStoveTemperature.LOW);
        TEMP.put(Foods.FRIED_EGG, MultiStoveTemperature.LOW);
        TEMP.put(Foods.HARD_BOILED_EGG, MultiStoveTemperature.LOW);
        TEMP.put(Foods.CARAMEL, MultiStoveTemperature.LOW);
        TEMP.put(Foods.MARMALADE, MultiStoveTemperature.LOW);
        TEMP.put(Foods.KETCHUP, MultiStoveTemperature.LOW);
        TEMP.put(Foods.BAKED_BEANS, MultiStoveTemperature.LOW);
        TEMP.put(Foods.OATMEAL, MultiStoveTemperature.LOW);
        TEMP.put(Foods.BARLEY_PORRIDGE, MultiStoveTemperature.LOW);
        TEMP.put(Foods.CONGEE, MultiStoveTemperature.LOW);
        TEMP.put(RemainingDishes.BBQ_STEAK, MultiStoveTemperature.HIGH);
        TEMP.put(RemainingDishes.BBQ_PORK, MultiStoveTemperature.HIGH);
        TEMP.put(RemainingDishes.BBQ_CHICKEN, MultiStoveTemperature.HIGH);
        TEMP.put(RemainingDishes.BBQ_MUTTON, MultiStoveTemperature.HIGH);
        TEMP.put(RemainingDishes.TAIYAKI, MultiStoveTemperature.LOW);
        TEMP.put(RemainingDishes.RED_BEAN_GLUTINOUS_RICE_BALLS, MultiStoveTemperature.LOW);
        TEMP.put(RemainingDishes.PEANUT_GLUTINOUS_RICE_BALLS, MultiStoveTemperature.LOW);
        TEMP.put(RemainingDishes.SESAME_GLUTINOUS_RICE_BALLS, MultiStoveTemperature.LOW);
        CONTAINERS.put(Foods.MARMALADE, LogicalItemStack.ofVanilla("minecraft:potion", 1));
        CONTAINERS.put(Foods.KETCHUP, LogicalItemStack.ofVanilla("minecraft:potion", 1));
        CONTAINERS.put(Foods.GREEK_SALAD, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CAESAR_SALAD, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.FIDDLEHEAD_SALAD, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CHICKEN_PESTO_PASTA, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.SQUID_INK_PASTA, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.GLOWING_SQUID_INK_PASTA, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CHICKEN_RAVIOLI, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.MUSHROOM_RAVIOLI, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.OATMEAL, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.BARLEY_PORRIDGE, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CONGEE, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CHICKEN_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CHICKEN_AND_QUINOA_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CHICKEN_NOODLE_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CHICKEN_NOODLE_SOUP_WITH_BOK_CHOY, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.SPLIT_PEA_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.HAM_AND_SPLIT_PEA_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.LENTIL_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.BEEF_AND_LENTIL_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CARROT_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.MUSHROOM_BARLEY_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CHICKEN_BARLEY_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.BEEF_BARLEY_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CREAM_OF_MUSHROOM_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(Foods.CREAM_OF_BROCCOLI_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.CREAM_OF_ASPARAGUS_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.CREAM_OF_CAULIFLOWER_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.MISO_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.GUARDIAN_FIN_SOUP, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.BROCCOLI_CHOWDER, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.SALMON_CHOWDER, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.POTATO_CHOWDER, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.CORN_CHOWDER, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.BEEF_STEW, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.CLAM_STEW, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.CRAB_HOTPOT, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.BUTTER_CHICKEN, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.SHRIMP_FRIED_RICE, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.CURRY_RICE, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.RICE_OMELETTE, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.BEEF_UDON, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.CHICKEN_UDON, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.VEGETABLE_UDON, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.STIR_FRY_NOODLES, LogicalItemStack.ofVanilla("minecraft:bowl", 1));
        CONTAINERS.put(RemainingDishes.SHAVED_ICE, LogicalItemStack.ofSlimefun(Tools.STEEL_BOWL, 1));
        CONTAINERS.put(RemainingDishes.STRAWBERRY_SHAVED_ICE, LogicalItemStack.ofSlimefun(Tools.STEEL_BOWL, 1));
        CONTAINERS.put(RemainingDishes.BANANA_SHAVED_ICE, LogicalItemStack.ofSlimefun(Tools.STEEL_BOWL, 1));
        CONTAINERS.put(RemainingDishes.LEMON_SHAVED_ICE, LogicalItemStack.ofSlimefun(Tools.STEEL_BOWL, 1));
        CONTAINERS.put(RemainingDishes.V7, LogicalItemStack.ofSlimefun(GastroCrossAddonIds.slimefun("tin_can"), 1));
        CONTAINERS.put(RemainingDishes.BUBBLE_MILK_TEA, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.APPLE_BUBBLE_TEA, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.CANTALOUPE_BUBBLE_TEA, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.HONEYDEW_MELON_BUBBLE_TEA, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.RED_WINE, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.BEER, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.APPLE_CIDER, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.RICE_WINE, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.VODKA, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.RUM, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        CONTAINERS.put(RemainingDishes.WHISKEY, LogicalItemStack.ofVanilla("minecraft:glass_bottle", 1));
        AMOUNTS.put(RemainingDishes.RICE_BALL, 3);
        AMOUNTS.put(RemainingDishes.TEMPURA_SHRIMP_ROLL, 3);
        AMOUNTS.put(RemainingDishes.DYNAMITE_ROLL, 3);
        AMOUNTS.put(RemainingDishes.KAPPA_ROLL, 3);
        AMOUNTS.put(RemainingDishes.CALIFORNIA_ROLL, 3);
        AMOUNTS.put(RemainingDishes.SALMON_ROE_SUSHI_ROLL, 3);
        AMOUNTS.put(RemainingDishes.RED_BEAN_GLUTINOUS_RICE_BALLS, 3);
        AMOUNTS.put(RemainingDishes.PEANUT_GLUTINOUS_RICE_BALLS, 3);
        AMOUNTS.put(RemainingDishes.SESAME_GLUTINOUS_RICE_BALLS, 3);
        AMOUNTS.put(RemainingDishes.DOUBLE_CHOCOLATE_MUFFIN, 3);
        AMOUNTS.put(RemainingDishes.CARROT_MUFFIN, 3);
        AMOUNTS.put(RemainingDishes.CRANBERRY_MUFFIN, 3);
        AMOUNTS.put(RemainingDishes.RAISIN_MUFFIN, 3);
        AMOUNTS.put(RemainingDishes.VANILLA_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.CHOCOLATE_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.MINT_CHOCOLATE_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.COOKIE_DOUGH_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.PEANUT_BUTTER_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.RED_BEAN_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.GREEN_TEA_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.STRAWBERRY_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.BLUEBERRY_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.CRANBERRY_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.COWBERRY_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.COCONUT_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.CHERRY_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.RASPBERRY_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.CARAMEL_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.ORANGE_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.PEACH_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.PINEAPPLE_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.CHORUS_ICE_CREAM, 2);
        AMOUNTS.put(RemainingDishes.DONUT, 2);
        AMOUNTS.put(RemainingDishes.HONEY_DIP_DONUT, 2);
        AMOUNTS.put(RemainingDishes.GOLDEN_CHOCOLATE_DONUT, 2);
        AMOUNTS.put(RemainingDishes.STRAWBERRY_CUPCAKE, 2);
        AMOUNTS.put(RemainingDishes.LEMON_TART, 3);
        AMOUNTS.put(Tools.STEEL_WIRE, 8);
        AMOUNTS.put(Tools.STEEL_BOWL, 4);
    }

    private GastroRecipeMeta() {}

    public static List<SlimefunItemId> tools(SlimefunItemId result) {
        return TOOLS.getOrDefault(result, List.of());
    }

    public static boolean hasRequiredTools(BlockMenu menu, SlimefunItemId result) {
        List<SlimefunItemId> required = tools(result);
        if (required.isEmpty()) {
            return true;
        }
        for (SlimefunItemId tool : required) {
            boolean found = false;
            for (int slot : new int[] {TOOL_SLOT, 47, 48, 49, 50, 51}) {
                LogicalItemStack held = menu.get(slot);
                if (held.slimefunId().filter(id -> id.equals(tool)).isPresent()) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    public static MultiStoveTemperature temperature(SlimefunItemId result) {
        return TEMP.getOrDefault(result, MultiStoveTemperature.MEDIUM);
    }

    public static Optional<LogicalItemStack> container(SlimefunItemId result) {
        return Optional.ofNullable(CONTAINERS.get(result));
    }

    public static int outputAmount(SlimefunItemId result) {
        return AMOUNTS.getOrDefault(result, 1);
    }

    public static Map<SlimefunItemId, LogicalItemStack> containers() {
        return Collections.unmodifiableMap(CONTAINERS);
    }
}
