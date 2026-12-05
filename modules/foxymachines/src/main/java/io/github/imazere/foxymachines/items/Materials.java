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

/**
 * First-slice FoxyMachines materials.
 *
 * <p>Full craft trees need Slimefun core alloys — stubbed for now.
 */
public final class Materials {
    public static final SlimefunItemId SCHEMATIC = id("schematic");
    public static final SlimefunItemId IMPROVEMENT_CORE = id("improvement_core");
    public static final SlimefunItemId WIRELESS_TRANSMITTER = id("wireless_transmitter");
    public static final SlimefunItemId ELECTRIC_MOTOR_FRAME = id("electric_motor_frame");
    public static final SlimefunItemId HEAT_COIL = id("heat_coil");
    public static final SlimefunItemId STABILITY_CRYSTAL = id("stability_crystal");
    public static final SlimefunItemId BOOSTED_INGOT = id("boosted_ingot");
    public static final SlimefunItemId IMPROVED_PART = id("improved_part");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(SCHEMATIC, "Schematic"));
        bridge.registerBoundItem(items, item(IMPROVEMENT_CORE, "Improvement Core"));
        bridge.registerBoundItem(items, item(WIRELESS_TRANSMITTER, "Wireless Transmitter"));
        bridge.registerBoundItem(items, item(ELECTRIC_MOTOR_FRAME, "Electric Motor Frame"));
        bridge.registerBoundItem(items, item(HEAT_COIL, "Heat Coil"));
        bridge.registerBoundItem(items, item(STABILITY_CRYSTAL, "Stability Crystal"));
        bridge.registerBoundItem(items, item(BOOSTED_INGOT, "Boosted Ingot"));
        bridge.registerBoundItem(items, item(IMPROVED_PART, "Improved Part"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SCHEMATIC, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(HEAT_COIL, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ELECTRIC_MOTOR_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(HEAT_COIL)));
        recipes.register(new SlimefunRecipe(STABILITY_CRYSTAL, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(IMPROVEMENT_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STABILITY_CRYSTAL, ELECTRIC_MOTOR_FRAME)));
        recipes.register(new SlimefunRecipe(WIRELESS_TRANSMITTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(IMPROVEMENT_CORE)));
        recipes.register(new SlimefunRecipe(BOOSTED_INGOT, Machines.ELECTRIC_FURNACE_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(IMPROVED_PART, Machines.IMPROVEMENT_CHAMBER_TYPE, List.of(IMPROVEMENT_CORE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
