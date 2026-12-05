package io.github.imazere.worldeditslimefun.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.worldeditslimefun.WorldEditSlimefun;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** WorldEditSlimefun materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId SCHEMATIC_TOKEN = id("schematic_token");
    public static final SlimefunItemId REGION_MARKER = id("region_marker");
    public static final SlimefunItemId SLIMEFUN_CLIPBOARD = id("slimefun_clipboard");
    public static final SlimefunItemId BRIDGE_CORE = id("bridge_core");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(SCHEMATIC_TOKEN, "Schematic Token"));
        bridge.registerBoundItem(items, item(REGION_MARKER, "Region Marker"));
        bridge.registerBoundItem(items, item(SLIMEFUN_CLIPBOARD, "Slimefun Clipboard"));
        bridge.registerBoundItem(items, item(BRIDGE_CORE, "Bridge Core"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SCHEMATIC_TOKEN, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(REGION_MARKER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SCHEMATIC_TOKEN)));
        recipes.register(new SlimefunRecipe(SLIMEFUN_CLIPBOARD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(REGION_MARKER)));
        recipes.register(new SlimefunRecipe(BRIDGE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SLIMEFUN_CLIPBOARD)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(WorldEditSlimefun.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
