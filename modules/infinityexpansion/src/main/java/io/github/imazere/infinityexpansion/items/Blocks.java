package io.github.imazere.infinityexpansion.items;

import java.util.List;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.recipe.IeRecipeShapes;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * InfinityExpansion special blocks (strainer base, advanced anvil, infinity workbench).
 *
 * <p>Infinity Workbench 6x6 crafting UI and strainer water multi-block need core API (gap).
 */
public final class Blocks {
    public static final RecipeType INFINITY_FORGE_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "infinity_forge");

    public static final SlimefunItemId STRAINER_BASE = id("strainer_base");
    public static final SlimefunItemId ADVANCED_ANVIL = id("advanced_anvil");
    public static final SlimefunItemId INFINITY_FORGE = id("infinity_forge");

    private Blocks() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(INFINITY_FORGE_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(STRAINER_BASE, "Strainer Base"));
        bridge.registerBoundMachine(items, item(ADVANCED_ANVIL, "Advanced Anvil"));
        bridge.registerBoundMachine(items, item(INFINITY_FORGE, "Infinity Workbench"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        STRAINER_BASE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.centerRow(
                                Materials.MAGSTEEL, Materials.MACHINE_CIRCUIT, Materials.MAGSTEEL)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        ADVANCED_ANVIL,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.centerRow(
                                Materials.MACHINE_PLATE, Materials.ADAMANTITE, Materials.MACHINE_CORE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        INFINITY_FORGE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.shaped3x3(
                                Materials.INFINITY_INGOT,
                                Materials.INFINITY_CIRCUIT,
                                Materials.INFINITY_INGOT,
                                Materials.VOID_INGOT,
                                Materials.INFINITY_CORE,
                                Materials.ADAMANTITE,
                                Materials.INFINITY_INGOT,
                                Materials.INFINITY_CIRCUIT,
                                Materials.INFINITY_INGOT)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(InfinityExpansion.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }

    private static List<SlimefunItemId> nineOf(SlimefunItemId id) {
        return List.of(id, id, id, id, id, id, id, id, id);
    }
}
