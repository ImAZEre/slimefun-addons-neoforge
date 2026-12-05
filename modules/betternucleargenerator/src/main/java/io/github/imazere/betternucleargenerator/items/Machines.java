package io.github.imazere.betternucleargenerator.items;

import java.util.List;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** BetterNuclearGenerator machines — first playable slice. */
public final class Machines {
    public static final RecipeType NUCLEAR_ENRICHMENT_TYPE = new RecipeType(BetterNuclearGenerator.MOD_ID, "nuclear_enrichment");

    public static final SlimefunItemId NUCLEAR_REACTOR = id("nuclear_reactor");
    public static final SlimefunItemId FUEL_ENRICHER = id("fuel_enricher");
    public static final SlimefunItemId COOLANT_INJECTOR = id("coolant_injector");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(NUCLEAR_ENRICHMENT_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(NUCLEAR_REACTOR, "Nuclear Reactor"));
        bridge.registerBoundMachine(items, item(FUEL_ENRICHER, "Fuel Enricher"));
        bridge.registerBoundMachine(items, item(COOLANT_INJECTOR, "Coolant Injector"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(NUCLEAR_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.URANIUM_PELLET)));
        recipes.register(new SlimefunRecipe(FUEL_ENRICHER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ENRICHED_URANIUM)));
        recipes.register(new SlimefunRecipe(COOLANT_INJECTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.FUEL_ROD)));
        recipes.register(new SlimefunRecipe(Materials.COOLANT_CELL, Machines.NUCLEAR_ENRICHMENT_TYPE, List.of(Materials.URANIUM_PELLET)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(BetterNuclearGenerator.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
