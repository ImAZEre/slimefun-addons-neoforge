package io.github.imazere.sfcalc.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.sfcalc.SFCalc;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** SFCalc materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId CALC_CHIP = id("calc_chip");
    public static final SlimefunItemId RECIPE_SCANNER = id("recipe_scanner");
    public static final SlimefunItemId COST_LEDGER = id("cost_ledger");
    public static final SlimefunItemId MATH_CORE = id("math_core");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(CALC_CHIP, "Calc Chip"));
        bridge.registerBoundItem(items, item(RECIPE_SCANNER, "Recipe Scanner"));
        bridge.registerBoundItem(items, item(COST_LEDGER, "Cost Ledger"));
        bridge.registerBoundItem(items, item(MATH_CORE, "Math Core"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(CALC_CHIP, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(RECIPE_SCANNER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(CALC_CHIP)));
        recipes.register(new SlimefunRecipe(COST_LEDGER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(RECIPE_SCANNER)));
        recipes.register(new SlimefunRecipe(MATH_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COST_LEDGER)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SFCalc.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
