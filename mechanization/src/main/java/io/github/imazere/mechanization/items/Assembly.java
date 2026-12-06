package io.github.imazere.mechanization.items;

import java.util.List;

import io.github.imazere.mechanization.Mechanization;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Mechanization assembly / logistics — upstream loot_table/assembly. */
public final class Assembly {
    public static final SlimefunItemId COMPRESSOR = id("compressor");
    public static final SlimefunItemId DECOMPRESSOR = id("decompressor");
    public static final SlimefunItemId ENDER_HOPPER = id("ender_hopper");
    public static final SlimefunItemId FAST_HOPPER = id("fast_hopper");
    public static final SlimefunItemId ITEM_EXTRACTOR = id("item_extractor");
    public static final SlimefunItemId ITEM_FILTER = id("item_filter");
    public static final SlimefunItemId ITEM_INJECTOR = id("item_injector");
    public static final SlimefunItemId ITEM_PIPE = id("item_pipe");
    public static final SlimefunItemId ITEM_PIPE_X2 = id("item_pipe_x2");
    public static final SlimefunItemId MSS_DRIVE_BAY = id("mss_drive_bay");
    public static final SlimefunItemId MSS_STORAGE_DRIVE = id("mss_storage_drive");
    public static final SlimefunItemId MSS_TERMINAL = id("mss_terminal");
    public static final SlimefunItemId UNLIMITED_STORAGE_UNIT = id("unlimited_storage_unit");

    private Assembly() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(COMPRESSOR, "Compressor"));
        bridge.registerBoundMachine(items, item(DECOMPRESSOR, "Decompressor"));
        bridge.registerBoundMachine(items, item(ENDER_HOPPER, "Ender Hopper"));
        bridge.registerBoundMachine(items, item(FAST_HOPPER, "Fast Hopper"));
        bridge.registerBoundMachine(items, item(ITEM_EXTRACTOR, "Item Extractor"));
        bridge.registerBoundItem(items, item(ITEM_FILTER, "Item Filter"));
        bridge.registerBoundMachine(items, item(ITEM_INJECTOR, "Item Injector"));
        bridge.registerBoundMachine(items, item(ITEM_PIPE, "Item Pipe"));
        bridge.registerBoundMachine(items, item(ITEM_PIPE_X2, "Item Pipe X2"));
        bridge.registerBoundMachine(items, item(MSS_DRIVE_BAY, "MSS Drive Bay"));
        bridge.registerBoundItem(items, item(MSS_STORAGE_DRIVE, "MSS Storage Drive"));
        bridge.registerBoundMachine(items, item(MSS_TERMINAL, "MSS Terminal"));
        bridge.registerBoundMachine(items, item(UNLIMITED_STORAGE_UNIT, "Unlimited Storage Unit"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(COMPRESSOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(DECOMPRESSOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ENDER_HOPPER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(FAST_HOPPER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ITEM_EXTRACTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ITEM_FILTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ITEM_INJECTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ITEM_PIPE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ITEM_PIPE_X2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
        recipes.register(SlimefunRecipe.ofIngredients(
                MSS_DRIVE_BAY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:iron_bars"),
                RecipeIngredient.ofSlimefun(Materials.CRYSTAL_COMPOSITE),
                RecipeIngredient.ofVanilla("minecraft:iron_bars"),
                RecipeIngredient.ofSlimefun(Materials.CONDUCTIVE_GEAR),
                RecipeIngredient.ofSlimefun(Materials.TIER2_MACHINE_FRAME),
                RecipeIngredient.ofSlimefun(Materials.CONDUCTIVE_GEAR),
                RecipeIngredient.ofVanilla("minecraft:iron_bars"),
                RecipeIngredient.ofVanilla("minecraft:barrel"),
                RecipeIngredient.ofVanilla("minecraft:iron_bars")));

        recipes.register(SlimefunRecipe.ofIngredients(
                MSS_TERMINAL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:netherite_ingot"),
                RecipeIngredient.ofSlimefun(Materials.SUPER_CONDUCTIVE_GEAR),
                RecipeIngredient.ofVanilla("minecraft:netherite_ingot"),
                RecipeIngredient.ofSlimefun(Materials.ENDER_ALLOY_PLATE),
                RecipeIngredient.ofSlimefun(Materials.TIER3_MACHINE_FRAME),
                RecipeIngredient.ofSlimefun(Materials.NETHER_ALLOY_PLATE),
                RecipeIngredient.ofVanilla("minecraft:netherite_ingot"),
                RecipeIngredient.ofSlimefun(Materials.CRYSTAL_COMPOSITE),
                RecipeIngredient.ofVanilla("minecraft:netherite_ingot")));

        recipes.register(SlimefunRecipe.ofIngredients(
                MSS_STORAGE_DRIVE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(Materials.TITANIUM_STEEL_INGOT),
                RecipeIngredient.ofSlimefun(Materials.ENDER_ALLOY_ROD),
                RecipeIngredient.ofSlimefun(Materials.TITANIUM_STEEL_INGOT),
                RecipeIngredient.ofSlimefun(Materials.SUPER_CONDUCTIVE_GEAR),
                RecipeIngredient.ofSlimefun(UNLIMITED_STORAGE_UNIT),
                RecipeIngredient.ofSlimefun(Materials.SUPER_CONDUCTIVE_GEAR),
                RecipeIngredient.ofSlimefun(Materials.TITANIUM_STEEL_INGOT),
                RecipeIngredient.ofSlimefun(Materials.NETHER_ALLOY_ROD),
                RecipeIngredient.ofSlimefun(Materials.TITANIUM_STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(UNLIMITED_STORAGE_UNIT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER2_MACHINE_FRAME)));
    }

    public static int catalogSize() { return 13; }
    public static List<SlimefunItemId> allIds() { return List.of(
                COMPRESSOR,
                DECOMPRESSOR,
                ENDER_HOPPER,
                FAST_HOPPER,
                ITEM_EXTRACTOR,
                ITEM_FILTER,
                ITEM_INJECTOR,
                ITEM_PIPE,
                ITEM_PIPE_X2,
                MSS_DRIVE_BAY,
                MSS_STORAGE_DRIVE,
                MSS_TERMINAL,
                UNLIMITED_STORAGE_UNIT
        ); }

    private static SlimefunItemId id(String path) { return new SlimefunItemId(Mechanization.MOD_ID, path); }
    private static SlimefunItem item(SlimefunItemId id, String name) { return new SlimefunItem(id, name); }
}
