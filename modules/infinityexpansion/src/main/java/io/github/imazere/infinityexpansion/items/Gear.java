package io.github.imazere.infinityexpansion.items;

import java.util.List;
import java.util.Set;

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
 * Full InfinityExpansion gear catalog (armor, tools, matrix, rune).
 *
 * <p>Combat/enchant behaviour is not wired yet (core gap); items + recipes are registered.
 */
public final class Gear {
    public static final SlimefunItemId ENDER_FLAME = id("ender_flame");
    public static final SlimefunItemId INFINITY_CROWN = id("infinity_crown");
    public static final SlimefunItemId INFINITY_CHESTPLATE = id("infinity_chestplate");
    public static final SlimefunItemId INFINITY_LEGGINGS = id("infinity_leggings");
    public static final SlimefunItemId INFINITY_BOOTS = id("infinity_boots");
    public static final SlimefunItemId INFINITY_MATRIX = id("infinity_matrix");
    public static final SlimefunItemId INFINITY_SHIELD = id("infinity_shield");
    public static final SlimefunItemId INFINITY_BLADE = id("infinity_blade");
    public static final SlimefunItemId INFINITY_PICKAXE = id("infinity_pickaxe");
    public static final SlimefunItemId INFINITY_AXE = id("infinity_axe");
    public static final SlimefunItemId INFINITY_SHOVEL = id("infinity_shovel");
    public static final SlimefunItemId INFINITY_BOW = id("infinity_bow");
    public static final SlimefunItemId VEIN_MINER_RUNE = id("vein_miner_rune");

    public static final Set<SlimefunItemId> GEAR_WITH_BEHAVIORS =
            Set.of(
                    INFINITY_PICKAXE,
                    VEIN_MINER_RUNE,
                    INFINITY_MATRIX,
                    INFINITY_BOW,
                    INFINITY_SHIELD,
                    INFINITY_BLADE,
                    INFINITY_AXE,
                    INFINITY_SHOVEL);

    private Gear() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ENDER_FLAME, "Ender Flame"));
        bridge.registerBoundItem(items, item(INFINITY_CROWN, "Infinity Crown"));
        bridge.registerBoundItem(items, item(INFINITY_CHESTPLATE, "Infinity Chestplate"));
        bridge.registerBoundItem(items, item(INFINITY_LEGGINGS, "Infinity Leggings"));
        bridge.registerBoundItem(items, item(INFINITY_BOOTS, "Infinity Boots"));
        bridge.registerBoundItem(items, item(INFINITY_MATRIX, "Infinity Matrix"));
        bridge.registerBoundItem(items, item(INFINITY_SHIELD, "Cosmic Aegis"));
        bridge.registerBoundItem(items, item(INFINITY_BLADE, "Blade of the Cosmos"));
        bridge.registerBoundItem(items, item(INFINITY_PICKAXE, "World Breaker"));
        bridge.registerBoundItem(items, item(INFINITY_AXE, "Nature's Ruin"));
        bridge.registerBoundItem(items, item(INFINITY_SHOVEL, "Mountain Eater"));
        bridge.registerBoundItem(items, item(INFINITY_BOW, "Sky Piercer"));
        bridge.registerBoundItem(items, item(VEIN_MINER_RUNE, "Vein Miner Rune"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                ENDER_FLAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ENDER_ESSENCE)));
        recipes.register(new SlimefunRecipe(
                INFINITY_MATRIX,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, Materials.INFINITY_CIRCUIT, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                INFINITY_CROWN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, INFINITY_MATRIX, Materials.INFINITY_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_CHESTPLATE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, INFINITY_MATRIX, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_LEGGINGS,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, INFINITY_MATRIX, Materials.MYTHRIL)));
        recipes.register(new SlimefunRecipe(
                INFINITY_BOOTS,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, INFINITY_MATRIX, Materials.ADAMANTITE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        INFINITY_SHIELD,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.centerRow(
                                Materials.INFINITY_INGOT, Materials.VOID_INGOT, INFINITY_MATRIX)));
        recipes.register(new SlimefunRecipe(
                INFINITY_BLADE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, ENDER_FLAME, Materials.INFINITY_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_PICKAXE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, Materials.INFINITY_CORE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_AXE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, Materials.INFINITY_CIRCUIT, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_SHOVEL,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, Materials.MACHINE_CORE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_BOW,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, ENDER_FLAME, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                VEIN_MINER_RUNE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MAGNONIUM, Materials.ENDER_ESSENCE, Materials.MAGNONIUM)));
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
