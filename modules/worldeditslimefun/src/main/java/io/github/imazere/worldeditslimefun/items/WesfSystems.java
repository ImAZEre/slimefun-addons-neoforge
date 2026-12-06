package io.github.imazere.worldeditslimefun.items;

import java.util.Collections;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;
import io.github.imazere.worldeditslimefun.WorldEditSlimefun;

/**
 * Catalog markers for WESF command / refill / void soft-ids (WorldEdit integration remains
 * environment-dependent on NeoForge).
 */
public final class WesfSystems {
    public static final int ITEM_COUNT = 3;

    public static final SlimefunItemId WESF_COMMANDS = id("wesf_commands");
    public static final SlimefunItemId WESF_REFILL_INPUTS_TASK = id("wesf_refill_inputs_task");
    public static final SlimefunItemId WESF_VOID_OUTPUTS_TASK = id("wesf_void_outputs_task");

    private WesfSystems() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(WESF_COMMANDS, "WESF Commands"));
        bridge.registerBoundItem(items, new SlimefunItem(WESF_REFILL_INPUTS_TASK, "WESF Refill Inputs Task"));
        bridge.registerBoundItem(items, new SlimefunItem(WESF_VOID_OUTPUTS_TASK, "WESF Void Outputs Task"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(WESF_COMMANDS, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(WESF_REFILL_INPUTS_TASK, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(WESF_VOID_OUTPUTS_TASK, RecipeType.NULL, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(WorldEditSlimefun.MOD_ID, path);
    }
}
