package io.github.imazere.slimefunwarfare.items;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice PORT_ONLY aliases — excluded from fillable CLEAN; {@link RecipeType#NULL} avoids BFS seeding.
 */
public final class Materials {
    public static final SlimefunItemId GUN_BARREL = id("gun_barrel");
    public static final SlimefunItemId BULLET_CASING = id("bullet_casing");
    public static final SlimefunItemId GUNPOWDER_CHARGE = id("gunpowder_charge");
    public static final SlimefunItemId EXPLOSIVE_DUST = id("explosive_dust");
    public static final SlimefunItemId REINFORCED_CLOTH = id("reinforced_cloth");
    public static final SlimefunItemId LEAD_INGOT = id("lead_ingot");
    public static final SlimefunItemId STEEL_PLATE = id("steel_plate");
    public static final SlimefunItemId SCOPE_LENS = id("scope_lens");
    public static final SlimefunItemId BASIC_ROUND = id("basic_round");
    public static final SlimefunItemId EXPLOSIVE_CHARGE = id("explosive_charge");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(GUN_BARREL, "Gun Barrel"));
        bridge.registerBoundItem(items, item(BULLET_CASING, "Bullet Casing"));
        bridge.registerBoundItem(items, item(GUNPOWDER_CHARGE, "Gunpowder Charge"));
        bridge.registerBoundItem(items, item(EXPLOSIVE_DUST, "Explosive Dust"));
        bridge.registerBoundItem(items, item(REINFORCED_CLOTH, "Reinforced Cloth"));
        bridge.registerBoundItem(items, item(LEAD_INGOT, "Lead Ingot"));
        bridge.registerBoundItem(items, item(STEEL_PLATE, "Steel Plate"));
        bridge.registerBoundItem(items, item(SCOPE_LENS, "Scope Lens"));
        bridge.registerBoundItem(items, item(BASIC_ROUND, "Basic Round"));
        bridge.registerBoundItem(items, item(EXPLOSIVE_CHARGE, "Explosive Charge"));
    }

    public static void registerPortOnlyRecipes(RecipeRegistry recipes) {
        nullRecipe(recipes, LEAD_INGOT);
        nullRecipe(recipes, STEEL_PLATE);
        nullRecipe(recipes, GUN_BARREL);
        nullRecipe(recipes, BULLET_CASING);
        nullRecipe(recipes, GUNPOWDER_CHARGE);
        nullRecipe(recipes, EXPLOSIVE_DUST);
        nullRecipe(recipes, REINFORCED_CLOTH);
        nullRecipe(recipes, SCOPE_LENS);
        nullRecipe(recipes, BASIC_ROUND);
        nullRecipe(recipes, EXPLOSIVE_CHARGE);
        nullRecipe(recipes, Machines.ARMORY_BENCH);
    }

    private static void nullRecipe(RecipeRegistry recipes, SlimefunItemId id) {
        recipes.register(new SlimefunRecipe(id, RecipeType.NULL, java.util.List.of()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunWarfare.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}