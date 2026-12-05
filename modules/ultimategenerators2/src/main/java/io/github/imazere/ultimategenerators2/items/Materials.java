package io.github.imazere.ultimategenerators2.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.ultimategenerators2.UltimateGenerators2;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** UltimateGenerators2 materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId GENERATOR_CORE = id("generator_core");
    public static final SlimefunItemId BIOFUEL_CELL = id("biofuel_cell");
    public static final SlimefunItemId SOLAR_WAFER = id("solar_wafer");
    public static final SlimefunItemId ENDER_CRYSTAL_SHARD = id("ender_crystal_shard");
    public static final SlimefunItemId REACTOR_CASING = id("reactor_casing");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(GENERATOR_CORE, "Generator Core"));
        bridge.registerBoundItem(items, item(BIOFUEL_CELL, "Biofuel Cell"));
        bridge.registerBoundItem(items, item(SOLAR_WAFER, "Solar Wafer"));
        bridge.registerBoundItem(items, item(ENDER_CRYSTAL_SHARD, "Ender Crystal Shard"));
        bridge.registerBoundItem(items, item(REACTOR_CASING, "Reactor Casing"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(GENERATOR_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BIOFUEL_CELL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GENERATOR_CORE)));
        recipes.register(new SlimefunRecipe(SOLAR_WAFER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(BIOFUEL_CELL)));
        recipes.register(new SlimefunRecipe(ENDER_CRYSTAL_SHARD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SOLAR_WAFER)));
        recipes.register(new SlimefunRecipe(REACTOR_CASING, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ENDER_CRYSTAL_SHARD)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(UltimateGenerators2.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
