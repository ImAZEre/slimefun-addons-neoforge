package io.github.imazere.soundmuffler.items;

import java.util.List;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** SoundMuffler machines — first playable slice. */
public final class Machines {
    public static final RecipeType MUFFLER_CRAFT_TYPE = new RecipeType(SoundMuffler.MOD_ID, "muffler_craft");

    public static final SlimefunItemId SOUND_MUFFLER = id("sound_muffler");
    public static final SlimefunItemId AREA_MUFFLER = id("area_muffler");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(MUFFLER_CRAFT_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(SOUND_MUFFLER, "Sound Muffler"));
        bridge.registerBoundMachine(items, item(AREA_MUFFLER, "Area Muffler"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SOUND_MUFFLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ACOUSTIC_FOAM)));
        recipes.register(new SlimefunRecipe(AREA_MUFFLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.MUFFLER_CORE)));
        recipes.register(new SlimefunRecipe(Materials.QUIET_CLOTH, Machines.MUFFLER_CRAFT_TYPE, List.of(Materials.ACOUSTIC_FOAM)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SoundMuffler.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
