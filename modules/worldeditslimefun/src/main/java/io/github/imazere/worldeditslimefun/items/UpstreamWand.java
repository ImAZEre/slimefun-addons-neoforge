package io.github.imazere.worldeditslimefun.items;

import java.util.List;

import io.github.imazere.worldeditslimefun.WorldEditSlimefun;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream WorldEditSlimefun wand from
 * https://github.com/Slimefun-Addon-Community/WorldEditSlimefun Items.java (WESF_WAND).
 */
public final class UpstreamWand {
    public static final int ITEM_COUNT = 1;

    public static final SlimefunItemId WESF_WAND = id("wesf_wand");

    private UpstreamWand() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(WESF_WAND, "WorldEdit Slimefun Wand"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        recipes.register(new SlimefunRecipe(WESF_WAND, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(motor)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(WorldEditSlimefun.MOD_ID, path);
    }
}
