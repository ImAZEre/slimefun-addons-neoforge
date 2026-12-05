package io.github.imazere.foxymachines.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class Tools {
    public static final SlimefunItemId ELECTRIC_WIND_STAFF = id("electric_wind_staff");
    public static final SlimefunItemId ELECTRIC_FIRE_STAFF = id("electric_fire_staff");
    public static final SlimefunItemId ELECTRIC_FIRE_STAFF_II = id("electric_fire_staff_ii");
    public static final SlimefunItemId POSEIDONS_FISHING_ROD = id("poseidons_fishing_rod");
    public static final SlimefunItemId BERRY_BUSH_TRIMMER = id("berry_bush_trimmer");
    public static final SlimefunItemId REMOTE_CONTROLLER = id("remote_controller");
    public static final SlimefunItemId GHOST_BLOCK_REMOVER = id("ghost_block_remover");
    public static final SlimefunItemId POSITION_SELECTOR = id("position_selector");
    public static final SlimefunItemId FILL_WAND = id("fill_wand");
    public static final SlimefunItemId SPONGE_WAND = id("sponge_wand");
    public static final SlimefunItemId UNBREAKABLE_RUNE = id("unbreakable_rune");

    private Tools() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ELECTRIC_WIND_STAFF, "Electric Wind Staff"));
        bridge.registerBoundItem(items, item(ELECTRIC_FIRE_STAFF, "Electric Fire Staff"));
        bridge.registerBoundItem(items, item(ELECTRIC_FIRE_STAFF_II, "Electric Fire Staff II"));
        bridge.registerBoundItem(items, item(POSEIDONS_FISHING_ROD, "Poseidon's Fishing Rod"));
        bridge.registerBoundItem(items, item(BERRY_BUSH_TRIMMER, "Sweet Berry Bush Trimmer"));
        bridge.registerBoundItem(items, item(REMOTE_CONTROLLER, "Remote Controller"));
        bridge.registerBoundItem(items, item(GHOST_BLOCK_REMOVER, "Ghost Block Remover"));
        bridge.registerBoundItem(items, item(POSITION_SELECTOR, "Position Selector"));
        bridge.registerBoundItem(items, item(FILL_WAND, "Fill Wand"));
        bridge.registerBoundItem(items, item(SPONGE_WAND, "Sponge Wand"));
        bridge.registerBoundItem(items, item(UNBREAKABLE_RUNE, "Ancient Rune [Unbreakable]"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ELECTRIC_WIND_STAFF, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.WIRELESS_TRANSMITTER)));
        recipes.register(new SlimefunRecipe(ELECTRIC_FIRE_STAFF, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.MAGMA_ESSENCE)));
        recipes.register(new SlimefunRecipe(ELECTRIC_FIRE_STAFF_II, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ELECTRIC_FIRE_STAFF, Materials.MAGIC_LUMP_5)));
        recipes.register(new SlimefunRecipe(POSEIDONS_FISHING_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.POSEIDONS_BLESSING)));
        recipes.register(new SlimefunRecipe(BERRY_BUSH_TRIMMER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.SWEET_INGOT)));
        recipes.register(new SlimefunRecipe(REMOTE_CONTROLLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Machines.FORCEFIELD_ENGINE)));
        recipes.register(new SlimefunRecipe(GHOST_BLOCK_REMOVER, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(POSITION_SELECTOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FILL_WAND, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(POSITION_SELECTOR)));
        recipes.register(new SlimefunRecipe(SPONGE_WAND, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.COMPRESSED_SPONGE, POSITION_SELECTOR)));
        recipes.register(new SlimefunRecipe(UNBREAKABLE_RUNE, RecipeType.NULL, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId itemId, String displayName) {
        return new SlimefunItem(itemId, displayName);
    }
}
