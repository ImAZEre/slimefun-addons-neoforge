package io.github.imazere.extratools.items;

import java.util.List;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** ExtraTools machines — first playable slice. */
public final class Machines {
    public static final RecipeType TOOL_FORGE_TYPE = new RecipeType(ExtraTools.MOD_ID, "tool_forge");

    public static final SlimefunItemId TOOL_FORGE = id("tool_forge");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(TOOL_FORGE_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(TOOL_FORGE, "Tool Forge"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(TOOL_FORGE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.REINFORCED_HANDLE)));
        recipes.register(new SlimefunRecipe(Materials.HAMMER, Machines.TOOL_FORGE_TYPE, List.of(Materials.REINFORCED_HANDLE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExtraTools.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
