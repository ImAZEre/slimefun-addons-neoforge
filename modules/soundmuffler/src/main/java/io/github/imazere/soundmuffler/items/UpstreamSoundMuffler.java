package io.github.imazere.soundmuffler.items;

import java.util.List;

import io.github.imazere.soundmuffler.SoundMuffler;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Upstream SoundMuffler SOUND_MUFFLER from
 * https://github.com/J3fftw1/SoundMuffler SoundMufflerMachine.java.
 */
public final class UpstreamSoundMuffler {
    public static final int ITEM_COUNT = 1;

    public static final SlimefunItemId SOUND_MUFFLER = id("sound_muffler_machine");

    private UpstreamSoundMuffler() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        // Distinct path from first-slice sound_muffler id if present; upstream id is SOUND_MUFFLER.
        bridge.registerBoundMachine(items, new SlimefunItem(SOUND_MUFFLER, "Sound Muffler"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId steelPlate = catalogId(catalog, "steel_plate");
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        recipes.register(SlimefunRecipe.ofIngredients(
                SOUND_MUFFLER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        RecipeIngredient.ofVanilla("minecraft:white_wool"),
                        RecipeIngredient.ofSlimefun(steelPlate),
                        RecipeIngredient.ofVanilla("minecraft:white_wool"),
                        RecipeIngredient.ofSlimefun(steelPlate),
                        RecipeIngredient.ofSlimefun(motor),
                        RecipeIngredient.ofSlimefun(steelPlate),
                        RecipeIngredient.ofVanilla("minecraft:white_wool"),
                        RecipeIngredient.ofSlimefun(steelPlate),
                        RecipeIngredient.ofVanilla("minecraft:white_wool"))));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SoundMuffler.MOD_ID, path);
    }
}
