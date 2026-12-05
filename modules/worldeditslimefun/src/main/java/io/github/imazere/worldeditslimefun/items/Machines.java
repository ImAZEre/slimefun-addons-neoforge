package io.github.imazere.worldeditslimefun.items;

import java.util.List;

import io.github.imazere.worldeditslimefun.WorldEditSlimefun;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** WorldEditSlimefun machines — first playable slice. */
public final class Machines {
    public static final RecipeType WE_BRIDGE_TYPE = new RecipeType(WorldEditSlimefun.MOD_ID, "we_bridge");

    public static final SlimefunItemId SCHEMATIC_BINDER = id("schematic_binder");
    public static final SlimefunItemId REGION_SCANNER = id("region_scanner");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(WE_BRIDGE_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(SCHEMATIC_BINDER, "Schematic Binder"));
        bridge.registerBoundMachine(items, item(REGION_SCANNER, "Region Scanner"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SCHEMATIC_BINDER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.SCHEMATIC_TOKEN)));
        recipes.register(new SlimefunRecipe(REGION_SCANNER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.REGION_MARKER)));
        recipes.register(new SlimefunRecipe(Materials.BRIDGE_CORE, Machines.WE_BRIDGE_TYPE, List.of(Materials.SCHEMATIC_TOKEN)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(WorldEditSlimefun.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
