package io.github.imazere.foxymachines.items;

import java.util.List;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** FoxyMachines placeable blocks — deepen slice plus upstream machines. */
public final class Machines {
    public static final RecipeType ELECTRIC_FURNACE_TYPE =
            new RecipeType(FoxyMachines.MOD_ID, "electric_furnace");
    public static final RecipeType IMPROVEMENT_CHAMBER_TYPE =
            new RecipeType(FoxyMachines.MOD_ID, "improvement_chamber");
    public static final RecipeType IMPROVEMENT_FORGE_TYPE =
            new RecipeType(FoxyMachines.MOD_ID, "improvement_forge");
    public static final RecipeType ELECTRIC_GOLD_REFINERY_TYPE =
            new RecipeType(FoxyMachines.MOD_ID, "electric_gold_refinery");
    public static final RecipeType POTION_MIXER_TYPE =
            new RecipeType(FoxyMachines.MOD_ID, "potion_mixer");

    public static final SlimefunItemId ELECTRIC_FURNACE = id("electric_furnace");
    public static final SlimefunItemId IMPROVEMENT_CHAMBER = id("improvement_chamber");
    public static final SlimefunItemId CHUNK_LOADER = id("chunk_loader");
    public static final SlimefunItemId IMPROVEMENT_FORGE = id("improvement_forge");
    public static final SlimefunItemId POTION_MIXER = id("potion_mixer");
    public static final SlimefunItemId ELECTRIC_GOLD_REFINERY = id("electric_gold_refinery");
    public static final SlimefunItemId FORCEFIELD_ENGINE = id("forcefield_engine");
    public static final SlimefunItemId FORCEFIELD_STABILIZER = id("forcefield_stabilizer");
    public static final SlimefunItemId FORCEFIELD_DOME = id("forcefield_dome");
    public static final SlimefunItemId BOOSTED_RAIL = id("boosted_rail");
    public static final SlimefunItemId BOOSTED_ACTIVATOR_RAIL = id("boosted_activator_rail");
    public static final SlimefunItemId BOOSTED_DETECTOR_RAIL = id("boosted_detector_rail");
    public static final SlimefunItemId BOOSTED_POWERED_RAIL = id("boosted_powered_rail");
    public static final SlimefunItemId SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS = id("sacrificial_altar_blackstone_bricks");
    public static final SlimefunItemId SACRIFICIAL_ALTAR_BLACKSTONE_BRICK_WALL = id("sacrificial_altar_blackstone_brick_wall");
    public static final SlimefunItemId SACRIFICIAL_ALTAR_BLACKSTONE_BRICK_STAIRS = id("sacrificial_altar_blackstone_brick_stairs");
    public static final SlimefunItemId SACRIFICIAL_ALTAR_SOUL_TORCH = id("sacrificial_altar_soul_torch");
    public static final SlimefunItemId SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE = id("sacrificial_altar_blackstone_pressure_plate");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(ELECTRIC_FURNACE_TYPE);
        recipes.registerType(IMPROVEMENT_CHAMBER_TYPE);
        recipes.registerType(IMPROVEMENT_FORGE_TYPE);
        recipes.registerType(ELECTRIC_GOLD_REFINERY_TYPE);
        recipes.registerType(POTION_MIXER_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(ELECTRIC_FURNACE, "Electric Furnace"));
        bridge.registerBoundMachine(items, item(IMPROVEMENT_CHAMBER, "Improvement Chamber"));
        bridge.registerBoundMachine(items, item(CHUNK_LOADER, "Chunk Loader"));
        bridge.registerBoundMachine(items, item(IMPROVEMENT_FORGE, "Improvement Forge"));
        bridge.registerBoundMachine(items, item(POTION_MIXER, "Potion Mixer"));
        bridge.registerBoundMachine(items, item(ELECTRIC_GOLD_REFINERY, "Electric Gold Refinery"));
        bridge.registerBoundMachine(items, item(FORCEFIELD_ENGINE, "Forcefield Engine"));
        bridge.registerBoundMachine(items, item(FORCEFIELD_STABILIZER, "Forcefield Stabilizer"));
        bridge.registerBoundMachine(items, item(FORCEFIELD_DOME, "Forcefield Dome"));
        bridge.registerBoundMachine(items, item(BOOSTED_RAIL, "Boosted Rail"));
        bridge.registerBoundMachine(items, item(BOOSTED_ACTIVATOR_RAIL, "Boosted Activator Rail"));
        bridge.registerBoundMachine(items, item(BOOSTED_DETECTOR_RAIL, "Boosted Detector Rail"));
        bridge.registerBoundMachine(items, item(BOOSTED_POWERED_RAIL, "Boosted Powered Rail"));
        bridge.registerBoundMachine(items, item(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS, "Sacrificial Blackstone Bricks"));
        bridge.registerBoundMachine(items, item(SACRIFICIAL_ALTAR_BLACKSTONE_BRICK_WALL, "Sacrificial Blackstone Brick Wall"));
        bridge.registerBoundMachine(items, item(SACRIFICIAL_ALTAR_BLACKSTONE_BRICK_STAIRS, "Sacrificial Blackstone Brick Stairs"));
        bridge.registerBoundMachine(items, item(SACRIFICIAL_ALTAR_SOUL_TORCH, "Sacrificial Soul Torch"));
        bridge.registerBoundMachine(items, item(SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE, "Sacrificial Mat"));
    }

  /** Port-slice machine crafts; upstream roster: {@link FoxyUpstreamRecipes}. */
    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        recipes.register(
                new SlimefunRecipe(ELECTRIC_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ELECTRIC_MOTOR_FRAME, Materials.HEAT_COIL)));
        recipes.register(
                new SlimefunRecipe(IMPROVEMENT_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.IMPROVEMENT_CORE, Materials.STABILITY_CRYSTAL)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId itemId, String displayName) {
        return new SlimefunItem(itemId, displayName);
    }
}