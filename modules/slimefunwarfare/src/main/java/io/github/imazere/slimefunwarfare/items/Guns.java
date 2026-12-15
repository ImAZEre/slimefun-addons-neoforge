package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.List;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class Guns {
    public static final SlimefunItemId GUN_PISTOL = id("gun_pistol");
    public static final SlimefunItemId GUN_REVOLVER = id("gun_revolver");
    public static final SlimefunItemId GUN_MACHINE_GUN = id("gun_machine_gun");
    public static final SlimefunItemId GUN_MINIGUN = id("gun_minigun");
    public static final SlimefunItemId GUN_RIFLE = id("gun_rifle");
    public static final SlimefunItemId GUN_SHOTGUN = id("gun_shotgun");
    public static final SlimefunItemId GUN_ASSAULT_RIFLE = id("gun_assault_rifle");
    public static final SlimefunItemId GUN_SNIPER = id("gun_sniper");
    public static final SlimefunItemId GUN_ENERGY_RIFLE = id("gun_energy_rifle");

    private static final java.util.List<SlimefunItemId> ALL = java.util.List.of(
            GUN_PISTOL,
            GUN_REVOLVER,
            GUN_MACHINE_GUN,
            GUN_MINIGUN,
            GUN_RIFLE,
            GUN_SHOTGUN,
            GUN_ASSAULT_RIFLE,
            GUN_SNIPER,
            GUN_ENERGY_RIFLE);

    private Guns() {}

    public static java.util.List<SlimefunItemId> allFillable() {
        return ALL;
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(GUN_PISTOL, "Pistol"));
        bridge.registerBoundItem(items, item(GUN_REVOLVER, "Revolver"));
        bridge.registerBoundItem(items, item(GUN_MACHINE_GUN, "Machine Gun"));
        bridge.registerBoundItem(items, item(GUN_MINIGUN, "Minigun"));
        bridge.registerBoundItem(items, item(GUN_RIFLE, "Rifle"));
        bridge.registerBoundItem(items, item(GUN_SHOTGUN, "Shotgun"));
        bridge.registerBoundItem(items, item(GUN_ASSAULT_RIFLE, "Assault Rifle"));
        bridge.registerBoundItem(items, item(GUN_SNIPER, "Sniper Rifle"));
        bridge.registerBoundItem(items, item(GUN_ENERGY_RIFLE, "Energy Rifle"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(GUN_PISTOL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Components.GUN_CASE)));
        recipes.register(new SlimefunRecipe(GUN_REVOLVER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GUN_PISTOL)));
        recipes.register(new SlimefunRecipe(GUN_MACHINE_GUN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GUN_REVOLVER, Components.BARREL)));
        recipes.register(new SlimefunRecipe(GUN_MINIGUN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GUN_MACHINE_GUN)));
        recipes.register(new SlimefunRecipe(GUN_RIFLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Components.GUN_CASE, Components.BARREL)));
        recipes.register(new SlimefunRecipe(GUN_SHOTGUN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Components.GUN_CASE)));
        recipes.register(new SlimefunRecipe(GUN_ASSAULT_RIFLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GUN_RIFLE)));
        recipes.register(new SlimefunRecipe(GUN_SNIPER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GUN_ASSAULT_RIFLE)));
        recipes.register(new SlimefunRecipe(GUN_ENERGY_RIFLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Components.ENERGY_RECTIFIER)));
    }
}
