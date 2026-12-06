package io.github.imazere.electricspawners.items;


import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream ElectricSpawners roster from config.yml mobs list
 * (https://github.com/Slimefun-Addon-Community/ElectricSpawners).
 *
 * <p>IDs mirror ELECTRIC_SPAWNER_&lt;MOB&gt; as lowercase paths. Recipes use IngredientCatalog
 * Exact ElectricSpawner craft: plutonium, motors, vanilla spawner, blistering_ingot_3, large capacitor.
 */
public final class UpstreamSpawners {
    public static final int ITEM_COUNT = 24;

    public static final SlimefunItemId ELECTRIC_SPAWNER_BLAZE = id("electric_spawner_blaze");
    public static final SlimefunItemId ELECTRIC_SPAWNER_CAVE_SPIDER = id("electric_spawner_cave_spider");
    public static final SlimefunItemId ELECTRIC_SPAWNER_CHICKEN = id("electric_spawner_chicken");
    public static final SlimefunItemId ELECTRIC_SPAWNER_CREEPER = id("electric_spawner_creeper");
    public static final SlimefunItemId ELECTRIC_SPAWNER_ENDERMAN = id("electric_spawner_enderman");
    public static final SlimefunItemId ELECTRIC_SPAWNER_ENDERMITE = id("electric_spawner_endermite");
    public static final SlimefunItemId ELECTRIC_SPAWNER_GHAST = id("electric_spawner_ghast");
    public static final SlimefunItemId ELECTRIC_SPAWNER_GUARDIAN = id("electric_spawner_guardian");
    public static final SlimefunItemId ELECTRIC_SPAWNER_HORSE = id("electric_spawner_horse");
    public static final SlimefunItemId ELECTRIC_SPAWNER_IRON_GOLEM = id("electric_spawner_iron_golem");
    public static final SlimefunItemId ELECTRIC_SPAWNER_MAGMA_CUBE = id("electric_spawner_magma_cube");
    public static final SlimefunItemId ELECTRIC_SPAWNER_MUSHROOM_COW = id("electric_spawner_mushroom_cow");
    public static final SlimefunItemId ELECTRIC_SPAWNER_OCELOT = id("electric_spawner_ocelot");
    public static final SlimefunItemId ELECTRIC_SPAWNER_PIG = id("electric_spawner_pig");
    public static final SlimefunItemId ELECTRIC_SPAWNER_RABBIT = id("electric_spawner_rabbit");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SHEEP = id("electric_spawner_sheep");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SILVERFISH = id("electric_spawner_silverfish");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SLIME = id("electric_spawner_slime");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SPIDER = id("electric_spawner_spider");
    public static final SlimefunItemId ELECTRIC_SPAWNER_SQUID = id("electric_spawner_squid");
    public static final SlimefunItemId ELECTRIC_SPAWNER_VILLAGER = id("electric_spawner_villager");
    public static final SlimefunItemId ELECTRIC_SPAWNER_WITHER_SKELETON = id("electric_spawner_wither_skeleton");
    public static final SlimefunItemId ELECTRIC_SPAWNER_WITCH = id("electric_spawner_witch");
    public static final SlimefunItemId ELECTRIC_SPAWNER_WOLF = id("electric_spawner_wolf");

    private UpstreamSpawners() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerMachine(bridge, items, ELECTRIC_SPAWNER_BLAZE, "Powered Spawner (Blaze)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_CAVE_SPIDER, "Powered Spawner (Cave Spider)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_CHICKEN, "Powered Spawner (Chicken)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_CREEPER, "Powered Spawner (Creeper)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_ENDERMAN, "Powered Spawner (Enderman)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_ENDERMITE, "Powered Spawner (Endermite)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_GHAST, "Powered Spawner (Ghast)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_GUARDIAN, "Powered Spawner (Guardian)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_HORSE, "Powered Spawner (Horse)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_IRON_GOLEM, "Powered Spawner (Iron Golem)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_MAGMA_CUBE, "Powered Spawner (Magma Cube)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_MUSHROOM_COW, "Powered Spawner (Mooshroom)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_OCELOT, "Powered Spawner (Ocelot)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_PIG, "Powered Spawner (Pig)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_RABBIT, "Powered Spawner (Rabbit)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_SHEEP, "Powered Spawner (Sheep)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_SILVERFISH, "Powered Spawner (Silverfish)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_SLIME, "Powered Spawner (Slime)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_SPIDER, "Powered Spawner (Spider)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_SQUID, "Powered Spawner (Squid)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_VILLAGER, "Powered Spawner (Villager)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_WITHER_SKELETON, "Powered Spawner (Wither Skeleton)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_WITCH, "Powered Spawner (Witch)");
        registerMachine(bridge, items, ELECTRIC_SPAWNER_WOLF, "Powered Spawner (Wolf)");
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId plutonium = catalogId(catalog, "plutonium");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId blistering = catalogId(catalog, "blistering_ingot_3");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");
        RecipeIngredient spawner = RecipeIngredient.ofVanilla("minecraft:spawner");

        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_BLAZE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_CAVE_SPIDER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_CHICKEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_CREEPER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_ENDERMAN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_ENDERMITE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_GHAST,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_GUARDIAN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_HORSE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_IRON_GOLEM,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_MAGMA_CUBE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_MUSHROOM_COW,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_OCELOT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_PIG,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_RABBIT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_SHEEP,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_SILVERFISH,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_SLIME,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_SPIDER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_SQUID,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_VILLAGER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_WITHER_SKELETON,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_WITCH,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
        recipes.register(SlimefunRecipe.ofIngredients(
                ELECTRIC_SPAWNER_WOLF,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(plutonium),
                RecipeIngredient.ofSlimefun(motor),
                spawner,
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(blistering),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(blistering)));
    }

    private static void registerMachine(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId itemId, String name) {
        bridge.registerBoundMachine(items, new SlimefunItem(itemId, name));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ElectricSpawners.MOD_ID, path);
    }
}
