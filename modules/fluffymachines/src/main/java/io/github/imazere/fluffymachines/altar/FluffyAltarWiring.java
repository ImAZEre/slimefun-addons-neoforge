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
import io.github.imazere.slimefun.api.recipe.RecipeType;

/**
 * Ancient Altar ritual helpers for FluffyMachines (recipes registered via {@link
 * io.github.imazere.fluffymachines.items.FluffyUpstreamRecipes}).
 */
public final class FluffyAltarWiring {
    private FluffyAltarWiring() {}

    public static void register(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
    }

    /** Upstream-shaped ancient book ritual match for unit tests. */
    public static Optional<io.github.imazere.slimefun.api.recipe.SlimefunRecipe> matchAncientBook(SlimefunApi api) {
        Objects.requireNonNull(api, "api");
        IngredientCatalog catalog = api.catalog();
        SlimefunItemId flask = require(catalog, "filled_flask_of_knowledge");
        SlimefunItemId rune = require(catalog, "ancient_rune_enchantment");
        LogicalItemStack catalyst = LogicalItemStack.ofVanilla("minecraft:book", 1);
        List<LogicalItemStack> pedestals = List.of(
                LogicalItemStack.ofSlimefun(flask, 1),
                LogicalItemStack.ofVanilla("minecraft:book", 1),
                LogicalItemStack.ofSlimefun(flask, 1),
                LogicalItemStack.ofSlimefun(rune, 1),
                LogicalItemStack.ofSlimefun(flask, 1),
                LogicalItemStack.ofVanilla("minecraft:book", 1),
                LogicalItemStack.ofSlimefun(flask, 1),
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