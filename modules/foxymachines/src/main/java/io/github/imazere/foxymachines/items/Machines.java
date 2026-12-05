package io.github.imazere.foxymachines.items;

import java.util.List;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice FoxyMachines machines (placeable blocks).
 *
 * <p>Logical tick/energy is wired via {@link io.github.imazere.foxymachines.machines.MachineBehaviors}.
 */
public final class Machines {
    public static final RecipeType ELECTRIC_FURNACE_TYPE =
            new RecipeType(FoxyMachines.MOD_ID, "electric_furnace");
    public static final RecipeType IMPROVEMENT_CHAMBER_TYPE =
            new RecipeType(FoxyMachines.MOD_ID, "improvement_chamber");

    public static final SlimefunItemId ELECTRIC_FURNACE = id("electric_furnace");
    public static final SlimefunItemId IMPROVEMENT_CHAMBER = id("improvement_chamber");
    public static final SlimefunItemId CHUNK_LOADER = id("chunk_loader");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(ELECTRIC_FURNACE_TYPE);
        recipes.registerType(IMPROVEMENT_CHAMBER_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(ELECTRIC_FURNACE, "Electric Furnace"));
        bridge.registerBoundBlock(items, item(IMPROVEMENT_CHAMBER, "Improvement Chamber"));
        bridge.registerBoundBlock(items, item(CHUNK_LOADER, "Chunk Loader"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ELECTRIC_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ELECTRIC_MOTOR_FRAME, Materials.HEAT_COIL)));
        recipes.register(new SlimefunRecipe(IMPROVEMENT_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.IMPROVEMENT_CORE, Materials.STABILITY_CRYSTAL)));
        recipes.register(new SlimefunRecipe(CHUNK_LOADER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.WIRELESS_TRANSMITTER, Materials.STABILITY_CRYSTAL)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
