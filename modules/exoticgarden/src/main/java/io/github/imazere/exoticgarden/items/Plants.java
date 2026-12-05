package io.github.imazere.exoticgarden.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice ExoticGarden plants, berries, and bushes.
 *
 * <p>Ported from upstream {@code ExoticGarden#registerBerry}/{@code registerPlant}
 * (TheBusyBiscuit / Slimefun-Addon-Community). World growth / harvest listeners are TODO.
 */
public final class Plants {
    public static final SlimefunItemId GRAPE = id("grape");
    public static final SlimefunItemId BLUEBERRY = id("blueberry");
    public static final SlimefunItemId STRAWBERRY = id("strawberry");
    public static final SlimefunItemId TOMATO = id("tomato");
    public static final SlimefunItemId LETTUCE = id("lettuce");
    public static final SlimefunItemId TEA_LEAF = id("tea_leaf");

    public static final SlimefunItemId GRAPE_BUSH = id("grape_bush");
    public static final SlimefunItemId BLUEBERRY_BUSH = id("blueberry_bush");
    public static final SlimefunItemId STRAWBERRY_BUSH = id("strawberry_bush");

    private Plants() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(GRAPE, "Grape"));
        bridge.registerBoundItem(items, item(BLUEBERRY, "Blueberry"));
        bridge.registerBoundItem(items, item(STRAWBERRY, "Strawberry"));
        bridge.registerBoundItem(items, item(TOMATO, "Tomato"));
        bridge.registerBoundItem(items, item(LETTUCE, "Lettuce"));
        bridge.registerBoundItem(items, item(TEA_LEAF, "Tea Leaf"));

        bridge.registerBoundBlock(items, item(GRAPE_BUSH, "Grape Bush"));
        bridge.registerBoundBlock(items, item(BLUEBERRY_BUSH, "Blueberry Bush"));
        bridge.registerBoundBlock(items, item(STRAWBERRY_BUSH, "Strawberry Bush"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Harvest stubs: bush → berry (world harvest listener is TODO)
        recipes.register(new SlimefunRecipe(GRAPE, Foods.HARVEST_BUSH, List.of(GRAPE_BUSH)));
        recipes.register(new SlimefunRecipe(BLUEBERRY, Foods.HARVEST_BUSH, List.of(BLUEBERRY_BUSH)));
        recipes.register(new SlimefunRecipe(STRAWBERRY, Foods.HARVEST_BUSH, List.of(STRAWBERRY_BUSH)));

        // Plant drops from grass (upstream BREAKING_GRASS) — empty inputs until vanilla matching exists
        recipes.register(new SlimefunRecipe(TOMATO, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LETTUCE, Foods.BREAKING_GRASS, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TEA_LEAF, Foods.BREAKING_GRASS, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExoticGarden.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
