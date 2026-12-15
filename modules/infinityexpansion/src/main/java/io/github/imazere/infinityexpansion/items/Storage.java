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
 * Full InfinityExpansion storage catalog.
 *
 * <p>Inventory network / NBT persistence for units needs core storage API (gap).
 */
public final class Storage {
    public static final SlimefunItemId STORAGE_FORGE = id("storage_forge");
    public static final SlimefunItemId BASIC_STORAGE = id("basic_storage");
    public static final SlimefunItemId ADVANCED_STORAGE = id("advanced_storage");
    public static final SlimefunItemId REINFORCED_STORAGE = id("reinforced_storage");
    public static final SlimefunItemId VOID_STORAGE = id("void_storage");
    public static final SlimefunItemId INFINITY_STORAGE = id("infinity_storage");

    private Storage() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(STORAGE_FORGE, "Storage Forge"));
        bridge.registerBoundMachine(items, item(BASIC_STORAGE, "Basic Storage Unit"));
        bridge.registerBoundMachine(items, item(ADVANCED_STORAGE, "Advanced Storage Unit"));
        bridge.registerBoundMachine(items, item(REINFORCED_STORAGE, "Reinforced Storage Unit"));
        bridge.registerBoundMachine(items, item(VOID_STORAGE, "Void Storage Unit"));
        bridge.registerBoundMachine(items, item(INFINITY_STORAGE, "Infinity Storage Unit"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        STORAGE_FORGE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.centerRow(
                                Materials.MACHINE_PLATE, Materials.MACHINE_CORE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                BASIC_STORAGE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MAGSTEEL, Materials.MACHINE_CIRCUIT, Materials.MAGSTEEL)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_STORAGE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MAGSTEEL_PLATE, BASIC_STORAGE, Materials.TITANIUM)));
        recipes.register(new SlimefunRecipe(
                REINFORCED_STORAGE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, ADVANCED_STORAGE, Materials.MYTHRIL)));
        recipes.register(new SlimefunRecipe(
                VOID_STORAGE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VOID_INGOT, REINFORCED_STORAGE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_STORAGE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, VOID_STORAGE, Materials.INFINITY_CORE)));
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
