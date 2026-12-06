package io.github.imazere.fastmachines.items;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** FastMachines materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId SPEED_CIRCUIT = id("speed_circuit");
    public static final SlimefunItemId OVERCLOCK_CHIP = id("overclock_chip");
    public static final SlimefunItemId MACHINE_FRAME_FAST = id("machine_frame_fast");
    public static final SlimefunItemId FLUX_CAPACITOR_SHARD = id("flux_capacitor_shard");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(SPEED_CIRCUIT, "Speed Circuit"));
        bridge.registerBoundItem(items, item(OVERCLOCK_CHIP, "Overclock Chip"));
        bridge.registerBoundItem(items, item(MACHINE_FRAME_FAST, "Fast Machine Frame"));
        bridge.registerBoundItem(items, item(FLUX_CAPACITOR_SHARD, "Flux Capacitor Shard"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId smallCap = catalogId(catalog, "small_capacitor");
        SlimefunItemId steel = catalogId(catalog, "steel_ingot");
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        SPEED_CIRCUIT,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(motor),
                        RecipeIngredient.ofSlimefun(smallCap)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        OVERCLOCK_CHIP,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(SPEED_CIRCUIT),
                        RecipeIngredient.ofSlimefun(catalogId(catalog, "medium_capacitor"))));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        MACHINE_FRAME_FAST,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(OVERCLOCK_CHIP),
                        RecipeIngredient.ofSlimefun(steel)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        FLUX_CAPACITOR_SHARD,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(MACHINE_FRAME_FAST),
                        RecipeIngredient.ofSlimefun(catalogId(catalog, "large_capacitor"))));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FastMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
