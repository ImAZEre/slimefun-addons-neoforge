package io.github.imazere.exoticgarden.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Full ExoticGarden fruit-tree catalog (upstream registerTree).
 *
 * <p>Structure NBT packs under {@code data/exoticgarden/structure/trees/} are converted from
 * upstream ExoticGarden GPL {@code *_TREE.schematic} assets (vanilla log/leaves/player_head
 * palette). Fruit items register as {@code BoundBlock} so tree NBT fruit markers can resolve to
 * placeable SF fruit blocks (heads remain vanilla until a StructureProcessor remaps them). Sapling
 * {@code placeBlock} remains the marker fallback. Saplings register as BoundMachine so place→BE
 * attaches {@code SaplingGrowthLogic} MachineDefinitions. Live StructureTemplate paste on grow
 * is wired via {@code SaplingStructurePasteEvents} (logical tick marks {@code pendingPaste};
 * successful paste removes the sapling world machine + menu).
 */
public final class Trees {
    public static final SlimefunItemId OAK_APPLE = EgIds.id("oak_apple");
    public static final SlimefunItemId OAK_APPLE_SAPLING = EgIds.id("oak_apple_sapling");
    public static final SlimefunItemId OAK_APPLE_JUICE = EgIds.id("oak_apple_juice");
    public static final SlimefunItemId OAK_APPLE_PIE = EgIds.id("oak_apple_pie");
    public static final SlimefunItemId COCONUT = EgIds.id("coconut");
    public static final SlimefunItemId COCONUT_SAPLING = EgIds.id("coconut_sapling");
    public static final SlimefunItemId COCONUT_MILK = EgIds.id("coconut_milk");
    public static final SlimefunItemId CHERRY = EgIds.id("cherry");
    public static final SlimefunItemId CHERRY_SAPLING = EgIds.id("cherry_sapling");
    public static final SlimefunItemId CHERRY_JUICE = EgIds.id("cherry_juice");
    public static final SlimefunItemId CHERRY_PIE = EgIds.id("cherry_pie");
    public static final SlimefunItemId POMEGRANATE = EgIds.id("pomegranate");
    public static final SlimefunItemId POMEGRANATE_SAPLING = EgIds.id("pomegranate_sapling");
    public static final SlimefunItemId POMEGRANATE_JUICE = EgIds.id("pomegranate_juice");
    public static final SlimefunItemId POMEGRANATE_PIE = EgIds.id("pomegranate_pie");
    public static final SlimefunItemId LEMON = EgIds.id("lemon");
    public static final SlimefunItemId LEMON_SAPLING = EgIds.id("lemon_sapling");
    public static final SlimefunItemId LEMON_JUICE = EgIds.id("lemon_juice");
    public static final SlimefunItemId LEMON_PIE = EgIds.id("lemon_pie");
    public static final SlimefunItemId PLUM = EgIds.id("plum");
    public static final SlimefunItemId PLUM_SAPLING = EgIds.id("plum_sapling");
    public static final SlimefunItemId PLUM_JUICE = EgIds.id("plum_juice");
    public static final SlimefunItemId PLUM_PIE = EgIds.id("plum_pie");
    public static final SlimefunItemId LIME = EgIds.id("lime");
    public static final SlimefunItemId LIME_SAPLING = EgIds.id("lime_sapling");
    public static final SlimefunItemId LIME_JUICE = EgIds.id("lime_juice");
    public static final SlimefunItemId LIME_PIE = EgIds.id("lime_pie");
    public static final SlimefunItemId ORANGE = EgIds.id("orange");
    public static final SlimefunItemId ORANGE_SAPLING = EgIds.id("orange_sapling");
    public static final SlimefunItemId ORANGE_JUICE = EgIds.id("orange_juice");
    public static final SlimefunItemId ORANGE_PIE = EgIds.id("orange_pie");
    public static final SlimefunItemId PEACH = EgIds.id("peach");
    public static final SlimefunItemId PEACH_SAPLING = EgIds.id("peach_sapling");
    public static final SlimefunItemId PEACH_JUICE = EgIds.id("peach_juice");
    public static final SlimefunItemId PEACH_PIE = EgIds.id("peach_pie");
    public static final SlimefunItemId PEAR = EgIds.id("pear");
    public static final SlimefunItemId PEAR_SAPLING = EgIds.id("pear_sapling");
    public static final SlimefunItemId PEAR_JUICE = EgIds.id("pear_juice");
    public static final SlimefunItemId PEAR_PIE = EgIds.id("pear_pie");
    public static final SlimefunItemId DRAGON_FRUIT = EgIds.id("dragon_fruit");
    public static final SlimefunItemId DRAGON_FRUIT_SAPLING = EgIds.id("dragon_fruit_sapling");
    public static final SlimefunItemId DRAGON_FRUIT_JUICE = EgIds.id("dragon_fruit_juice");
    public static final SlimefunItemId DRAGON_FRUIT_PIE = EgIds.id("dragon_fruit_pie");

    /** All fruit-tree saplings (upstream registerTree sapling stacks). */
    public static final List<SlimefunItemId> ALL_SAPLINGS = List.of(
            OAK_APPLE_SAPLING,
            COCONUT_SAPLING,
            CHERRY_SAPLING,
            POMEGRANATE_SAPLING,
            LEMON_SAPLING,
            PLUM_SAPLING,
            LIME_SAPLING,
            ORANGE_SAPLING,
            PEACH_SAPLING,
            PEAR_SAPLING,
            DRAGON_FRUIT_SAPLING);

    /** Datapack structure id for a sapling ({@code exoticgarden:trees/<path>}). */
    public static String schematicId(SlimefunItemId saplingId) {
        return saplingId.namespace() + ":trees/" + saplingId.path();
    }

    private Trees() {}

    /** Fruit BoundBlock ids (tree NBT head markers / harvest placeables). */
    public static final List<SlimefunItemId> ALL_FRUIT_BLOCKS = List.of(
            OAK_APPLE,
            COCONUT,
            CHERRY,
            POMEGRANATE,
            LEMON,
            PLUM,
            LIME,
            ORANGE,
            PEACH,
            PEAR,
            DRAGON_FRUIT);

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, EgIds.item(OAK_APPLE_SAPLING, "Oak Apple Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(OAK_APPLE, "Oak Apple"));
        bridge.registerBoundItem(items, EgIds.item(OAK_APPLE_JUICE, "Oak Apple Juice"));
        bridge.registerBoundItem(items, EgIds.item(OAK_APPLE_PIE, "Oak Apple Pie"));
        bridge.registerBoundMachine(items, EgIds.item(COCONUT_SAPLING, "Coconut Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(COCONUT, "Coconut"));
        bridge.registerBoundItem(items, EgIds.item(COCONUT_MILK, "Coconut Milk"));
        bridge.registerBoundMachine(items, EgIds.item(CHERRY_SAPLING, "Cherry Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(CHERRY, "Cherry"));
        bridge.registerBoundItem(items, EgIds.item(CHERRY_JUICE, "Cherry Juice"));
        bridge.registerBoundItem(items, EgIds.item(CHERRY_PIE, "Cherry Pie"));
        bridge.registerBoundMachine(items, EgIds.item(POMEGRANATE_SAPLING, "Pomegranate Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(POMEGRANATE, "Pomegranate"));
        bridge.registerBoundItem(items, EgIds.item(POMEGRANATE_JUICE, "Pomegranate Juice"));
        bridge.registerBoundItem(items, EgIds.item(POMEGRANATE_PIE, "Pomegranate Pie"));
        bridge.registerBoundMachine(items, EgIds.item(LEMON_SAPLING, "Lemon Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(LEMON, "Lemon"));
        bridge.registerBoundItem(items, EgIds.item(LEMON_JUICE, "Lemon Juice"));
        bridge.registerBoundItem(items, EgIds.item(LEMON_PIE, "Lemon Pie"));
        bridge.registerBoundMachine(items, EgIds.item(PLUM_SAPLING, "Plum Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(PLUM, "Plum"));
        bridge.registerBoundItem(items, EgIds.item(PLUM_JUICE, "Plum Juice"));
        bridge.registerBoundItem(items, EgIds.item(PLUM_PIE, "Plum Pie"));
        bridge.registerBoundMachine(items, EgIds.item(LIME_SAPLING, "Lime Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(LIME, "Lime"));
        bridge.registerBoundItem(items, EgIds.item(LIME_JUICE, "Lime Juice"));
        bridge.registerBoundItem(items, EgIds.item(LIME_PIE, "Lime Pie"));
        bridge.registerBoundMachine(items, EgIds.item(ORANGE_SAPLING, "Orange Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(ORANGE, "Orange"));
        bridge.registerBoundItem(items, EgIds.item(ORANGE_JUICE, "Orange Juice"));
        bridge.registerBoundItem(items, EgIds.item(ORANGE_PIE, "Orange Pie"));
        bridge.registerBoundMachine(items, EgIds.item(PEACH_SAPLING, "Peach Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(PEACH, "Peach"));
        bridge.registerBoundItem(items, EgIds.item(PEACH_JUICE, "Peach Juice"));
        bridge.registerBoundItem(items, EgIds.item(PEACH_PIE, "Peach Pie"));
        bridge.registerBoundMachine(items, EgIds.item(PEAR_SAPLING, "Pear Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(PEAR, "Pear"));
        bridge.registerBoundItem(items, EgIds.item(PEAR_JUICE, "Pear Juice"));
        bridge.registerBoundItem(items, EgIds.item(PEAR_PIE, "Pear Pie"));
        bridge.registerBoundMachine(items, EgIds.item(DRAGON_FRUIT_SAPLING, "Dragon Fruit Sapling"));
        bridge.registerBoundBlock(items, EgIds.item(DRAGON_FRUIT, "Dragon Fruit"));
        bridge.registerBoundItem(items, EgIds.item(DRAGON_FRUIT_JUICE, "Dragon Fruit Juice"));
        bridge.registerBoundItem(items, EgIds.item(DRAGON_FRUIT_PIE, "Dragon Fruit Pie"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(OAK_APPLE_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(OAK_APPLE, Foods.HARVEST_TREE, List.of(OAK_APPLE_SAPLING)));
        recipes.register(new SlimefunRecipe(OAK_APPLE_JUICE, Foods.JUICER, List.of(OAK_APPLE)));
        recipes.register(new SlimefunRecipe(OAK_APPLE_PIE, Foods.KITCHEN, List.of(OAK_APPLE)));
        recipes.register(new SlimefunRecipe(COCONUT_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COCONUT, Foods.HARVEST_TREE, List.of(COCONUT_SAPLING)));
        recipes.register(new SlimefunRecipe(COCONUT_MILK, Foods.JUICER, List.of(COCONUT)));
        recipes.register(new SlimefunRecipe(CHERRY_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CHERRY, Foods.HARVEST_TREE, List.of(CHERRY_SAPLING)));
        recipes.register(new SlimefunRecipe(CHERRY_JUICE, Foods.JUICER, List.of(CHERRY)));
        recipes.register(new SlimefunRecipe(CHERRY_PIE, Foods.KITCHEN, List.of(CHERRY)));
        recipes.register(new SlimefunRecipe(POMEGRANATE_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(POMEGRANATE, Foods.HARVEST_TREE, List.of(POMEGRANATE_SAPLING)));
        recipes.register(new SlimefunRecipe(POMEGRANATE_JUICE, Foods.JUICER, List.of(POMEGRANATE)));
        recipes.register(new SlimefunRecipe(POMEGRANATE_PIE, Foods.KITCHEN, List.of(POMEGRANATE)));
        recipes.register(new SlimefunRecipe(LEMON_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LEMON, Foods.HARVEST_TREE, List.of(LEMON_SAPLING)));
        recipes.register(new SlimefunRecipe(LEMON_JUICE, Foods.JUICER, List.of(LEMON)));
        recipes.register(new SlimefunRecipe(LEMON_PIE, Foods.KITCHEN, List.of(LEMON)));
        recipes.register(new SlimefunRecipe(PLUM_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PLUM, Foods.HARVEST_TREE, List.of(PLUM_SAPLING)));
        recipes.register(new SlimefunRecipe(PLUM_JUICE, Foods.JUICER, List.of(PLUM)));
        recipes.register(new SlimefunRecipe(PLUM_PIE, Foods.KITCHEN, List.of(PLUM)));
        recipes.register(new SlimefunRecipe(LIME_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LIME, Foods.HARVEST_TREE, List.of(LIME_SAPLING)));
        recipes.register(new SlimefunRecipe(LIME_JUICE, Foods.JUICER, List.of(LIME)));
        recipes.register(new SlimefunRecipe(LIME_PIE, Foods.KITCHEN, List.of(LIME)));
        recipes.register(new SlimefunRecipe(ORANGE_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ORANGE, Foods.HARVEST_TREE, List.of(ORANGE_SAPLING)));
        recipes.register(new SlimefunRecipe(ORANGE_JUICE, Foods.JUICER, List.of(ORANGE)));
        recipes.register(new SlimefunRecipe(ORANGE_PIE, Foods.KITCHEN, List.of(ORANGE)));
        recipes.register(new SlimefunRecipe(PEACH_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PEACH, Foods.HARVEST_TREE, List.of(PEACH_SAPLING)));
        recipes.register(new SlimefunRecipe(PEACH_JUICE, Foods.JUICER, List.of(PEACH)));
        recipes.register(new SlimefunRecipe(PEACH_PIE, Foods.KITCHEN, List.of(PEACH)));
        recipes.register(new SlimefunRecipe(PEAR_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PEAR, Foods.HARVEST_TREE, List.of(PEAR_SAPLING)));
        recipes.register(new SlimefunRecipe(PEAR_JUICE, Foods.JUICER, List.of(PEAR)));
        recipes.register(new SlimefunRecipe(PEAR_PIE, Foods.KITCHEN, List.of(PEAR)));
        recipes.register(new SlimefunRecipe(DRAGON_FRUIT_SAPLING, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DRAGON_FRUIT, Foods.HARVEST_TREE, List.of(DRAGON_FRUIT_SAPLING)));
        recipes.register(new SlimefunRecipe(DRAGON_FRUIT_JUICE, Foods.JUICER, List.of(DRAGON_FRUIT)));
        recipes.register(new SlimefunRecipe(DRAGON_FRUIT_PIE, Foods.KITCHEN, List.of(DRAGON_FRUIT)));
    }
}
