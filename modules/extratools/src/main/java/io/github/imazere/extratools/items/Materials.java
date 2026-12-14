package io.github.imazere.extratools.items;

import java.util.List;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** ExtraTools materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId REINFORCED_HANDLE = id("reinforced_handle");
    public static final SlimefunItemId TOOL_ALLOY = id("tool_alloy");
    public static final SlimefunItemId EXCAVATOR_HEAD = id("excavator_head");
    public static final SlimefunItemId LUMBER_AXE_BLADE = id("lumber_axe_blade");
    public static final SlimefunItemId HAMMER_CORE = id("hammer_core");
    public static final SlimefunItemId VEIN_PICKAXE = id("vein_pickaxe");
    public static final SlimefunItemId LUMBER_AXE = id("lumber_axe");
    public static final SlimefunItemId EXCAVATOR = id("excavator");
    public static final SlimefunItemId HAMMER = id("hammer");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(REINFORCED_HANDLE, "Reinforced Handle"));
        bridge.registerBoundItem(items, item(TOOL_ALLOY, "Tool Alloy"));
        bridge.registerBoundItem(items, item(EXCAVATOR_HEAD, "Excavator Head"));
        bridge.registerBoundItem(items, item(LUMBER_AXE_BLADE, "Lumber Axe Blade"));
        bridge.registerBoundItem(items, item(HAMMER_CORE, "Hammer Core"));
        bridge.registerBoundItem(items, item(VEIN_PICKAXE, "Vein Pickaxe"));
        bridge.registerBoundItem(items, item(LUMBER_AXE, "Lumber Axe"));
        bridge.registerBoundItem(items, item(EXCAVATOR, "Excavator"));
        bridge.registerBoundItem(items, item(HAMMER, "Hammer"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(SlimefunRecipe.ofIngredients(
                REINFORCED_HANDLE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofVanilla("minecraft:iron_ingot"),
                RecipeIngredient.ofVanilla("minecraft:stick")));
        recipes.register(SlimefunRecipe.ofIngredients(
                HAMMER,
                RecipeType.MAGIC_WORKBENCH,
                RecipeIngredient.ofVanilla("minecraft:iron_ingot"),
                RecipeIngredient.ofVanilla("minecraft:iron_ingot"),
                RecipeIngredient.ofVanilla("minecraft:iron_ingot"),
                RecipeIngredient.ofVanilla("minecraft:iron_ingot"),
                RecipeIngredient.ofVanilla("minecraft:stick"),
                RecipeIngredient.ofVanilla("minecraft:iron_ingot"),
                RecipeIngredient.EMPTY_SLOT,
                RecipeIngredient.ofVanilla("minecraft:stick"),
                RecipeIngredient.EMPTY_SLOT));
        recipes.register(new SlimefunRecipe(TOOL_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(REINFORCED_HANDLE)));
        recipes.register(new SlimefunRecipe(EXCAVATOR_HEAD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TOOL_ALLOY)));
        recipes.register(new SlimefunRecipe(LUMBER_AXE_BLADE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(EXCAVATOR_HEAD)));
        recipes.register(new SlimefunRecipe(HAMMER_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LUMBER_AXE_BLADE)));
        recipes.register(new SlimefunRecipe(VEIN_PICKAXE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(HAMMER_CORE)));
        recipes.register(new SlimefunRecipe(LUMBER_AXE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(VEIN_PICKAXE)));
        recipes.register(new SlimefunRecipe(EXCAVATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LUMBER_AXE)));
        recipes.register(new SlimefunRecipe(HAMMER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(EXCAVATOR)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExtraTools.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
