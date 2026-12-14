package io.github.imazere.gastronomicon.items;

import java.util.List;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Gastronomicon workstations (placeable blocks). */
public final class Machines {
    public static final RecipeType CULINARY_WORKBENCH_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "culinary_workbench");
    public static final RecipeType ELECTRIC_STOVE_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "electric_stove");
    public static final RecipeType FERMENTER_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "fermenter");
    public static final RecipeType GRAIN_MILL_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "grain_mill");
    public static final RecipeType MULTI_STOVE_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "multi_stove");
    public static final RecipeType REFRIGERATOR_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "refrigerator");
    public static final RecipeType ELECTRIC_KITCHEN_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "electric_kitchen");
    public static final RecipeType FISHING_NET_TYPE =
            new RecipeType(Gastronomicon.MOD_ID, "fishing_net");

    public static final SlimefunItemId CULINARY_WORKBENCH = GastroIds.id("culinary_workbench");
    public static final SlimefunItemId ELECTRIC_STOVE = GastroIds.id("electric_stove");
    public static final SlimefunItemId FERMENTER = GastroIds.id("fermenter");
    public static final SlimefunItemId GRAIN_MILL = GastroIds.id("grain_mill");
    /** Upstream {@code GN_MILL} after GN_ strip. */
    public static final SlimefunItemId MILL = GastroIds.id("mill");
    public static final SlimefunItemId REFRIGERATOR = GastroIds.id("refrigerator");
    public static final SlimefunItemId MULTI_STOVE = GastroIds.id("multi_stove");
    public static final SlimefunItemId ELECTRIC_KITCHEN = GastroIds.id("electric_kitchen");
    /** Upstream {@code GN_ELECTRIC_KITCHEN_I}. */
    public static final SlimefunItemId ELECTRIC_KITCHEN_I = GastroIds.id("electric_kitchen_i");
    public static final SlimefunItemId ELECTRIC_KITCHEN_II = GastroIds.id("electric_kitchen_ii");
    public static final SlimefunItemId ELECTRIC_KITCHEN_III = GastroIds.id("electric_kitchen_iii");
    public static final SlimefunItemId FISHING_NET = GastroIds.id("fishing_net");
    /** Upstream {@code GN_FISHING_NET_I}. */
    public static final SlimefunItemId FISHING_NET_I = GastroIds.id("fishing_net_i");
    public static final SlimefunItemId FISHING_NET_II = GastroIds.id("fishing_net_ii");
    public static final SlimefunItemId FISHING_NET_III = GastroIds.id("fishing_net_iii");
    public static final SlimefunItemId HUNTING_TRAP = GastroIds.id("hunting_trap");
    public static final SlimefunItemId CHEF_ANDROID = GastroIds.id("chef_android");
    public static final SlimefunItemId CHEF_ANDROID_TRAINER = GastroIds.id("chef_android_trainer");
    public static final SlimefunItemId LARGE_FERMENTER = GastroIds.id("large_fermenter");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(CULINARY_WORKBENCH_TYPE);
        recipes.registerType(ELECTRIC_STOVE_TYPE);
        recipes.registerType(FERMENTER_TYPE);
        recipes.registerType(GRAIN_MILL_TYPE);
        recipes.registerType(MULTI_STOVE_TYPE);
        recipes.registerType(REFRIGERATOR_TYPE);
        recipes.registerType(ELECTRIC_KITCHEN_TYPE);
        recipes.registerType(FISHING_NET_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, GastroIds.item(CULINARY_WORKBENCH, "Culinary Workbench"));
        bridge.registerBoundMachine(items, GastroIds.item(ELECTRIC_STOVE, "Electric Stove"));
        bridge.registerBoundMachine(items, GastroIds.item(FERMENTER, "Fermenter"));
        bridge.registerBoundMachine(items, GastroIds.item(GRAIN_MILL, "Grain Mill"));
        // Upstream stack IDs strip GN_ → mill / fishing_net_i / electric_kitchen_i (soft-match aliases).
        bridge.registerBoundMachine(items, GastroIds.item(MILL, "Grain Mill"));
        bridge.registerBoundMachine(items, GastroIds.item(REFRIGERATOR, "Refrigerator"));
        bridge.registerBoundMachine(items, GastroIds.item(MULTI_STOVE, "Multi-Stove"));
        bridge.registerBoundMachine(items, GastroIds.item(ELECTRIC_KITCHEN, "Electric Kitchen"));
        bridge.registerBoundMachine(items, GastroIds.item(ELECTRIC_KITCHEN_I, "Electric Kitchen"));
        bridge.registerBoundMachine(items, GastroIds.item(ELECTRIC_KITCHEN_II, "Electric Kitchen II"));
        bridge.registerBoundMachine(items, GastroIds.item(ELECTRIC_KITCHEN_III, "Electric Kitchen III"));
        bridge.registerBoundMachine(items, GastroIds.item(FISHING_NET, "Fishing Net"));
        bridge.registerBoundMachine(items, GastroIds.item(FISHING_NET_I, "Fishing Net"));
        bridge.registerBoundMachine(items, GastroIds.item(FISHING_NET_II, "Fishing Net II"));
        bridge.registerBoundMachine(items, GastroIds.item(FISHING_NET_III, "Fishing Net III"));
        bridge.registerBoundMachine(items, GastroIds.item(HUNTING_TRAP, "Hunting Trap"));
        bridge.registerBoundMachine(items, GastroIds.item(CHEF_ANDROID, "Chef Android"));
        bridge.registerBoundMachine(items, GastroIds.item(CHEF_ANDROID_TRAINER, "Chef Android Trainer"));
        bridge.registerBoundMachine(items, GastroIds.item(LARGE_FERMENTER, "Large Fermenter"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(CULINARY_WORKBENCH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(ELECTRIC_STOVE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.KITCHEN_KNIFE, Materials.BUTTER)));
        recipes.register(new SlimefunRecipe(FERMENTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.YEAST, Materials.FLOUR)));
        recipes.register(new SlimefunRecipe(GRAIN_MILL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.KITCHEN_KNIFE, Tools.STEEL_BOWL)));
        recipes.register(new SlimefunRecipe(REFRIGERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.BUTTER)));
        recipes.register(new SlimefunRecipe(MULTI_STOVE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ELECTRIC_STOVE, Tools.BAKING_TRAY)));
        recipes.register(new SlimefunRecipe(ELECTRIC_KITCHEN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MULTI_STOVE)));
        recipes.register(new SlimefunRecipe(ELECTRIC_KITCHEN_II, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ELECTRIC_KITCHEN)));
        recipes.register(new SlimefunRecipe(ELECTRIC_KITCHEN_III, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ELECTRIC_KITCHEN_II)));
        recipes.register(new SlimefunRecipe(FISHING_NET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Tools.STEEL_WIRE)));
        recipes.register(new SlimefunRecipe(FISHING_NET_II, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FISHING_NET)));
        recipes.register(new SlimefunRecipe(FISHING_NET_III, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FISHING_NET_II)));
        recipes.register(new SlimefunRecipe(HUNTING_TRAP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Tools.STEEL_SPRING)));
        recipes.register(new SlimefunRecipe(CHEF_ANDROID, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(CULINARY_WORKBENCH, Tools.CHEFS_HAT)));
        recipes.register(new SlimefunRecipe(CHEF_ANDROID_TRAINER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(CHEF_ANDROID)));
        recipes.register(new SlimefunRecipe(LARGE_FERMENTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FERMENTER, FERMENTER)));
    }
}
