package io.github.imazere.gastronomicon.items;

import java.util.List;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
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

    /** Recipe families the electric kitchen automates (upstream runs every gastro station recipe). */
    public static List<RecipeType> kitchenStationTypes() {
        return List.of(
                CULINARY_WORKBENCH_TYPE,
                ELECTRIC_STOVE_TYPE,
                FERMENTER_TYPE,
                GRAIN_MILL_TYPE,
                MULTI_STOVE_TYPE,
                REFRIGERATOR_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, GastroIds.item(CULINARY_WORKBENCH, "Culinary Workbench"));
        bridge.registerBoundMachine(items, GastroIds.item(ELECTRIC_STOVE, "Electric Stove"));
        bridge.registerBoundMachine(items, GastroIds.item(FERMENTER, "Fermenter"));
        bridge.registerBoundMachine(items, GastroIds.item(GRAIN_MILL, "Grain Mill"));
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
        bridge.registerBoundMachine(items, GastroIds.item(Tools.CRAB_TRAP, "Crab Trap"));
        bridge.registerBoundMachine(items, GastroIds.item(CHEF_ANDROID, "Chef Android"));
        bridge.registerBoundMachine(items, GastroIds.item(CHEF_ANDROID_TRAINER, "Chef Android Trainer"));
        bridge.registerBoundMachine(items, GastroIds.item(LARGE_FERMENTER, "Large Fermenter"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(culinaryWorkbenchRecipe(CULINARY_WORKBENCH));
        recipes.register(electricStoveRecipe());
        recipes.register(fermenterRecipe());
        millRecipe(recipes, GRAIN_MILL);
        millRecipe(recipes, MILL);
        recipes.register(refrigeratorRecipe());
        recipes.register(multiStoveRecipe());
        recipes.register(electricKitchenTierOneRecipe(ELECTRIC_KITCHEN));
        recipes.register(electricKitchenTierOneRecipe(ELECTRIC_KITCHEN_I));
        recipes.register(electricKitchenTierTwoRecipe());
        recipes.register(electricKitchenTierThreeRecipe());
        recipes.register(fishingNetTierOneRecipe(FISHING_NET));
        recipes.register(fishingNetTierOneRecipe(FISHING_NET_I));
        recipes.register(fishingNetTierTwoRecipe());
        recipes.register(fishingNetTierThreeRecipe());
        recipes.register(huntingTrapRecipe());
        registerChefAndroidCraft(recipes);
        recipes.register(chefAndroidTrainerRecipe());
        recipes.register(largeFermenterRecipe());
    }

    private static SlimefunRecipe culinaryWorkbenchRecipe(SlimefunItemId result) {
        return SlimefunRecipe.ofIngredients(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:polished_granite"),
                RecipeIngredient.ofVanilla("minecraft:polished_granite"),
                RecipeIngredient.ofVanilla("minecraft:polished_granite"),
                RecipeIngredient.ofVanilla("minecraft:barrel"),
                RecipeIngredient.ofVanilla("minecraft:crafting_table"),
                RecipeIngredient.ofVanilla("minecraft:barrel"),
                RecipeIngredient.ofVanilla("minecraft:iron_block"),
                RecipeIngredient.ofVanilla("minecraft:dispenser"),
                RecipeIngredient.ofVanilla("minecraft:iron_block"));
    }

    private static SlimefunRecipe electricStoveRecipe() {
        return SlimefunRecipe.ofIngredients(
                ELECTRIC_STOVE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:heavy_weighted_pressure_plate"),
                RecipeIngredient.ofVanilla("minecraft:heavy_weighted_pressure_plate"),
                RecipeIngredient.ofVanilla("minecraft:heavy_weighted_pressure_plate"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL),
                RecipeIngredient.ofVanilla("minecraft:blast_furnace"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.SMALL_CAPACITOR),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL));
    }

    private static SlimefunRecipe fermenterRecipe() {
        return SlimefunRecipe.ofIngredients(
                FERMENTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:oak_fence"),
                RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                RecipeIngredient.ofVanilla("minecraft:oak_fence"),
                RecipeIngredient.ofVanilla("minecraft:oak_fence"),
                RecipeIngredient.ofVanilla("minecraft:barrel"),
                RecipeIngredient.ofVanilla("minecraft:oak_fence"),
                RecipeIngredient.ofVanilla("minecraft:oak_fence"),
                RecipeIngredient.ofVanilla("minecraft:barrel"),
                RecipeIngredient.ofVanilla("minecraft:oak_fence"));
    }

    private static void millRecipe(RecipeRegistry recipes, SlimefunItemId result) {
        GastroCraftGrid.registerEct(
                recipes,
                result,
                null,
                RecipeIngredient.ofVanilla("minecraft:hopper"),
                null,
                RecipeIngredient.ofVanilla("minecraft:iron_bars"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.DAMASCUS_STEEL_INGOT),
                RecipeIngredient.ofVanilla("minecraft:iron_bars"),
                null,
                RecipeIngredient.ofVanilla("minecraft:andesite_slab"),
                null);
    }

    private static SlimefunRecipe refrigeratorRecipe() {
        return SlimefunRecipe.ofIngredients(
                REFRIGERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.COOLING_UNIT),
                RecipeIngredient.ofVanilla("minecraft:iron_trapdoor"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.COOLING_UNIT),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.SMALL_CAPACITOR),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT));
    }

    private static SlimefunRecipe multiStoveRecipe() {
        return SlimefunRecipe.ofIngredients(
                MULTI_STOVE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:heavy_weighted_pressure_plate"),
                RecipeIngredient.ofVanilla("minecraft:heavy_weighted_pressure_plate"),
                RecipeIngredient.ofVanilla("minecraft:heavy_weighted_pressure_plate"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL),
                RecipeIngredient.ofVanilla("minecraft:blast_furnace"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.SMALL_CAPACITOR),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL));
    }

    private static SlimefunRecipe electricKitchenTierOneRecipe(SlimefunItemId result) {
        return SlimefunRecipe.ofIngredients(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(CULINARY_WORKBENCH),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CARBONADO_EDGED_CAPACITOR),
                RecipeIngredient.ofSlimefun(MULTI_STOVE),
                RecipeIngredient.ofSlimefun(REFRIGERATOR),
                RecipeIngredient.ofSlimefun(MILL),
                RecipeIngredient.ofSlimefun(FERMENTER),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.BLISTERING_INGOT_3),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CARGO_MOTOR),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.BLISTERING_INGOT_3));
    }

    private static SlimefunRecipe electricKitchenTierTwoRecipe() {
        return SlimefunRecipe.ofIngredients(
                ELECTRIC_KITCHEN_II,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:bricks"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.POWER_CRYSTAL),
                RecipeIngredient.ofVanilla("minecraft:bricks"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.ELECTRIC_MOTOR),
                RecipeIngredient.ofSlimefun(ELECTRIC_KITCHEN_I),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.ELECTRIC_MOTOR),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.DAMASCUS_STEEL_INGOT),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.HEATING_COIL),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.DAMASCUS_STEEL_INGOT));
    }

    private static SlimefunRecipe electricKitchenTierThreeRecipe() {
        return SlimefunRecipe.ofIngredients(
                ELECTRIC_KITCHEN_III,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_PLATE),
                RecipeIngredient.ofSlimefun(CHEF_ANDROID),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_PLATE),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.ELECTRIC_MOTOR),
                RecipeIngredient.ofSlimefun(ELECTRIC_KITCHEN_II),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.ELECTRIC_MOTOR),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_PLATE),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_PLATE),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_PLATE));
    }

    private static SlimefunRecipe fishingNetTierOneRecipe(SlimefunItemId result) {
        RecipeIngredient wire = RecipeIngredient.ofSlimefun(Tools.STEEL_WIRE);
        return SlimefunRecipe.ofIngredients(
                result,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                wire,
                wire,
                wire,
                wire,
                wire,
                wire,
                wire,
                wire,
                wire);
    }

    private static SlimefunRecipe fishingNetTierTwoRecipe() {
        RecipeIngredient alloy = RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_ALLOY_INGOT);
        return SlimefunRecipe.ofIngredients(
                FISHING_NET_II,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                alloy,
                alloy,
                RecipeIngredient.ofSlimefun(FISHING_NET_I),
                alloy,
                alloy);
    }

    private static SlimefunRecipe fishingNetTierThreeRecipe() {
        RecipeIngredient alloy = RecipeIngredient.ofSlimefun(GastroCrossAddonIds.REINFORCED_ALLOY_INGOT);
        return SlimefunRecipe.ofIngredients(
                FISHING_NET_III,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                alloy,
                alloy,
                alloy,
                alloy,
                RecipeIngredient.ofSlimefun(FISHING_NET_II),
                alloy,
                alloy,
                alloy,
                alloy);
    }

    private static SlimefunRecipe huntingTrapRecipe() {
        return SlimefunRecipe.ofIngredients(
                HUNTING_TRAP,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                RecipeIngredient.ofVanilla("minecraft:heavy_weighted_pressure_plate"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_INGOT),
                RecipeIngredient.ofSlimefun(Tools.STEEL_SPRING),
                RecipeIngredient.ofSlimefun(Tools.STEEL_SPRING),
                RecipeIngredient.ofSlimefun(Tools.STEEL_SPRING));
    }

    private static void registerChefAndroidCraft(RecipeRegistry recipes) {
        GastroCraftGrid.registerEct(
                recipes,
                CHEF_ANDROID,
                null,
                RecipeIngredient.ofSlimefun(Tools.CHEFS_HAT),
                null,
                RecipeIngredient.ofSlimefun(Materials.KITCHEN_KNIFE),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.PROGRAMMABLE_ANDROID_2),
                RecipeIngredient.ofSlimefun(Tools.ROLLING_PIN),
                null,
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.ELECTRIC_MOTOR),
                null);
    }

    private static SlimefunRecipe chefAndroidTrainerRecipe() {
        return SlimefunRecipe.ofIngredients(
                CHEF_ANDROID_TRAINER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                RecipeIngredient.ofVanilla("minecraft:oak_planks"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.CARGO_MOTOR),
                RecipeIngredient.ofVanilla("minecraft:oak_planks"),
                RecipeIngredient.ofVanilla("minecraft:oak_planks"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.MEDIUM_CAPACITOR),
                RecipeIngredient.ofVanilla("minecraft:oak_planks"));
    }

    private static SlimefunRecipe largeFermenterRecipe() {
        return SlimefunRecipe.ofIngredients(
                LARGE_FERMENTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                RecipeIngredient.ofVanilla("minecraft:oak_slab"),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                RecipeIngredient.ofSlimefun(FERMENTER),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE),
                RecipeIngredient.ofSlimefun(FERMENTER),
                RecipeIngredient.ofSlimefun(GastroCrossAddonIds.STEEL_PLATE));
    }
}