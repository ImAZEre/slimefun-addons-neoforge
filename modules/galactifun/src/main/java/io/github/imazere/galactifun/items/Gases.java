package io.github.imazere.galactifun.items;

import java.util.List;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Atmospheric gas canisters from upstream Gas enum (excludes OTHER).
 *
 * <p>Inventory ATMOSPHERIC_GAS_ prefix row is the dynamic family covered by these 10 ids.
 */
public final class Gases {
    public static final int ITEM_COUNT = 10;

    public static final SlimefunItemId OXYGEN = id("atmospheric_gas_oxygen");
    public static final SlimefunItemId NITROGEN = id("atmospheric_gas_nitrogen");
    public static final SlimefunItemId CARBON_DIOXIDE = id("atmospheric_gas_carbon_dioxide");
    public static final SlimefunItemId WATER = id("atmospheric_gas_water");
    public static final SlimefunItemId HELIUM = id("atmospheric_gas_helium");
    public static final SlimefunItemId ARGON = id("atmospheric_gas_argon");
    public static final SlimefunItemId METHANE = id("atmospheric_gas_methane");
    public static final SlimefunItemId HYDROCARBONS = id("atmospheric_gas_hydrocarbons");
    public static final SlimefunItemId HYDROGEN = id("atmospheric_gas_hydrogen");
    public static final SlimefunItemId AMMONIA = id("atmospheric_gas_ammonia");

    private Gases() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerItem(bridge, items, OXYGEN, "Oxygen Gas Canister");
        registerItem(bridge, items, NITROGEN, "Nitrogen Gas Canister");
        registerItem(bridge, items, CARBON_DIOXIDE, "Carbon Dioxide Gas Canister");
        registerItem(bridge, items, WATER, "Water Gas Canister");
        registerItem(bridge, items, HELIUM, "Helium Gas Canister");
        registerItem(bridge, items, ARGON, "Argon Gas Canister");
        registerItem(bridge, items, METHANE, "Methane Gas Canister");
        registerItem(bridge, items, HYDROCARBONS, "Hydrocarbons Gas Canister");
        registerItem(bridge, items, HYDROGEN, "Hydrogen Gas Canister");
        registerItem(bridge, items, AMMONIA, "Ammonia Gas Canister");
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(OXYGEN, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(NITROGEN, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CARBON_DIOXIDE, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(WATER, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(HELIUM, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ARGON, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(METHANE, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(HYDROCARBONS, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(HYDROGEN, Machines.ATMOSPHERIC_HARVESTER_TYPE,
                java.util.Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AMMONIA, Machines.CHEMICAL_REACTOR_TYPE,
                List.of(NITROGEN, HYDROGEN, HYDROGEN, HYDROGEN)));
    }

    private static void registerItem(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundItem(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }
}
