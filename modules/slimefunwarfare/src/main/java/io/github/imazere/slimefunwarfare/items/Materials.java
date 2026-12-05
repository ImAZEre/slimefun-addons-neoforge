package io.github.imazere.slimefunwarfare.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice SlimefunWarfare materials.
 *
 * <p>Full craft trees need Slimefun core alloys — stubbed for now.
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

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(LEAD_INGOT, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(STEEL_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_INGOT, LEAD_INGOT)));
        recipes.register(new SlimefunRecipe(GUN_BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_PLATE, STEEL_PLATE)));
        recipes.register(new SlimefunRecipe(BULLET_CASING, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(LEAD_INGOT)));
        recipes.register(new SlimefunRecipe(GUNPOWDER_CHARGE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(EXPLOSIVE_DUST, RecipeType.GRIND_STONE, List.of(GUNPOWDER_CHARGE)));
        recipes.register(new SlimefunRecipe(REINFORCED_CLOTH, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SCOPE_LENS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_PLATE)));
        recipes.register(new SlimefunRecipe(BASIC_ROUND, Machines.BULLET_PRESS_TYPE, List.of(BULLET_CASING, GUNPOWDER_CHARGE)));
        recipes.register(new SlimefunRecipe(EXPLOSIVE_CHARGE, Machines.EXPLOSIVE_SYNTH_TYPE, List.of(EXPLOSIVE_DUST, GUNPOWDER_CHARGE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunWarfare.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
