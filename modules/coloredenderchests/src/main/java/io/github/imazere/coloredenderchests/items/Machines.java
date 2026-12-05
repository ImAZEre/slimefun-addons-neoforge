package io.github.imazere.coloredenderchests.items;

import java.util.List;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** ColoredEnderChests machines — first playable slice. */
public final class Machines {
    public static final RecipeType ENDER_LINK_TYPE = new RecipeType(ColoredEnderChests.MOD_ID, "ender_link");

    public static final SlimefunItemId WHITE_ENDER_CHEST = id("white_ender_chest");
    public static final SlimefunItemId RED_ENDER_CHEST = id("red_ender_chest");
    public static final SlimefunItemId BLUE_ENDER_CHEST = id("blue_ender_chest");
    public static final SlimefunItemId GREEN_ENDER_CHEST = id("green_ender_chest");
    public static final SlimefunItemId ENDER_CHEST_LINKER = id("ender_chest_linker");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(ENDER_LINK_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(WHITE_ENDER_CHEST, "White Ender Chest"));
        bridge.registerBoundMachine(items, item(RED_ENDER_CHEST, "Red Ender Chest"));
        bridge.registerBoundMachine(items, item(BLUE_ENDER_CHEST, "Blue Ender Chest"));
        bridge.registerBoundMachine(items, item(GREEN_ENDER_CHEST, "Green Ender Chest"));
        bridge.registerBoundMachine(items, item(ENDER_CHEST_LINKER, "Ender Chest Linker"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(WHITE_ENDER_CHEST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ENDER_CHEST_FRAME)));
        recipes.register(new SlimefunRecipe(RED_ENDER_CHEST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.COLOR_MATRIX)));
        recipes.register(new SlimefunRecipe(BLUE_ENDER_CHEST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.LINKED_PEARL)));
        recipes.register(new SlimefunRecipe(GREEN_ENDER_CHEST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.LINKED_PEARL)));
        recipes.register(new SlimefunRecipe(ENDER_CHEST_LINKER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.LINKED_PEARL)));
        recipes.register(new SlimefunRecipe(Materials.LINKED_PEARL, Machines.ENDER_LINK_TYPE, List.of(Materials.ENDER_CHEST_FRAME)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ColoredEnderChests.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
