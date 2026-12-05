package io.github.imazere.soundmuffler.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** SoundMuffler materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId ACOUSTIC_FOAM = id("acoustic_foam");
    public static final SlimefunItemId MUFFLER_CORE = id("muffler_core");
    public static final SlimefunItemId SOUND_DAMPENER = id("sound_dampener");
    public static final SlimefunItemId QUIET_CLOTH = id("quiet_cloth");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ACOUSTIC_FOAM, "Acoustic Foam"));
        bridge.registerBoundItem(items, item(MUFFLER_CORE, "Muffler Core"));
        bridge.registerBoundItem(items, item(SOUND_DAMPENER, "Sound Dampener"));
        bridge.registerBoundItem(items, item(QUIET_CLOTH, "Quiet Cloth"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ACOUSTIC_FOAM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MUFFLER_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ACOUSTIC_FOAM)));
        recipes.register(new SlimefunRecipe(SOUND_DAMPENER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MUFFLER_CORE)));
        recipes.register(new SlimefunRecipe(QUIET_CLOTH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SOUND_DAMPENER)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SoundMuffler.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
