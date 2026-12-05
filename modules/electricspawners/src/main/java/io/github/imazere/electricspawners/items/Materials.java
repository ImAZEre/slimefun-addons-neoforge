package io.github.imazere.electricspawners.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** ElectricSpawners materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId SPAWNER_CORE = id("spawner_core");
    public static final SlimefunItemId SOUL_FRAGMENT = id("soul_fragment");
    public static final SlimefunItemId MOB_ESSENCE_ZOMBIE = id("mob_essence_zombie");
    public static final SlimefunItemId MOB_ESSENCE_SKELETON = id("mob_essence_skeleton");
    public static final SlimefunItemId MOB_ESSENCE_COW = id("mob_essence_cow");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(SPAWNER_CORE, "Spawner Core"));
        bridge.registerBoundItem(items, item(SOUL_FRAGMENT, "Soul Fragment"));
        bridge.registerBoundItem(items, item(MOB_ESSENCE_ZOMBIE, "Zombie Essence"));
        bridge.registerBoundItem(items, item(MOB_ESSENCE_SKELETON, "Skeleton Essence"));
        bridge.registerBoundItem(items, item(MOB_ESSENCE_COW, "Cow Essence"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SPAWNER_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SOUL_FRAGMENT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SPAWNER_CORE)));
        recipes.register(new SlimefunRecipe(MOB_ESSENCE_ZOMBIE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SOUL_FRAGMENT)));
        recipes.register(new SlimefunRecipe(MOB_ESSENCE_SKELETON, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MOB_ESSENCE_ZOMBIE)));
        recipes.register(new SlimefunRecipe(MOB_ESSENCE_COW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MOB_ESSENCE_SKELETON)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ElectricSpawners.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
