package io.github.imazere.fastmachines.items;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.catalog.FastMachinesCatalogSeeds;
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
 * Upstream FastMachines materials + machines from
 * https://github.com/GuizhanCraft/FastMachines FMItems.kt (property-name IDs).
 */
public final class UpstreamFastMachines {
    public static final int ITEM_COUNT = 24;

    public static final SlimefunItemId ETERNAL_FIRE = id("eternal_fire");
    public static final SlimefunItemId FAST_CORE = id("fast_core");
    public static final SlimefunItemId STACKED_ANCIENT_PEDESTAL = id("stacked_ancient_pedestal");
    public static final SlimefunItemId FAST_CRAFTING_TABLE = id("fast_crafting_table");
    public static final SlimefunItemId FAST_FURNACE = id("fast_furnace");
    public static final SlimefunItemId FAST_ENHANCED_CRAFTING_TABLE = id("fast_enhanced_crafting_table");
    public static final SlimefunItemId FAST_GRIND_STONE = id("fast_grind_stone");
    public static final SlimefunItemId FAST_JUICER = id("fast_juicer");
    public static final SlimefunItemId FAST_ORE_CRUSHER = id("fast_ore_crusher");
    public static final SlimefunItemId FAST_ORE_WASHER = id("fast_ore_washer");
    public static final SlimefunItemId FAST_COMPRESSOR = id("fast_compressor");
    public static final SlimefunItemId FAST_PRESSURE_CHAMBER = id("fast_pressure_chamber");
    public static final SlimefunItemId FAST_SMELTERY = id("fast_smeltery");
    public static final SlimefunItemId FAST_ANCIENT_ALTAR = id("fast_ancient_altar");
    public static final SlimefunItemId FAST_ARMOR_FORGE = id("fast_armor_forge");
    public static final SlimefunItemId FAST_MAGIC_WORKBENCH = id("fast_magic_workbench");
    public static final SlimefunItemId FAST_TABLE_SAW = id("fast_table_saw");
    public static final SlimefunItemId FAST_COMPOSTER = id("fast_composter");
    public static final SlimefunItemId FAST_PANNING_MACHINE = id("fast_panning_machine");
    public static final SlimefunItemId FAST_INFINITY_WORKBENCH = id("fast_infinity_workbench");
    public static final SlimefunItemId FAST_MOB_DATA_INFUSER = id("fast_mob_data_infuser");
    public static final SlimefunItemId FAST_SLIMEFRAME_FOUNDRY = id("fast_slimeframe_foundry");
    public static final SlimefunItemId FAST_INFINITY_WORKBENCH_2 = id("fast_infinity_workbench_2");
    public static final SlimefunItemId FAST_MOB_DATA_INFUSER_2 = id("fast_mob_data_infuser_2");

    private UpstreamFastMachines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(ETERNAL_FIRE, "Eternal Fire"));
        bridge.registerBoundItem(items, new SlimefunItem(FAST_CORE, "Fast Core"));
        bridge.registerBoundBlock(items, new SlimefunItem(STACKED_ANCIENT_PEDESTAL, "Stacked Ancient Pedestal"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_CRAFTING_TABLE, "Fast Crafting Table"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_FURNACE, "Fast Furnace"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ENHANCED_CRAFTING_TABLE, "Fast Enhanced Crafting Table"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_GRIND_STONE, "Fast Grind Stone"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_JUICER, "Fast Juicer"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ORE_CRUSHER, "Fast Ore Crusher"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ORE_WASHER, "Fast Ore Washer"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_COMPRESSOR, "Fast Compressor"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_SMELTERY, "Fast Smeltery"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_PRESSURE_CHAMBER, "Fast Pressure Chamber"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ANCIENT_ALTAR, "Fast Ancient Altar"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_ARMOR_FORGE, "Fast Armor Forge"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_MAGIC_WORKBENCH, "Fast Magic Workbench"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_TABLE_SAW, "Fast Table Saw"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_COMPOSTER, "Fast Composter"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_PANNING_MACHINE, "Fast Panning Machine"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_INFINITY_WORKBENCH, "Fast Infinity Workbench"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_MOB_DATA_INFUSER, "Fast Mob Data Infuser"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_SLIMEFRAME_FOUNDRY, "Fast SlimeFrame Foundry"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_INFINITY_WORKBENCH_2, "Fast Infinity Workbench II"));
        bridge.registerBoundMachine(items, new SlimefunItem(FAST_MOB_DATA_INFUSER_2, "Fast Mob Data Infuser II"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");
        SlimefunItemId redstoneAlloy = catalogId(catalog, "redstone_alloy");
        SlimefunItemId ignition = catalogId(catalog, "ignition_chamber");
        SlimefunItemId ancientPedestal = catalogId(catalog, "ancient_pedestal");
        SlimefunItemId outputChest = catalogId(catalog, "output_chest");
        SlimefunItemId ancientAltar = catalogId(catalog, "ancient_altar");
        SlimefunItemId largeCap = catalogId(catalog, "large_capacitor");

        recipes.register(SlimefunRecipe.ofIngredients(
                ETERNAL_FIRE, RecipeType.MAGIC_WORKBENCH,
                RecipeIngredient.ofVanilla("minecraft:flint_and_steel"),
                RecipeIngredient.ofVanilla("minecraft:flint_and_steel"),
                RecipeIngredient.ofVanilla("minecraft:flint_and_steel"),
                RecipeIngredient.ofSlimefun(ignition),
                RecipeIngredient.ofVanilla("minecraft:netherrack"),
                RecipeIngredient.ofSlimefun(ignition)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_CORE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(smallCap),
                RecipeIngredient.ofSlimefun(redstoneAlloy)));

        recipes.register(SlimefunRecipe.ofIngredients(
                STACKED_ANCIENT_PEDESTAL, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(ancientPedestal),
                RecipeIngredient.ofSlimefun(ancientPedestal),
                RecipeIngredient.ofSlimefun(ancientPedestal),
                RecipeIngredient.ofSlimefun(ancientPedestal)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_CRAFTING_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.ofVanilla("minecraft:crafting_table"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:chest"),
                RecipeIngredient.ofVanilla("minecraft:furnace"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_ENHANCED_CRAFTING_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:crafting_table"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_GRIND_STONE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:oak_fence"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_ARMOR_FORGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:anvil"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_JUICER, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:glass"),
                RecipeIngredient.ofVanilla("minecraft:nether_brick_fence"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_ORE_CRUSHER, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:nether_brick_fence"),
                RecipeIngredient.ofSlimefun(FAST_CORE),
                RecipeIngredient.ofVanilla("minecraft:iron_bars"),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofVanilla("minecraft:iron_bars")));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_ORE_WASHER, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:glass"),
                RecipeIngredient.ofVanilla("minecraft:oak_fence"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_COMPRESSOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:nether_brick_fence"),
                RecipeIngredient.ofSlimefun(FAST_CORE),
                RecipeIngredient.ofVanilla("minecraft:piston"),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofVanilla("minecraft:piston")));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_SMELTERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:nether_brick_fence"),
                RecipeIngredient.ofVanilla("minecraft:nether_bricks"),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofSlimefun(ETERNAL_FIRE),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_PRESSURE_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofSlimefun(FAST_CORE),
                RecipeIngredient.ofVanilla("minecraft:piston"),
                RecipeIngredient.ofVanilla("minecraft:glass"),
                RecipeIngredient.ofVanilla("minecraft:piston"),
                RecipeIngredient.ofVanilla("minecraft:piston"),
                RecipeIngredient.ofVanilla("minecraft:cauldron"),
                RecipeIngredient.ofVanilla("minecraft:piston")));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_MAGIC_WORKBENCH, RecipeType.MAGIC_WORKBENCH,
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofSlimefun(FAST_CORE),
                RecipeIngredient.ofVanilla("minecraft:bookshelf"),
                RecipeIngredient.ofVanilla("minecraft:crafting_table"),
                RecipeIngredient.ofVanilla("minecraft:dispenser")));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_TABLE_SAW, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:smooth_stone_slab"),
                RecipeIngredient.ofVanilla("minecraft:stonecutter"),
                RecipeIngredient.ofVanilla("minecraft:smooth_stone_slab"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:iron_block"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_COMPOSTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                RecipeIngredient.ofSlimefun(FAST_CORE),
                RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                RecipeIngredient.ofVanilla("minecraft:cauldron"),
                RecipeIngredient.ofVanilla("minecraft:oak_slab")));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_PANNING_MACHINE, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:oak_trapdoor"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:cauldron"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_ANCIENT_ALTAR, RecipeType.MAGIC_WORKBENCH,
                RecipeIngredient.ofSlimefun(FAST_CORE),
                RecipeIngredient.ofSlimefun(STACKED_ANCIENT_PEDESTAL),
                RecipeIngredient.ofSlimefun(ancientAltar),
                RecipeIngredient.ofSlimefun(STACKED_ANCIENT_PEDESTAL)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_INFINITY_WORKBENCH, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofSlimefun(largeCap),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        SlimefunItemId mobDataInfuser = mobDataInfuserStandIn(catalog);
        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_MOB_DATA_INFUSER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofSlimefun(mobDataInfuser),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_SLIMEFRAME_FOUNDRY, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:stonecutter"),
                RecipeIngredient.ofVanilla("minecraft:crafting_table"),
                RecipeIngredient.ofVanilla("minecraft:stonecutter"),
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_INFINITY_WORKBENCH_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofSlimefun(FAST_INFINITY_WORKBENCH),
                RecipeIngredient.ofSlimefun(FAST_CORE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                FAST_MOB_DATA_INFUSER_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofSlimefun(outputChest),
                RecipeIngredient.ofSlimefun(FAST_MOB_DATA_INFUSER),
                RecipeIngredient.ofSlimefun(FAST_CORE)));
    }

    private static SlimefunItemId mobDataInfuserStandIn(IngredientCatalog catalog) {
        return catalog.get(FastMachinesCatalogSeeds.INFINITY_EXPANSION_DATA_INFUSER)
                .orElseThrow(() ->
                        new IllegalStateException("missing catalog stand-in: " + FastMachinesCatalogSeeds.INFINITY_EXPANSION_DATA_INFUSER))
                .id();
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FastMachines.MOD_ID, path);
    }
}

