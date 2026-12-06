package io.github.imazere.exoticgarden.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Full ExoticGarden berry + plant catalog (upstream registerBerry / registerPlant).
 *
 * <p>World growth / harvest listeners remain TODO; logical bush ticks live in
 * {@code machines.BushGrowthLogic}.
 */
public final class Plants {
    public static final SlimefunItemId GRAPE = EgIds.id("grape");
    public static final SlimefunItemId GRAPE_BUSH = EgIds.id("grape_bush");
    public static final SlimefunItemId GRAPE_JUICE = EgIds.id("grape_juice");
    public static final SlimefunItemId GRAPE_SMOOTHIE = EgIds.id("grape_smoothie");
    public static final SlimefunItemId GRAPE_JELLY_SANDWICH = EgIds.id("grape_jelly_sandwich");
    public static final SlimefunItemId GRAPE_PIE = EgIds.id("grape_pie");
    public static final SlimefunItemId BLUEBERRY = EgIds.id("blueberry");
    public static final SlimefunItemId BLUEBERRY_BUSH = EgIds.id("blueberry_bush");
    public static final SlimefunItemId BLUEBERRY_JUICE = EgIds.id("blueberry_juice");
    public static final SlimefunItemId BLUEBERRY_SMOOTHIE = EgIds.id("blueberry_smoothie");
    public static final SlimefunItemId BLUEBERRY_JELLY_SANDWICH = EgIds.id("blueberry_jelly_sandwich");
    public static final SlimefunItemId BLUEBERRY_PIE = EgIds.id("blueberry_pie");
    public static final SlimefunItemId ELDERBERRY = EgIds.id("elderberry");
    public static final SlimefunItemId ELDERBERRY_BUSH = EgIds.id("elderberry_bush");
    public static final SlimefunItemId ELDERBERRY_JUICE = EgIds.id("elderberry_juice");
    public static final SlimefunItemId ELDERBERRY_SMOOTHIE = EgIds.id("elderberry_smoothie");
    public static final SlimefunItemId ELDERBERRY_JELLY_SANDWICH = EgIds.id("elderberry_jelly_sandwich");
    public static final SlimefunItemId ELDERBERRY_PIE = EgIds.id("elderberry_pie");
    public static final SlimefunItemId RASPBERRY = EgIds.id("raspberry");
    public static final SlimefunItemId RASPBERRY_BUSH = EgIds.id("raspberry_bush");
    public static final SlimefunItemId RASPBERRY_JUICE = EgIds.id("raspberry_juice");
    public static final SlimefunItemId RASPBERRY_SMOOTHIE = EgIds.id("raspberry_smoothie");
    public static final SlimefunItemId RASPBERRY_JELLY_SANDWICH = EgIds.id("raspberry_jelly_sandwich");
    public static final SlimefunItemId RASPBERRY_PIE = EgIds.id("raspberry_pie");
    public static final SlimefunItemId BLACKBERRY = EgIds.id("blackberry");
    public static final SlimefunItemId BLACKBERRY_BUSH = EgIds.id("blackberry_bush");
    public static final SlimefunItemId BLACKBERRY_JUICE = EgIds.id("blackberry_juice");
    public static final SlimefunItemId BLACKBERRY_SMOOTHIE = EgIds.id("blackberry_smoothie");
    public static final SlimefunItemId BLACKBERRY_JELLY_SANDWICH = EgIds.id("blackberry_jelly_sandwich");
    public static final SlimefunItemId BLACKBERRY_PIE = EgIds.id("blackberry_pie");
    public static final SlimefunItemId CRANBERRY = EgIds.id("cranberry");
    public static final SlimefunItemId CRANBERRY_BUSH = EgIds.id("cranberry_bush");
    public static final SlimefunItemId CRANBERRY_JUICE = EgIds.id("cranberry_juice");
    public static final SlimefunItemId CRANBERRY_SMOOTHIE = EgIds.id("cranberry_smoothie");
    public static final SlimefunItemId CRANBERRY_JELLY_SANDWICH = EgIds.id("cranberry_jelly_sandwich");
    public static final SlimefunItemId CRANBERRY_PIE = EgIds.id("cranberry_pie");
    public static final SlimefunItemId COWBERRY = EgIds.id("cowberry");
    public static final SlimefunItemId COWBERRY_BUSH = EgIds.id("cowberry_bush");
    public static final SlimefunItemId COWBERRY_JUICE = EgIds.id("cowberry_juice");
    public static final SlimefunItemId COWBERRY_SMOOTHIE = EgIds.id("cowberry_smoothie");
    public static final SlimefunItemId COWBERRY_JELLY_SANDWICH = EgIds.id("cowberry_jelly_sandwich");
    public static final SlimefunItemId COWBERRY_PIE = EgIds.id("cowberry_pie");
    public static final SlimefunItemId STRAWBERRY = EgIds.id("strawberry");
    public static final SlimefunItemId STRAWBERRY_BUSH = EgIds.id("strawberry_bush");
    public static final SlimefunItemId STRAWBERRY_JUICE = EgIds.id("strawberry_juice");
    public static final SlimefunItemId STRAWBERRY_SMOOTHIE = EgIds.id("strawberry_smoothie");
    public static final SlimefunItemId STRAWBERRY_JELLY_SANDWICH = EgIds.id("strawberry_jelly_sandwich");
    public static final SlimefunItemId STRAWBERRY_PIE = EgIds.id("strawberry_pie");

    public static final SlimefunItemId TOMATO = EgIds.id("tomato");
    public static final SlimefunItemId TOMATO_BUSH = EgIds.id("tomato_bush");
    public static final SlimefunItemId LETTUCE = EgIds.id("lettuce");
    public static final SlimefunItemId LETTUCE_BUSH = EgIds.id("lettuce_bush");
    public static final SlimefunItemId TEA_LEAF = EgIds.id("tea_leaf");
    public static final SlimefunItemId TEA_LEAF_BUSH = EgIds.id("tea_leaf_bush");
    public static final SlimefunItemId CABBAGE = EgIds.id("cabbage");
    public static final SlimefunItemId CABBAGE_BUSH = EgIds.id("cabbage_bush");
    public static final SlimefunItemId SWEET_POTATO = EgIds.id("sweet_potato");
    public static final SlimefunItemId SWEET_POTATO_BUSH = EgIds.id("sweet_potato_bush");
    public static final SlimefunItemId MUSTARD_SEED = EgIds.id("mustard_seed");
    public static final SlimefunItemId MUSTARD_SEED_BUSH = EgIds.id("mustard_seed_bush");
    public static final SlimefunItemId CURRY_LEAF = EgIds.id("curry_leaf");
    public static final SlimefunItemId CURRY_LEAF_BUSH = EgIds.id("curry_leaf_bush");
    public static final SlimefunItemId ONION = EgIds.id("onion");
    public static final SlimefunItemId ONION_BUSH = EgIds.id("onion_bush");
    public static final SlimefunItemId GARLIC = EgIds.id("garlic");
    public static final SlimefunItemId GARLIC_BUSH = EgIds.id("garlic_bush");
    public static final SlimefunItemId CILANTRO = EgIds.id("cilantro");
    public static final SlimefunItemId CILANTRO_BUSH = EgIds.id("cilantro_bush");
    public static final SlimefunItemId BLACK_PEPPER = EgIds.id("black_pepper");
    public static final SlimefunItemId BLACK_PEPPER_BUSH = EgIds.id("black_pepper_bush");
    public static final SlimefunItemId CORN = EgIds.id("corn");
    public static final SlimefunItemId CORN_BUSH = EgIds.id("corn_bush");
    public static final SlimefunItemId PINEAPPLE = EgIds.id("pineapple");
    public static final SlimefunItemId PINEAPPLE_BUSH = EgIds.id("pineapple_bush");
    public static final SlimefunItemId RED_BELL_PEPPER = EgIds.id("red_bell_pepper");
    public static final SlimefunItemId RED_BELL_PEPPER_BUSH = EgIds.id("red_bell_pepper_bush");

    /** All placeable bush/plant blocks that receive logical growth ticks. */
    public static final List<SlimefunItemId> ALL_BUSHES = List.of(
            GRAPE_BUSH, BLUEBERRY_BUSH, ELDERBERRY_BUSH, RASPBERRY_BUSH, BLACKBERRY_BUSH, CRANBERRY_BUSH, COWBERRY_BUSH, STRAWBERRY_BUSH, TOMATO_BUSH, LETTUCE_BUSH, TEA_LEAF_BUSH, CABBAGE_BUSH, SWEET_POTATO_BUSH, MUSTARD_SEED_BUSH, CURRY_LEAF_BUSH, ONION_BUSH, GARLIC_BUSH, CILANTRO_BUSH, BLACK_PEPPER_BUSH, CORN_BUSH, PINEAPPLE_BUSH, RED_BELL_PEPPER_BUSH
    );

    private Plants() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, EgIds.item(GRAPE, "Grape"));
        bridge.registerBoundMachine(items, EgIds.item(GRAPE_BUSH, "Grape Bush"));
        bridge.registerBoundItem(items, EgIds.item(GRAPE_JUICE, "Grape Juice"));
        bridge.registerBoundItem(items, EgIds.item(GRAPE_SMOOTHIE, "Grape Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(GRAPE_JELLY_SANDWICH, "Grape Jelly Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(GRAPE_PIE, "Grape Pie"));
        bridge.registerBoundItem(items, EgIds.item(BLUEBERRY, "Blueberry"));
        bridge.registerBoundMachine(items, EgIds.item(BLUEBERRY_BUSH, "Blueberry Bush"));
        bridge.registerBoundItem(items, EgIds.item(BLUEBERRY_JUICE, "Blueberry Juice"));
        bridge.registerBoundItem(items, EgIds.item(BLUEBERRY_SMOOTHIE, "Blueberry Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(BLUEBERRY_JELLY_SANDWICH, "Blueberry Jelly Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(BLUEBERRY_PIE, "Blueberry Pie"));
        bridge.registerBoundItem(items, EgIds.item(ELDERBERRY, "Elderberry"));
        bridge.registerBoundMachine(items, EgIds.item(ELDERBERRY_BUSH, "Elderberry Bush"));
        bridge.registerBoundItem(items, EgIds.item(ELDERBERRY_JUICE, "Elderberry Juice"));
        bridge.registerBoundItem(items, EgIds.item(ELDERBERRY_SMOOTHIE, "Elderberry Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(ELDERBERRY_JELLY_SANDWICH, "Elderberry Jelly Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(ELDERBERRY_PIE, "Elderberry Pie"));
        bridge.registerBoundItem(items, EgIds.item(RASPBERRY, "Raspberry"));
        bridge.registerBoundMachine(items, EgIds.item(RASPBERRY_BUSH, "Raspberry Bush"));
        bridge.registerBoundItem(items, EgIds.item(RASPBERRY_JUICE, "Raspberry Juice"));
        bridge.registerBoundItem(items, EgIds.item(RASPBERRY_SMOOTHIE, "Raspberry Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(RASPBERRY_JELLY_SANDWICH, "Raspberry Jelly Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(RASPBERRY_PIE, "Raspberry Pie"));
        bridge.registerBoundItem(items, EgIds.item(BLACKBERRY, "Blackberry"));
        bridge.registerBoundMachine(items, EgIds.item(BLACKBERRY_BUSH, "Blackberry Bush"));
        bridge.registerBoundItem(items, EgIds.item(BLACKBERRY_JUICE, "Blackberry Juice"));
        bridge.registerBoundItem(items, EgIds.item(BLACKBERRY_SMOOTHIE, "Blackberry Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(BLACKBERRY_JELLY_SANDWICH, "Blackberry Jelly Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(BLACKBERRY_PIE, "Blackberry Pie"));
        bridge.registerBoundItem(items, EgIds.item(CRANBERRY, "Cranberry"));
        bridge.registerBoundMachine(items, EgIds.item(CRANBERRY_BUSH, "Cranberry Bush"));
        bridge.registerBoundItem(items, EgIds.item(CRANBERRY_JUICE, "Cranberry Juice"));
        bridge.registerBoundItem(items, EgIds.item(CRANBERRY_SMOOTHIE, "Cranberry Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(CRANBERRY_JELLY_SANDWICH, "Cranberry Jelly Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(CRANBERRY_PIE, "Cranberry Pie"));
        bridge.registerBoundItem(items, EgIds.item(COWBERRY, "Cowberry"));
        bridge.registerBoundMachine(items, EgIds.item(COWBERRY_BUSH, "Cowberry Bush"));
        bridge.registerBoundItem(items, EgIds.item(COWBERRY_JUICE, "Cowberry Juice"));
        bridge.registerBoundItem(items, EgIds.item(COWBERRY_SMOOTHIE, "Cowberry Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(COWBERRY_JELLY_SANDWICH, "Cowberry Jelly Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(COWBERRY_PIE, "Cowberry Pie"));
        bridge.registerBoundItem(items, EgIds.item(STRAWBERRY, "Strawberry"));
        bridge.registerBoundMachine(items, EgIds.item(STRAWBERRY_BUSH, "Strawberry Bush"));
        bridge.registerBoundItem(items, EgIds.item(STRAWBERRY_JUICE, "Strawberry Juice"));
        bridge.registerBoundItem(items, EgIds.item(STRAWBERRY_SMOOTHIE, "Strawberry Smoothie"));
        bridge.registerBoundItem(items, EgIds.item(STRAWBERRY_JELLY_SANDWICH, "Strawberry Jelly Sandwich"));
        bridge.registerBoundItem(items, EgIds.item(STRAWBERRY_PIE, "Strawberry Pie"));

        bridge.registerBoundItem(items, EgIds.item(TOMATO, "Tomato"));
        bridge.registerBoundMachine(items, EgIds.item(TOMATO_BUSH, "Tomato Plant"));
        bridge.registerBoundItem(items, EgIds.item(LETTUCE, "Lettuce"));
        bridge.registerBoundMachine(items, EgIds.item(LETTUCE_BUSH, "Lettuce Plant"));
        bridge.registerBoundItem(items, EgIds.item(TEA_LEAF, "Tea Leaf"));
        bridge.registerBoundMachine(items, EgIds.item(TEA_LEAF_BUSH, "Tea Leaf Plant"));
        bridge.registerBoundItem(items, EgIds.item(CABBAGE, "Cabbage"));
        bridge.registerBoundMachine(items, EgIds.item(CABBAGE_BUSH, "Cabbage Plant"));
        bridge.registerBoundItem(items, EgIds.item(SWEET_POTATO, "Sweet Potato"));
        bridge.registerBoundMachine(items, EgIds.item(SWEET_POTATO_BUSH, "Sweet Potato Plant"));
        bridge.registerBoundItem(items, EgIds.item(MUSTARD_SEED, "Mustard Seed"));
        bridge.registerBoundMachine(items, EgIds.item(MUSTARD_SEED_BUSH, "Mustard Seed Plant"));
        bridge.registerBoundItem(items, EgIds.item(CURRY_LEAF, "Curry Leaf"));
        bridge.registerBoundMachine(items, EgIds.item(CURRY_LEAF_BUSH, "Curry Leaf Plant"));
        bridge.registerBoundItem(items, EgIds.item(ONION, "Onion"));
        bridge.registerBoundMachine(items, EgIds.item(ONION_BUSH, "Onion Plant"));
        bridge.registerBoundItem(items, EgIds.item(GARLIC, "Garlic"));
        bridge.registerBoundMachine(items, EgIds.item(GARLIC_BUSH, "Garlic Plant"));
        bridge.registerBoundItem(items, EgIds.item(CILANTRO, "Cilantro"));
        bridge.registerBoundMachine(items, EgIds.item(CILANTRO_BUSH, "Cilantro Plant"));
        bridge.registerBoundItem(items, EgIds.item(BLACK_PEPPER, "Black Pepper"));
        bridge.registerBoundMachine(items, EgIds.item(BLACK_PEPPER_BUSH, "Black Pepper Plant"));
        bridge.registerBoundItem(items, EgIds.item(CORN, "Corn"));
        bridge.registerBoundMachine(items, EgIds.item(CORN_BUSH, "Corn Plant"));
        bridge.registerBoundItem(items, EgIds.item(PINEAPPLE, "Pineapple"));
        bridge.registerBoundMachine(items, EgIds.item(PINEAPPLE_BUSH, "Pineapple Plant"));
        bridge.registerBoundItem(items, EgIds.item(RED_BELL_PEPPER, "Red Bell Pepper"));
        bridge.registerBoundMachine(items, EgIds.item(RED_BELL_PEPPER_BUSH, "Red Bell Pepper Plant"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(GRAPE, Foods.HARVEST_BUSH, List.of(GRAPE_BUSH)));
        recipes.register(new SlimefunRecipe(GRAPE_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GRAPE_JUICE, Foods.JUICER, List.of(GRAPE)));
        recipes.register(new SlimefunRecipe(GRAPE_SMOOTHIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GRAPE_JUICE, Foods.ICE_CUBE)));
        recipes.register(new SlimefunRecipe(GRAPE_JELLY_SANDWICH, Foods.KITCHEN, List.of(GRAPE_JUICE)));
        recipes.register(new SlimefunRecipe(GRAPE_PIE, Foods.KITCHEN, List.of(GRAPE)));
        recipes.register(new SlimefunRecipe(BLUEBERRY, Foods.HARVEST_BUSH, List.of(BLUEBERRY_BUSH)));
        recipes.register(new SlimefunRecipe(BLUEBERRY_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BLUEBERRY_JUICE, Foods.JUICER, List.of(BLUEBERRY)));
        recipes.register(new SlimefunRecipe(BLUEBERRY_SMOOTHIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BLUEBERRY_JUICE, Foods.ICE_CUBE)));
        recipes.register(new SlimefunRecipe(BLUEBERRY_JELLY_SANDWICH, Foods.KITCHEN, List.of(BLUEBERRY_JUICE)));
        recipes.register(new SlimefunRecipe(BLUEBERRY_PIE, Foods.KITCHEN, List.of(BLUEBERRY)));
        recipes.register(new SlimefunRecipe(ELDERBERRY, Foods.HARVEST_BUSH, List.of(ELDERBERRY_BUSH)));
        recipes.register(new SlimefunRecipe(ELDERBERRY_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ELDERBERRY_JUICE, Foods.JUICER, List.of(ELDERBERRY)));
        recipes.register(new SlimefunRecipe(ELDERBERRY_SMOOTHIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ELDERBERRY_JUICE, Foods.ICE_CUBE)));
        recipes.register(new SlimefunRecipe(ELDERBERRY_JELLY_SANDWICH, Foods.KITCHEN, List.of(ELDERBERRY_JUICE)));
        recipes.register(new SlimefunRecipe(ELDERBERRY_PIE, Foods.KITCHEN, List.of(ELDERBERRY)));
        recipes.register(new SlimefunRecipe(RASPBERRY, Foods.HARVEST_BUSH, List.of(RASPBERRY_BUSH)));
        recipes.register(new SlimefunRecipe(RASPBERRY_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RASPBERRY_JUICE, Foods.JUICER, List.of(RASPBERRY)));
        recipes.register(new SlimefunRecipe(RASPBERRY_SMOOTHIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(RASPBERRY_JUICE, Foods.ICE_CUBE)));
        recipes.register(new SlimefunRecipe(RASPBERRY_JELLY_SANDWICH, Foods.KITCHEN, List.of(RASPBERRY_JUICE)));
        recipes.register(new SlimefunRecipe(RASPBERRY_PIE, Foods.KITCHEN, List.of(RASPBERRY)));
        recipes.register(new SlimefunRecipe(BLACKBERRY, Foods.HARVEST_BUSH, List.of(BLACKBERRY_BUSH)));
        recipes.register(new SlimefunRecipe(BLACKBERRY_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BLACKBERRY_JUICE, Foods.JUICER, List.of(BLACKBERRY)));
        recipes.register(new SlimefunRecipe(BLACKBERRY_SMOOTHIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BLACKBERRY_JUICE, Foods.ICE_CUBE)));
        recipes.register(new SlimefunRecipe(BLACKBERRY_JELLY_SANDWICH, Foods.KITCHEN, List.of(BLACKBERRY_JUICE)));
        recipes.register(new SlimefunRecipe(BLACKBERRY_PIE, Foods.KITCHEN, List.of(BLACKBERRY)));
        recipes.register(new SlimefunRecipe(CRANBERRY, Foods.HARVEST_BUSH, List.of(CRANBERRY_BUSH)));
        recipes.register(new SlimefunRecipe(CRANBERRY_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CRANBERRY_JUICE, Foods.JUICER, List.of(CRANBERRY)));
        recipes.register(new SlimefunRecipe(CRANBERRY_SMOOTHIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(CRANBERRY_JUICE, Foods.ICE_CUBE)));
        recipes.register(new SlimefunRecipe(CRANBERRY_JELLY_SANDWICH, Foods.KITCHEN, List.of(CRANBERRY_JUICE)));
        recipes.register(new SlimefunRecipe(CRANBERRY_PIE, Foods.KITCHEN, List.of(CRANBERRY)));
        recipes.register(new SlimefunRecipe(COWBERRY, Foods.HARVEST_BUSH, List.of(COWBERRY_BUSH)));
        recipes.register(new SlimefunRecipe(COWBERRY_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COWBERRY_JUICE, Foods.JUICER, List.of(COWBERRY)));
        recipes.register(new SlimefunRecipe(COWBERRY_SMOOTHIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COWBERRY_JUICE, Foods.ICE_CUBE)));
        recipes.register(new SlimefunRecipe(COWBERRY_JELLY_SANDWICH, Foods.KITCHEN, List.of(COWBERRY_JUICE)));
        recipes.register(new SlimefunRecipe(COWBERRY_PIE, Foods.KITCHEN, List.of(COWBERRY)));
        recipes.register(new SlimefunRecipe(STRAWBERRY, Foods.HARVEST_BUSH, List.of(STRAWBERRY_BUSH)));
        recipes.register(new SlimefunRecipe(STRAWBERRY_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(STRAWBERRY_JUICE, Foods.JUICER, List.of(STRAWBERRY)));
        recipes.register(new SlimefunRecipe(STRAWBERRY_SMOOTHIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STRAWBERRY_JUICE, Foods.ICE_CUBE)));
        recipes.register(new SlimefunRecipe(STRAWBERRY_JELLY_SANDWICH, Foods.KITCHEN, List.of(STRAWBERRY_JUICE)));
        recipes.register(new SlimefunRecipe(STRAWBERRY_PIE, Foods.KITCHEN, List.of(STRAWBERRY)));

        recipes.register(new SlimefunRecipe(TOMATO, Foods.HARVEST_BUSH, List.of(TOMATO_BUSH)));
        recipes.register(new SlimefunRecipe(TOMATO_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LETTUCE, Foods.HARVEST_BUSH, List.of(LETTUCE_BUSH)));
        recipes.register(new SlimefunRecipe(LETTUCE_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TEA_LEAF, Foods.HARVEST_BUSH, List.of(TEA_LEAF_BUSH)));
        recipes.register(new SlimefunRecipe(TEA_LEAF_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CABBAGE, Foods.HARVEST_BUSH, List.of(CABBAGE_BUSH)));
        recipes.register(new SlimefunRecipe(CABBAGE_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SWEET_POTATO, Foods.HARVEST_BUSH, List.of(SWEET_POTATO_BUSH)));
        recipes.register(new SlimefunRecipe(SWEET_POTATO_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MUSTARD_SEED, Foods.HARVEST_BUSH, List.of(MUSTARD_SEED_BUSH)));
        recipes.register(new SlimefunRecipe(MUSTARD_SEED_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CURRY_LEAF, Foods.HARVEST_BUSH, List.of(CURRY_LEAF_BUSH)));
        recipes.register(new SlimefunRecipe(CURRY_LEAF_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ONION, Foods.HARVEST_BUSH, List.of(ONION_BUSH)));
        recipes.register(new SlimefunRecipe(ONION_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GARLIC, Foods.HARVEST_BUSH, List.of(GARLIC_BUSH)));
        recipes.register(new SlimefunRecipe(GARLIC_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CILANTRO, Foods.HARVEST_BUSH, List.of(CILANTRO_BUSH)));
        recipes.register(new SlimefunRecipe(CILANTRO_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BLACK_PEPPER, Foods.HARVEST_BUSH, List.of(BLACK_PEPPER_BUSH)));
        recipes.register(new SlimefunRecipe(BLACK_PEPPER_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CORN, Foods.HARVEST_BUSH, List.of(CORN_BUSH)));
        recipes.register(new SlimefunRecipe(CORN_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PINEAPPLE, Foods.HARVEST_BUSH, List.of(PINEAPPLE_BUSH)));
        recipes.register(new SlimefunRecipe(PINEAPPLE_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RED_BELL_PEPPER, Foods.HARVEST_BUSH, List.of(RED_BELL_PEPPER_BUSH)));
        recipes.register(new SlimefunRecipe(RED_BELL_PEPPER_BUSH, Foods.BREAKING_GRASS, Collections.emptyList()));
    }
}
