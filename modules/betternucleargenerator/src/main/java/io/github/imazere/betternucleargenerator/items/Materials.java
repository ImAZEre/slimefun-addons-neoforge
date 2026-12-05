package io.github.imazere.betternucleargenerator.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** BetterNuclearGenerator materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId URANIUM_PELLET = id("uranium_pellet");
    public static final SlimefunItemId ENRICHED_URANIUM = id("enriched_uranium");
    public static final SlimefunItemId FUEL_ROD = id("fuel_rod");
    public static final SlimefunItemId REACTOR_PLATING = id("reactor_plating");
    public static final SlimefunItemId COOLANT_CELL = id("coolant_cell");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(URANIUM_PELLET, "Uranium Pellet"));
        bridge.registerBoundItem(items, item(ENRICHED_URANIUM, "Enriched Uranium"));
        bridge.registerBoundItem(items, item(FUEL_ROD, "Fuel Rod"));
        bridge.registerBoundItem(items, item(REACTOR_PLATING, "Reactor Plating"));
        bridge.registerBoundItem(items, item(COOLANT_CELL, "Coolant Cell"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(URANIUM_PELLET, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ENRICHED_URANIUM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(URANIUM_PELLET)));
        recipes.register(new SlimefunRecipe(FUEL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ENRICHED_URANIUM)));
        recipes.register(new SlimefunRecipe(REACTOR_PLATING, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FUEL_ROD)));
        recipes.register(new SlimefunRecipe(COOLANT_CELL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(REACTOR_PLATING)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(BetterNuclearGenerator.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
