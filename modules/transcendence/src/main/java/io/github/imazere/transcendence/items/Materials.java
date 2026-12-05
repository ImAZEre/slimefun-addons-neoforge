package io.github.imazere.transcendence.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.transcendence.TranscEndence;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** TranscEndence materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId END_FRAGMENT = id("end_fragment");
    public static final SlimefunItemId VOID_ESSENCE = id("void_essence");
    public static final SlimefunItemId TRANSCENDENT_DUST = id("transcendent_dust");
    public static final SlimefunItemId HORIZON_PEARL = id("horizon_pearl");
    public static final SlimefunItemId STABILITY_ANCHOR = id("stability_anchor");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(END_FRAGMENT, "End Fragment"));
        bridge.registerBoundItem(items, item(VOID_ESSENCE, "Void Essence"));
        bridge.registerBoundItem(items, item(TRANSCENDENT_DUST, "Transcendent Dust"));
        bridge.registerBoundItem(items, item(HORIZON_PEARL, "Horizon Pearl"));
        bridge.registerBoundItem(items, item(STABILITY_ANCHOR, "Stability Anchor"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(END_FRAGMENT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VOID_ESSENCE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(END_FRAGMENT)));
        recipes.register(new SlimefunRecipe(TRANSCENDENT_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(VOID_ESSENCE)));
        recipes.register(new SlimefunRecipe(HORIZON_PEARL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TRANSCENDENT_DUST)));
        recipes.register(new SlimefunRecipe(STABILITY_ANCHOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(HORIZON_PEARL)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(TranscEndence.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
