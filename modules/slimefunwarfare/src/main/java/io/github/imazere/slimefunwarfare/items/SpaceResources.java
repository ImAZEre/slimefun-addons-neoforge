package io.github.imazere.slimefunwarfare.items;

import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.id;
import static io.github.imazere.slimefunwarfare.items.WarfareItemFactory.item;

import java.util.Collections;

import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

public final class SpaceResources {
    public static final SlimefunItemId OSMIUM_METEOR = id("osmium_meteor");
    public static final SlimefunItemId SEGGANESSON_METEOR = id("segganesson_meteor");

    private SpaceResources() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(OSMIUM_METEOR, "Osmium Meteor"));
        bridge.registerBoundBlock(items, item(SEGGANESSON_METEOR, "Segganesson Meteor"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(OSMIUM_METEOR, Machines.METEOR_ATTRACTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SEGGANESSON_METEOR, Machines.METEOR_ATTRACTOR_TYPE, Collections.emptyList()));
    }
}
