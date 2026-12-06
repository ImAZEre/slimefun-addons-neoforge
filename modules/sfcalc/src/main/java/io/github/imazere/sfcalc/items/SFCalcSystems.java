package io.github.imazere.sfcalc.items;

import java.util.Collections;

import io.github.imazere.sfcalc.SFCalc;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Catalog markers for SFCalc command / calculator / string-registry systems so inventory soft-ids
 * {@code SFCALC_COMMAND}, {@code SFCALC_CALCULATOR}, {@code SFCALC_STRING_REGISTRY} resolve.
 */
public final class SFCalcSystems {
    public static final int ITEM_COUNT = 3;

    public static final SlimefunItemId SFCALC_COMMAND = id("sfcalc_command");
    public static final SlimefunItemId SFCALC_CALCULATOR = id("sfcalc_calculator");
    public static final SlimefunItemId SFCALC_STRING_REGISTRY = id("sfcalc_string_registry");

    private SFCalcSystems() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(SFCALC_COMMAND, "SFCalc Command"));
        bridge.registerBoundItem(items, new SlimefunItem(SFCALC_CALCULATOR, "SFCalc Calculator"));
        bridge.registerBoundItem(items, new SlimefunItem(SFCALC_STRING_REGISTRY, "SFCalc String Registry"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SFCALC_COMMAND, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SFCALC_CALCULATOR, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SFCALC_STRING_REGISTRY, RecipeType.NULL, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SFCalc.MOD_ID, path);
    }
}
