package io.github.imazere.fluffymachines.items;

import java.util.Collections;

import io.github.imazere.fluffymachines.FluffyMachines;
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
 * FluffyMachines placeable machines, multiblocks, barrels, and cargo nodes — full upstream catalog.
 *
 * <p>Logical tick/energy for electric machines is wired via
 * {@link io.github.imazere.fluffymachines.machines.MachineBehaviors}. World BlockEntity
 * placement still does not auto-spawn instances. Multiblock structure validation is TODO
 * (no multiblock API in core yet).
 */
public final class Machines {
    // Electric auto-crafters / processors
    public static final SlimefunItemId AUTO_CRAFTING_TABLE = id("auto_crafting_table");
    public static final SlimefunItemId AUTO_ENHANCED_CRAFTING_TABLE = id("auto_enhanced_crafting_table");
    public static final SlimefunItemId AUTO_MAGIC_WORKBENCH = id("auto_magic_workbench");
    public static final SlimefunItemId AUTO_ARMOR_FORGE = id("auto_armor_forge");
    public static final SlimefunItemId AUTO_ANCIENT_ALTAR = id("auto_ancient_altar");
    /** Deepen-slice ID retained ({@code AUTO_TABLE_SAW} upstream). */
    public static final SlimefunItemId TABLE_SAW = id("table_saw");
    public static final SlimefunItemId WATER_SPRINKLER = id("water_sprinkler");
    public static final SlimefunItemId BACKPACK_LOADER = id("backpack_loader");
    public static final SlimefunItemId BACKPACK_UNLOADER = id("backpack_unloader");
    public static final SlimefunItemId ADVANCED_AUTO_DISENCHANTER = id("advanced_auto_disenchanter");
    /** Deepen-slice ID retained ({@code ADVANCED_CHARGING_BENCH} upstream). */
    public static final SlimefunItemId CHARGING_BENCH = id("charging_bench");
    /** Deepen-slice ID retained ({@code ELECTRIC_DUST_FABRICATOR} upstream). */
    public static final SlimefunItemId DUST_FABRICATOR = id("dust_fabricator");
    public static final SlimefunItemId DUST_RECYCLER = id("dust_recycler");
    public static final SlimefunItemId SMART_FACTORY = id("smart_factory");
    public static final SlimefunItemId WARP_PAD = id("warp_pad");
    public static final SlimefunItemId ALTERNATE_ELEVATOR_PLATE = id("alternate_elevator_plate");

    // Multiblocks / components
    public static final SlimefunItemId GENERATOR_CORE = id("generator_core");
    public static final SlimefunItemId CRANK_GENERATOR = id("crank_generator");
    public static final SlimefunItemId FOUNDRY = id("foundry");
    public static final SlimefunItemId SUPERHEATED_FURNACE = id("superheated_furnace");
    public static final SlimefunItemId EXP_DISPENSER = id("exp_dispenser");

    // Barrels
    public static final SlimefunItemId MINI_FLUFFY_BARREL = id("mini_fluffy_barrel");
    public static final SlimefunItemId SMALL_FLUFFY_BARREL = id("small_fluffy_barrel");
    public static final SlimefunItemId MEDIUM_FLUFFY_BARREL = id("medium_fluffy_barrel");
    public static final SlimefunItemId BIG_FLUFFY_BARREL = id("big_fluffy_barrel");
    public static final SlimefunItemId LARGE_FLUFFY_BARREL = id("large_fluffy_barrel");
    public static final SlimefunItemId MASSIVE_FLUFFY_BARREL = id("massive_fluffy_barrel");
    public static final SlimefunItemId BOTTOMLESS_FLUFFY_BARREL = id("bottomless_fluffy_barrel");

    // Cargo / ender nodes
    public static final SlimefunItemId ENDER_CHEST_INSERTION_NODE = id("ender_chest_insertion_node");
    public static final SlimefunItemId ENDER_CHEST_EXTRACTION_NODE = id("ender_chest_extraction_node");

    /** All machine/block IDs in registration order. */
    public static final SlimefunItemId[] ALL = {
        AUTO_CRAFTING_TABLE,
        AUTO_ENHANCED_CRAFTING_TABLE,
        AUTO_MAGIC_WORKBENCH,
        AUTO_ARMOR_FORGE,
        AUTO_ANCIENT_ALTAR,
        TABLE_SAW,
        WATER_SPRINKLER,
        BACKPACK_LOADER,
        BACKPACK_UNLOADER,
        ADVANCED_AUTO_DISENCHANTER,
        CHARGING_BENCH,
        DUST_FABRICATOR,
        DUST_RECYCLER,
        SMART_FACTORY,
        WARP_PAD,
        ALTERNATE_ELEVATOR_PLATE,
        GENERATOR_CORE,
        CRANK_GENERATOR,
        FOUNDRY,
        SUPERHEATED_FURNACE,
        EXP_DISPENSER,
        MINI_FLUFFY_BARREL,
        SMALL_FLUFFY_BARREL,
        MEDIUM_FLUFFY_BARREL,
        BIG_FLUFFY_BARREL,
        LARGE_FLUFFY_BARREL,
        MASSIVE_FLUFFY_BARREL,
        BOTTOMLESS_FLUFFY_BARREL,
        ENDER_CHEST_INSERTION_NODE,
        ENDER_CHEST_EXTRACTION_NODE
    };

    private Machines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(AUTO_CRAFTING_TABLE, "Auto Crafting Table"));
        bridge.registerBoundMachine(items, item(AUTO_ENHANCED_CRAFTING_TABLE, "Auto Enhanced Crafting Table"));
        bridge.registerBoundMachine(items, item(AUTO_MAGIC_WORKBENCH, "Auto Magic Workbench"));
        bridge.registerBoundMachine(items, item(AUTO_ARMOR_FORGE, "Auto Armor Forge"));
        bridge.registerBoundMachine(items, item(AUTO_ANCIENT_ALTAR, "Auto Ancient Altar"));
        bridge.registerBoundMachine(items, item(TABLE_SAW, "Auto Table Saw"));
        bridge.registerBoundMachine(items, item(WATER_SPRINKLER, "Water Sprinkler"));
        bridge.registerBoundMachine(items, item(BACKPACK_LOADER, "Backpack Loader"));
        bridge.registerBoundMachine(items, item(BACKPACK_UNLOADER, "Backpack Unloader"));
        bridge.registerBoundMachine(items, item(ADVANCED_AUTO_DISENCHANTER, "Advanced Auto Disenchanter"));
        bridge.registerBoundMachine(items, item(CHARGING_BENCH, "Advanced Charging Bench"));
        bridge.registerBoundMachine(items, item(DUST_FABRICATOR, "Electric Dust Fabricator"));
        bridge.registerBoundMachine(items, item(DUST_RECYCLER, "Electric Dust Recycler"));
        bridge.registerBoundMachine(items, item(SMART_FACTORY, "Smart Factory"));
        bridge.registerBoundMachine(items, item(WARP_PAD, "Warp Pad"));
        bridge.registerBoundMachine(items, item(ALTERNATE_ELEVATOR_PLATE, "Alternate Elevator Plate"));
        bridge.registerBoundMachine(items, item(GENERATOR_CORE, "Generator Core"));
        bridge.registerBoundMachine(items, item(CRANK_GENERATOR, "Crank Generator"));
        bridge.registerBoundMachine(items, item(FOUNDRY, "Foundry"));
        bridge.registerBoundMachine(items, item(SUPERHEATED_FURNACE, "Superheated Furnace"));
        bridge.registerBoundMachine(items, item(EXP_DISPENSER, "Exp Dispenser"));
        bridge.registerBoundMachine(items, item(MINI_FLUFFY_BARREL, "Mini Fluffy Barrel"));
        bridge.registerBoundMachine(items, item(SMALL_FLUFFY_BARREL, "Small Fluffy Barrel"));
        bridge.registerBoundMachine(items, item(MEDIUM_FLUFFY_BARREL, "Medium Fluffy Barrel"));
        bridge.registerBoundMachine(items, item(BIG_FLUFFY_BARREL, "Big Fluffy Barrel"));
        bridge.registerBoundMachine(items, item(LARGE_FLUFFY_BARREL, "Large Fluffy Barrel"));
        bridge.registerBoundMachine(items, item(MASSIVE_FLUFFY_BARREL, "Massive Fluffy Barrel"));
        bridge.registerBoundMachine(items, item(BOTTOMLESS_FLUFFY_BARREL, "Bottomless Fluffy Barrel"));
        bridge.registerBoundMachine(items, item(ENDER_CHEST_INSERTION_NODE, "Ender Chest Insertion Node"));
        bridge.registerBoundMachine(items, item(ENDER_CHEST_EXTRACTION_NODE, "Ender Chest Extraction Node"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId steel = catalogId(catalog, "steel_ingot");
        for (SlimefunItemId itemId : ALL) {
            if (itemId.equals(AUTO_ANCIENT_ALTAR)) {
                recipes.register(
                        SlimefunRecipe.ofIngredients(
                                itemId,
                                RecipeType.ENHANCED_CRAFTING_TABLE,
                                RecipeIngredient.ofSlimefun(motor),
                                RecipeIngredient.ofSlimefun(catalogId(catalog, "medium_capacitor")),
                                RecipeIngredient.ofSlimefun(steel)));
            } else if (itemId.equals(AUTO_MAGIC_WORKBENCH)) {
                recipes.register(
                        SlimefunRecipe.ofIngredients(
                                itemId,
                                RecipeType.ENHANCED_CRAFTING_TABLE,
                                RecipeIngredient.ofSlimefun(motor),
                                RecipeIngredient.ofSlimefun(catalogId(catalog, "small_capacitor"))));
            } else if (itemId.equals(AUTO_ARMOR_FORGE)) {
                recipes.register(
                        SlimefunRecipe.ofIngredients(
                                itemId,
                                RecipeType.ENHANCED_CRAFTING_TABLE,
                                RecipeIngredient.ofSlimefun(steel),
                                RecipeIngredient.ofSlimefun(motor)));
            } else if (itemId.equals(DUST_FABRICATOR) || itemId.equals(SMART_FACTORY)) {
                recipes.register(
                        SlimefunRecipe.ofIngredients(
                                itemId,
                                RecipeType.ENHANCED_CRAFTING_TABLE,
                                RecipeIngredient.ofSlimefun(motor),
                                RecipeIngredient.ofSlimefun(catalogId(catalog, "heating_coil")),
                                RecipeIngredient.ofSlimefun(catalogId(catalog, "large_capacitor"))));
            } else {
                recipes.register(new SlimefunRecipe(
                        itemId, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
            }
        }
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FluffyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
