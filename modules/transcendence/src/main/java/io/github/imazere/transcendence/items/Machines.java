package io.github.imazere.transcendence.items;

import java.util.List;

import io.github.imazere.transcendence.TranscEndence;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** TranscEndence machines — first playable slice. */
public final class Machines {
    public static final RecipeType TRANSCEND_TYPE = new RecipeType(TranscEndence.MOD_ID, "transcend");

    public static final SlimefunItemId VOID_COLLECTOR = id("void_collector");
    public static final SlimefunItemId TRANSCENDENT_ALTAR = id("transcendent_altar");
    public static final SlimefunItemId HORIZON_GENERATOR = id("horizon_generator");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(TRANSCEND_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(VOID_COLLECTOR, "Void Collector"));
        bridge.registerBoundMachine(items, item(TRANSCENDENT_ALTAR, "Transcendent Altar"));
        bridge.registerBoundMachine(items, item(HORIZON_GENERATOR, "Horizon Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(VOID_COLLECTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.END_FRAGMENT)));
        recipes.register(new SlimefunRecipe(TRANSCENDENT_ALTAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.VOID_ESSENCE)));
        recipes.register(new SlimefunRecipe(HORIZON_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TRANSCENDENT_DUST)));
        recipes.register(new SlimefunRecipe(Materials.STABILITY_ANCHOR, Machines.TRANSCEND_TYPE, List.of(Materials.END_FRAGMENT)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(TranscEndence.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
