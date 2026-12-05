package io.github.imazere.gastronomicon.items;

import java.util.List;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice Gastronomicon machines (placeable blocks).
 *
 * <p>Logical tick/energy is wired via {@link io.github.imazere.gastronomicon.machines.MachineBehaviors}.
 */
public final class Machines {
    public static final RecipeType ELECTRIC_STOVE_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "electric_stove");
    public static final RecipeType FERMENTER_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "fermenter");

    public static final SlimefunItemId CULINARY_WORKBENCH = id("culinary_workbench");
    public static final SlimefunItemId ELECTRIC_STOVE = id("electric_stove");
    public static final SlimefunItemId FERMENTER = id("fermenter");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(ELECTRIC_STOVE_TYPE);
        recipes.registerType(FERMENTER_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(CULINARY_WORKBENCH, "Culinary Workbench"));
        bridge.registerBoundBlock(items, item(ELECTRIC_STOVE, "Electric Stove"));
        bridge.registerBoundBlock(items, item(FERMENTER, "Fermenter"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(CULINARY_WORKBENCH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(ELECTRIC_STOVE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.KITCHEN_KNIFE, Materials.BUTTER)));
        recipes.register(new SlimefunRecipe(FERMENTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.YEAST, Materials.FLOUR)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Gastronomicon.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
