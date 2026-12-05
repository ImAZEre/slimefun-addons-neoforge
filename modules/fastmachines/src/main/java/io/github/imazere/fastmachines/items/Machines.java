package io.github.imazere.fastmachines.items;

import java.util.List;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** FastMachines machines — first playable slice. */
public final class Machines {
    public static final RecipeType FAST_PROCESS_TYPE = new RecipeType(FastMachines.MOD_ID, "fast_process");

    public static final SlimefunItemId FAST_FURNACE = id("fast_furnace");
    public static final SlimefunItemId FAST_CRUSHER = id("fast_crusher");
    public static final SlimefunItemId FAST_SMELTERY = id("fast_smeltery");
    public static final SlimefunItemId FAST_PRESS = id("fast_press");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(FAST_PROCESS_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(FAST_FURNACE, "Fast Furnace"));
        bridge.registerBoundMachine(items, item(FAST_CRUSHER, "Fast Crusher"));
        bridge.registerBoundMachine(items, item(FAST_SMELTERY, "Fast Smeltery"));
        bridge.registerBoundMachine(items, item(FAST_PRESS, "Fast Press"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(FAST_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.SPEED_CIRCUIT)));
        recipes.register(new SlimefunRecipe(FAST_CRUSHER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.OVERCLOCK_CHIP)));
        recipes.register(new SlimefunRecipe(FAST_SMELTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.MACHINE_FRAME_FAST)));
        recipes.register(new SlimefunRecipe(FAST_PRESS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.FLUX_CAPACITOR_SHARD)));
        recipes.register(new SlimefunRecipe(Materials.FLUX_CAPACITOR_SHARD, Machines.FAST_PROCESS_TYPE, List.of(Materials.SPEED_CIRCUIT)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FastMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
