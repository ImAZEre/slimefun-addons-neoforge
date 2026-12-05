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

public final class Melee {
    public static final SlimefunItemId ENERGY_BLADE = id("energy_blade");
    public static final SlimefunItemId BATTLE_AXE = id("battle_axe");
    public static final SlimefunItemId OSMIUM_SWORD = id("osmium_sword");
    public static final SlimefunItemId DUMMY = id("dummy");

    private Melee() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ENERGY_BLADE, "Energy Blade"));
        bridge.registerBoundItem(items, item(BATTLE_AXE, "Battle Axe"));
        bridge.registerBoundItem(items, item(OSMIUM_SWORD, "Osmium Sword"));
        bridge.registerBoundItem(items, item(DUMMY, "Dummy Spawn Egg"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(BATTLE_AXE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(OSMIUM_SWORD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Components.OSMIUM_INGOT)));
        recipes.register(new SlimefunRecipe(ENERGY_BLADE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Components.ENERGY_RECTIFIER)));
        recipes.register(new SlimefunRecipe(DUMMY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
    }
}
