package io.github.imazere.foxymachines.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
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

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId enrichedIce = catalogId(catalog, "enriched_nether_ice");
        SlimefunItemId reinforcedPlate = catalogId(catalog, "reinforced_plate");
        SlimefunItemId strangeNetherGoo = catalogId(catalog, "strange_nether_goo");
        SlimefunItemId magicLump3 = catalogId(catalog, "magic_lump_3");

        recipes.register(new SlimefunRecipe(ELECTRIC_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ELECTRIC_MOTOR_FRAME, Materials.HEAT_COIL)));
        recipes.register(new SlimefunRecipe(IMPROVEMENT_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.IMPROVEMENT_CORE, Materials.STABILITY_CRYSTAL)));
        // Upstream ChunkLoader
        recipes.register(SlimefunRecipe.ofIngredients(
                CHUNK_LOADER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.REINFORCED_STRING),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.REINFORCED_STRING),
                sf(enrichedIce),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.WIRELESS_TRANSMITTER),
                sf(Materials.REINFORCED_STRING),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.REINFORCED_STRING)));
        recipes.register(new SlimefunRecipe(IMPROVEMENT_FORGE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.IMPROVEMENT_CORE, Materials.REINFORCED_STRING)));
        recipes.register(new SlimefunRecipe(POTION_MIXER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.MAGIC_LUMP_4)));
        recipes.register(new SlimefunRecipe(ELECTRIC_GOLD_REFINERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.STABILIZED_BLISTERING_BLOCK)));
        // Upstream Setup.FORCEFIELD_ENGINE / STABILIZER + ForcefieldDome
        recipes.register(SlimefunRecipe.ofIngredients(
                FORCEFIELD_ENGINE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(motor),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(Materials.DEMONIC_PLATE),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.DEMONIC_PLATE),
                sf(Materials.AQUATIC_NETHERITE_INGOT),
                sf(motor),
                sf(Materials.AQUATIC_NETHERITE_INGOT)));
        recipes.register(SlimefunRecipe.ofIngredients(
                FORCEFIELD_STABILIZER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.SWEET_INGOT),
                sf(Materials.DAMIENIUM),
                sf(Materials.SWEET_INGOT),
                sf(Materials.DAMIENIUM),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.DAMIENIUM),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.STABILIZED_BLISTERING_BLOCK),
                sf(Materials.STABILIZED_BLISTERING_BLOCK)));
        recipes.register(SlimefunRecipe.ofIngredients(
                FORCEFIELD_DOME,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.SWEETENED_SWEET_INGOT),
                sf(FORCEFIELD_STABILIZER),
                sf(Materials.SWEETENED_SWEET_INGOT),
                sf(FORCEFIELD_STABILIZER),
                sf(FORCEFIELD_ENGINE),
                sf(FORCEFIELD_STABILIZER),
                sf(Materials.SWEETENED_SWEET_INGOT),
                sf(FORCEFIELD_STABILIZER),
                sf(Materials.SWEETENED_SWEET_INGOT)));
        recipes.register(new SlimefunRecipe(BOOSTED_RAIL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.BOOSTED_INGOT)));
        recipes.register(new SlimefunRecipe(BOOSTED_ACTIVATOR_RAIL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BOOSTED_RAIL)));
        recipes.register(new SlimefunRecipe(BOOSTED_DETECTOR_RAIL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BOOSTED_RAIL)));
        recipes.register(new SlimefunRecipe(BOOSTED_POWERED_RAIL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BOOSTED_RAIL)));
        recipes.register(SlimefunRecipe.ofIngredients(
                SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_bricks"),
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_bricks"),
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_bricks"),
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_bricks"),
                sf(reinforcedPlate),
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_bricks"),
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_bricks"),
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_bricks"),
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_bricks")));
        recipes.register(SlimefunRecipe.ofIngredients(
                SACRIFICIAL_ALTAR_BLACKSTONE_BRICK_WALL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS)));
        recipes.register(SlimefunRecipe.ofIngredients(
                SACRIFICIAL_ALTAR_BLACKSTONE_BRICK_STAIRS,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS),
                sf(SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS)));
        recipes.register(SlimefunRecipe.ofIngredients(
                SACRIFICIAL_ALTAR_SOUL_TORCH,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                sf(Materials.MAGIC_LUMP_4),
                sf(Materials.MAGIC_LUMP_4),
                sf(strangeNetherGoo),
                sf(Materials.MAGIC_LUMP_4),
                RecipeIngredient.ofVanilla("minecraft:blaze_rod")));
        recipes.register(SlimefunRecipe.ofIngredients(
                SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:ghast_tear"),
                sf(magicLump3),
                RecipeIngredient.ofVanilla("minecraft:ghast_tear"),
                sf(magicLump3),
                RecipeIngredient.ofVanilla("minecraft:polished_blackstone_pressure_plate"),
                sf(magicLump3),
                RecipeIngredient.ofVanilla("minecraft:ghast_tear"),
                sf(magicLump3),
                RecipeIngredient.ofVanilla("minecraft:ghast_tear")));
        recipes.register(new SlimefunRecipe(Materials.DAMIENIUM, ELECTRIC_GOLD_REFINERY_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(Materials.DEMONIC_INGOT, IMPROVEMENT_FORGE_TYPE, List.of(Materials.DAMIENIUM)));
        recipes.register(new SlimefunRecipe(Materials.PIXIE_DUST, POTION_MIXER_TYPE, Collections.emptyList()));
    }

    private static RecipeIngredient sf(SlimefunItemId id) {
        return RecipeIngredient.ofSlimefun(id);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId itemId, String displayName) {
        return new SlimefunItem(itemId, displayName);
    }
}