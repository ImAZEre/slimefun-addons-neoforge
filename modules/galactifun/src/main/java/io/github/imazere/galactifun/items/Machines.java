package io.github.imazere.galactifun.items;

import java.util.List;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice Galactifun workshop machines (placeable blocks).
 *
 * <p>Logical tick/energy for Circuit Press / Oxygen Collector is wired via
 * {@link io.github.imazere.galactifun.machines.MachineBehaviors}.
 */
public final class Machines {
    public static final RecipeType CIRCUIT_PRESS_TYPE =
            new RecipeType(Galactifun.MOD_ID, "circuit_press");
    public static final RecipeType OXYGEN_COLLECTOR_TYPE =
            new RecipeType(Galactifun.MOD_ID, "oxygen_collector");
    public static final RecipeType ASSEMBLY_TABLE_TYPE =
            new RecipeType(Galactifun.MOD_ID, "assembly_table");

    public static final SlimefunItemId ASSEMBLY_TABLE = id("assembly_table");
    public static final SlimefunItemId CIRCUIT_PRESS = id("circuit_press");
    public static final SlimefunItemId OXYGEN_COLLECTOR = id("oxygen_collector");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(CIRCUIT_PRESS_TYPE);
        recipes.registerType(OXYGEN_COLLECTOR_TYPE);
        recipes.registerType(ASSEMBLY_TABLE_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(ASSEMBLY_TABLE, "Assembly Table"));
        bridge.registerBoundBlock(items, item(CIRCUIT_PRESS, "Circuit Press"));
        bridge.registerBoundBlock(items, item(OXYGEN_COLLECTOR, "Oxygen Collector"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                ASSEMBLY_TABLE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.HEAVY_DUTY_SHEET,
                        Materials.DIAMOND_CIRCUIT,
                        Materials.HEAVY_DUTY_SHEET)));
        recipes.register(new SlimefunRecipe(
                CIRCUIT_PRESS,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.REDSTONE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                OXYGEN_COLLECTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.REINFORCED_CHANNEL)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
