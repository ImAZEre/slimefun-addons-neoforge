package io.github.imazere.fluffymachines.altar;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.altar.AncientAltarRitual;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Wires FluffyMachines Ancient Altar recipes onto {@link RecipeType#ANCIENT_ALTAR} and exercises
 * {@link AncientAltarRitual#findRecipe}.
 */
public final class FluffyAltarWiring {
    private FluffyAltarWiring() {}

    public static void register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        IngredientCatalog catalog = api.catalog();
        SlimefunItemId steel = require(catalog, "steel_ingot");
        SlimefunItemId motor = require(catalog, "electric_motor");

        api.recipes()
                .register(
                        SlimefunRecipe.ofIngredients(
                                ToolsAndMisc.ANCIENT_BOOK,
                                RecipeType.ANCIENT_ALTAR,
                                RecipeIngredient.ofSlimefun(steel),
                                RecipeIngredient.ofSlimefun(motor),
                                RecipeIngredient.ofVanilla("minecraft:book")));
        // Sample RecipeType pulls for AUTO_MAGIC_WORKBENCH / AUTO_ARMOR_FORGE.
        api.recipes()
                .register(
                        SlimefunRecipe.ofIngredients(
                                ToolsAndMisc.FIREPROOF_RUNE,
                                RecipeType.MAGIC_WORKBENCH,
                                RecipeIngredient.ofSlimefun(steel),
                                RecipeIngredient.ofVanilla("minecraft:blaze_powder")));
        api.recipes()
                .register(
                        SlimefunRecipe.ofIngredients(
                                ToolsAndMisc.HELICOPTER_HAT,
                                RecipeType.ARMOR_FORGE,
                                RecipeIngredient.ofSlimefun(steel),
                                RecipeIngredient.ofSlimefun(motor),
                                RecipeIngredient.ofVanilla("minecraft:leather_helmet")));
    }

    /** Demo ritual match used by unit tests / multiblock callers. */
    public static Optional<SlimefunRecipe> matchAncientBook(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        IngredientCatalog catalog = api.catalog();
        LogicalItemStack catalyst = LogicalItemStack.ofSlimefun(require(catalog, "steel_ingot"), 1);
        List<LogicalItemStack> pedestals = List.of(
                LogicalItemStack.ofSlimefun(require(catalog, "electric_motor"), 1),
                LogicalItemStack.ofVanilla("minecraft:book", 1));
        return AncientAltarRitual.findRecipe(api.recipes(), catalyst, pedestals);
    }

    private static SlimefunItemId require(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}
