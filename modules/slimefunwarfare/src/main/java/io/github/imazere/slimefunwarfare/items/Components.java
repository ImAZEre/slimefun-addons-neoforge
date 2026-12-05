package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class Components {
    public static final SlimefunItemId BORAX = id("borax");
    public static final SlimefunItemId BORON = id("boron");
    public static final SlimefunItemId SLIMESTEEL_INGOT = id("slimesteel_ingot");
    public static final SlimefunItemId REINFORCED_SLIMESTEEL_INGOT = id("reinforced_slimesteel_ingot");
    public static final SlimefunItemId SCOPE = id("scope");
    public static final SlimefunItemId BARREL = id("barrel");
    public static final SlimefunItemId ADVANCED_BARREL = id("advanced_barrel");
    public static final SlimefunItemId GUN_CASE = id("gun_case");
    public static final SlimefunItemId OSMIUM_DUST = id("osmium_dust");
    public static final SlimefunItemId OSMIUM_INGOT = id("osmium_ingot");
    public static final SlimefunItemId OSMIUM_SUPERALLOY = id("osmium_superalloy");
    public static final SlimefunItemId SEGGANESSON = id("segganesson");
    public static final SlimefunItemId ENERGY_RECTIFIER = id("energy_rectifier");
    public static final SlimefunItemId FIBER_OPTIC_GLASS = id("fiber_optic_glass");
    public static final SlimefunItemId FIBER_OPTIC_CABLE = id("fiber_optic_cable");
    public static final SlimefunItemId LASER_DIODE = id("laser_diode");
    public static final SlimefunItemId ULTRA_MAGNET = id("ultra_magnet");
    public static final SlimefunItemId RADIO = id("radio");

    private Components() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(BORAX, "Borax"));
        bridge.registerBoundItem(items, item(BORON, "Boron"));
        bridge.registerBoundItem(items, item(SLIMESTEEL_INGOT, "Slimesteel Ingot"));
        bridge.registerBoundItem(items, item(REINFORCED_SLIMESTEEL_INGOT, "Reinforced Slimesteel Ingot"));
        bridge.registerBoundItem(items, item(SCOPE, "Scope"));
        bridge.registerBoundItem(items, item(BARREL, "Barrel"));
        bridge.registerBoundItem(items, item(ADVANCED_BARREL, "Advanced Barrel"));
        bridge.registerBoundItem(items, item(GUN_CASE, "Gun Case"));
        bridge.registerBoundItem(items, item(OSMIUM_DUST, "Osmium Dust"));
        bridge.registerBoundItem(items, item(OSMIUM_INGOT, "Osmium Ingot"));
        bridge.registerBoundItem(items, item(OSMIUM_SUPERALLOY, "Osmium Superalloy"));
        bridge.registerBoundItem(items, item(SEGGANESSON, "Segganesson"));
        bridge.registerBoundItem(items, item(ENERGY_RECTIFIER, "Energy Rectifier"));
        bridge.registerBoundItem(items, item(FIBER_OPTIC_GLASS, "Fiber Optic Glass"));
        bridge.registerBoundItem(items, item(FIBER_OPTIC_CABLE, "Fiber Optic Cable"));
        bridge.registerBoundItem(items, item(LASER_DIODE, "Laser Diode"));
        bridge.registerBoundItem(items, item(ULTRA_MAGNET, "Ultra Magnet"));
        bridge.registerBoundItem(items, item(RADIO, "Radio"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(BORON, RecipeType.SMELTERY, List.of(BORAX)));
        recipes.register(new SlimefunRecipe(SLIMESTEEL_INGOT, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(REINFORCED_SLIMESTEEL_INGOT, RecipeType.SMELTERY, List.of(SLIMESTEEL_INGOT)));
        recipes.register(new SlimefunRecipe(SCOPE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SLIMESTEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ADVANCED_BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BARREL, REINFORCED_SLIMESTEEL_INGOT)));
        recipes.register(new SlimefunRecipe(GUN_CASE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SLIMESTEEL_INGOT)));
        recipes.register(new SlimefunRecipe(OSMIUM_DUST, RecipeType.ORE_CRUSHER, List.of(SpaceResources.OSMIUM_METEOR)));
        recipes.register(new SlimefunRecipe(OSMIUM_INGOT, RecipeType.SMELTERY, List.of(OSMIUM_DUST)));
        recipes.register(new SlimefunRecipe(OSMIUM_SUPERALLOY, RecipeType.SMELTERY, List.of(OSMIUM_INGOT)));
        recipes.register(new SlimefunRecipe(SEGGANESSON, RecipeType.ORE_CRUSHER, List.of(SpaceResources.SEGGANESSON_METEOR)));
        recipes.register(new SlimefunRecipe(ENERGY_RECTIFIER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(OSMIUM_SUPERALLOY)));
        recipes.register(new SlimefunRecipe(FIBER_OPTIC_GLASS, RecipeType.SMELTERY, List.of(RareEarths.ERBIUM_INGOT)));
        recipes.register(new SlimefunRecipe(FIBER_OPTIC_CABLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FIBER_OPTIC_GLASS)));
        recipes.register(new SlimefunRecipe(LASER_DIODE, RecipeType.SMELTERY, List.of(FIBER_OPTIC_GLASS)));
        recipes.register(new SlimefunRecipe(ULTRA_MAGNET, RecipeType.SMELTERY, List.of(RareEarths.NDFEB_ALLOY)));
        recipes.register(new SlimefunRecipe(RADIO, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
    }
}
