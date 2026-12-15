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
 * Full InfinityExpansion quarry tiers + oscillators.
 *
 * <p>Upstream {@code Oscillator.create} builds ids as {@code QUARRY_OSCILLATOR_} + {@code
 * Material.name()} (e.g. {@code QUARRY_OSCILLATOR_DIAMOND}). The five concrete oscillators below
 * match those ids. Inventory feature {@code QUARRY_OSCILLATOR_} (string-concat prefix only) is an
 * extractor artifact — intentional skip, not a missing catalog item.
 */
public final class Quarries {
    public static final SlimefunItemId BASIC_QUARRY = id("basic_quarry");
    public static final SlimefunItemId ADVANCED_QUARRY = id("advanced_quarry");
    public static final SlimefunItemId VOID_QUARRY = id("void_quarry");
    public static final SlimefunItemId INFINITY_QUARRY = id("infinity_quarry");
    /** Upstream {@code QUARRY_OSCILLATOR_DIAMOND}. */
    public static final SlimefunItemId DIAMOND_OSCILLATOR = id("quarry_oscillator_diamond");
    /** Upstream {@code QUARRY_OSCILLATOR_REDSTONE}. */
    public static final SlimefunItemId REDSTONE_OSCILLATOR = id("quarry_oscillator_redstone");
    /** Upstream {@code QUARRY_OSCILLATOR_LAPIS}. */
    public static final SlimefunItemId LAPIS_OSCILLATOR = id("quarry_oscillator_lapis");
    /** Upstream {@code QUARRY_OSCILLATOR_QUARTZ}. */
    public static final SlimefunItemId QUARTZ_OSCILLATOR = id("quarry_oscillator_quartz");
    /** Upstream {@code QUARRY_OSCILLATOR_EMERALD}. */
    public static final SlimefunItemId EMERALD_OSCILLATOR = id("quarry_oscillator_emerald");

    private Quarries() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(BASIC_QUARRY, "Basic Quarry"));
        bridge.registerBoundMachine(items, item(ADVANCED_QUARRY, "Advanced Quarry"));
        bridge.registerBoundMachine(items, item(VOID_QUARRY, "Void Quarry"));
        bridge.registerBoundMachine(items, item(INFINITY_QUARRY, "Infinity Quarry"));
        bridge.registerBoundItem(items, item(DIAMOND_OSCILLATOR, "Diamond Oscillator"));
        bridge.registerBoundItem(items, item(REDSTONE_OSCILLATOR, "Redstone Oscillator"));
        bridge.registerBoundItem(items, item(LAPIS_OSCILLATOR, "Lapis Oscillator"));
        bridge.registerBoundItem(items, item(QUARTZ_OSCILLATOR, "Quartz Oscillator"));
        bridge.registerBoundItem(items, item(EMERALD_OSCILLATOR, "Emerald Oscillator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        BASIC_QUARRY,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.shaped3x3(
                                Materials.MACHINE_PLATE,
                                Materials.MACHINE_CIRCUIT,
                                Materials.MACHINE_PLATE,
                                Materials.MACHINE_CIRCUIT,
                                Materials.COBBLE_3,
                                Materials.MACHINE_CIRCUIT,
                                Materials.MAGSTEEL_PLATE,
                                Materials.TITANIUM,
                                Materials.MAGSTEEL_PLATE)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_QUARRY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MYTHRIL, BASIC_QUARRY, Materials.MYTHRIL)));
        recipes.register(new SlimefunRecipe(
                VOID_QUARRY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VOID_INGOT, ADVANCED_QUARRY, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_QUARRY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, VOID_QUARRY, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                DIAMOND_OSCILLATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, Materials.DIAMOND_SINGULARITY, Materials.MACHINE_PLATE)));
        recipes.register(new SlimefunRecipe(
                REDSTONE_OSCILLATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, Materials.REDSTONE_SINGULARITY, Materials.MACHINE_PLATE)));
        recipes.register(new SlimefunRecipe(
                LAPIS_OSCILLATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, Materials.LAPIS_SINGULARITY, Materials.MACHINE_PLATE)));
        recipes.register(new SlimefunRecipe(
                QUARTZ_OSCILLATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, Materials.QUARTZ_SINGULARITY, Materials.MACHINE_PLATE)));
        recipes.register(new SlimefunRecipe(
                EMERALD_OSCILLATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, Materials.EMERALD_SINGULARITY, Materials.MACHINE_PLATE)));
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
