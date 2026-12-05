package io.github.imazere.fastmachines.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** FastMachines materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId SPEED_CIRCUIT = id("speed_circuit");
    public static final SlimefunItemId OVERCLOCK_CHIP = id("overclock_chip");
    public static final SlimefunItemId MACHINE_FRAME_FAST = id("machine_frame_fast");
    public static final SlimefunItemId FLUX_CAPACITOR_SHARD = id("flux_capacitor_shard");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(SPEED_CIRCUIT, "Speed Circuit"));
        bridge.registerBoundItem(items, item(OVERCLOCK_CHIP, "Overclock Chip"));
        bridge.registerBoundItem(items, item(MACHINE_FRAME_FAST, "Fast Machine Frame"));
        bridge.registerBoundItem(items, item(FLUX_CAPACITOR_SHARD, "Flux Capacitor Shard"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SPEED_CIRCUIT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(OVERCLOCK_CHIP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SPEED_CIRCUIT)));
        recipes.register(new SlimefunRecipe(MACHINE_FRAME_FAST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(OVERCLOCK_CHIP)));
        recipes.register(new SlimefunRecipe(FLUX_CAPACITOR_SHARD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MACHINE_FRAME_FAST)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FastMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
