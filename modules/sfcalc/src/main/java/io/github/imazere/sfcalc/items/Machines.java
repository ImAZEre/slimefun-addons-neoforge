package io.github.imazere.sfcalc.items;

import java.util.List;

import io.github.imazere.sfcalc.SFCalc;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** SFCalc machines — first playable slice. */
public final class Machines {
    public static final RecipeType CALC_TYPE = new RecipeType(SFCalc.MOD_ID, "calc");

    public static final SlimefunItemId RECIPE_ANALYZER = id("recipe_analyzer");
    public static final SlimefunItemId COST_PROJECTOR = id("cost_projector");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(CALC_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(RECIPE_ANALYZER, "Recipe Analyzer"));
        bridge.registerBoundMachine(items, item(COST_PROJECTOR, "Cost Projector"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(RECIPE_ANALYZER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CALC_CHIP)));
        recipes.register(new SlimefunRecipe(COST_PROJECTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.RECIPE_SCANNER)));
        recipes.register(new SlimefunRecipe(Materials.MATH_CORE, Machines.CALC_TYPE, List.of(Materials.CALC_CHIP)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SFCalc.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
