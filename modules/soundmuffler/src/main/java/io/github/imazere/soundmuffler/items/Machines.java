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

/** SoundMuffler machines — fillable {@code sound_muffler} + PORT_ONLY slice extras. */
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
        recipes.register(new SlimefunRecipe(AREA_MUFFLER, RecipeType.NULL, List.of(Materials.MUFFLER_CORE)));
        recipes.register(new SlimefunRecipe(Materials.QUIET_CLOTH, Machines.MUFFLER_CRAFT_TYPE, List.of(Materials.ACOUSTIC_FOAM)));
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

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}