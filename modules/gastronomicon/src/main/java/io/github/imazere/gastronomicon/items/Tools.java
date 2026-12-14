package io.github.imazere.gastronomicon.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Gastronomicon workstation tools and sickles. */
public final class Tools {
    public static final SlimefunItemId ROLLING_PIN = GastroIds.id("rolling_pin");
    public static final SlimefunItemId BLENDER = GastroIds.id("blender");
    public static final SlimefunItemId MORTAR_AND_PESTLE = GastroIds.id("mortar_and_pestle");
    public static final SlimefunItemId PEELER = GastroIds.id("peeler");
    public static final SlimefunItemId WHISK = GastroIds.id("whisk");
    public static final SlimefunItemId DISTILLATION_CHAMBER = GastroIds.id("distillation_chamber");
    public static final SlimefunItemId BAKING_TRAY = GastroIds.id("baking_tray");
    public static final SlimefunItemId FRYING_PAN = GastroIds.id("frying_pan");
    public static final SlimefunItemId STEEL_POT = GastroIds.id("steel_pot");
    public static final SlimefunItemId STEEL_BOWL = GastroIds.id("steel_bowl");
    public static final SlimefunItemId STEEL_WIRE = GastroIds.id("steel_wire");
    public static final SlimefunItemId STEEL_SPRING = GastroIds.id("steel_spring");
    public static final SlimefunItemId CRAB_TRAP = GastroIds.id("crab_trap");
    public static final SlimefunItemId CHEFS_HAT = GastroIds.id("chefs_hat");
    public static final SlimefunItemId WOODEN_SICKLE = GastroIds.id("wooden_sickle");
    public static final SlimefunItemId STEEL_SICKLE = GastroIds.id("steel_sickle");
    public static final SlimefunItemId REINFORCED_SICKLE = GastroIds.id("reinforced_sickle");

    private Tools() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, GastroIds.item(ROLLING_PIN, "Rolling Pin"));
        bridge.registerBoundItem(items, GastroIds.item(BLENDER, "Blender"));
        bridge.registerBoundItem(items, GastroIds.item(MORTAR_AND_PESTLE, "Mortar and Pestle"));
        bridge.registerBoundItem(items, GastroIds.item(PEELER, "Peeler"));
        bridge.registerBoundItem(items, GastroIds.item(WHISK, "Whisk"));
        bridge.registerBoundItem(items, GastroIds.item(DISTILLATION_CHAMBER, "Distillation Chamber"));
        bridge.registerBoundItem(items, GastroIds.item(BAKING_TRAY, "Baking Tray"));
        bridge.registerBoundItem(items, GastroIds.item(FRYING_PAN, "Frying Pan"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_POT, "Steel Pot"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_BOWL, "Steel Bowl"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_WIRE, "Steel Wire"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_SPRING, "Steel Spring"));
        bridge.registerBoundItem(items, GastroIds.item(CRAB_TRAP, "Crab Trap"));
        bridge.registerBoundItem(items, GastroIds.item(CHEFS_HAT, "Chef's Hat"));
        bridge.registerBoundItem(items, GastroIds.item(WOODEN_SICKLE, "Wooden Sickle"));
        bridge.registerBoundItem(items, GastroIds.item(STEEL_SICKLE, "Steel Sickle"));
        bridge.registerBoundItem(items, GastroIds.item(REINFORCED_SICKLE, "Reinforced Sickle"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ROLLING_PIN, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(BLENDER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(MORTAR_AND_PESTLE, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(PEELER, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(WHISK, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(DISTILLATION_CHAMBER, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(BAKING_TRAY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(FRYING_PAN, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(STEEL_POT, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(STEEL_BOWL, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(STEEL_WIRE, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(STEEL_SPRING, Machines.CULINARY_WORKBENCH_TYPE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(CRAB_TRAP, Machines.CULINARY_WORKBENCH_TYPE, List.of(STEEL_WIRE)));
        recipes.register(new SlimefunRecipe(CHEFS_HAT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.KITCHEN_KNIFE)));
        recipes.register(new SlimefunRecipe(WOODEN_SICKLE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(STEEL_SICKLE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(REINFORCED_SICKLE, RecipeType.NULL, Collections.emptyList()));
    }
}
