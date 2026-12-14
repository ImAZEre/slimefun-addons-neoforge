package io.github.imazere.advancedtech.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: upstream AdvancedTech recipes must win {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry#findCrafting}
 * on their registered 9-slot grids (with {@link RecipeIngredient#EMPTY_SLOT}) and all nine craftable ids must be survival-obtainable.
 */
class AuditRecipeProbeTest {
    @Test
    void upstreamRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        AdvancedTechContent.register(
                api,
                new MinecraftItemBridge(
                        AdvancedTech.MOD_ID,
                        DeferredRegister.createItems(AdvancedTech.MOD_ID),
                        DeferredRegister.createBlocks(AdvancedTech.MOD_ID)));

        AdvancedTechRecipeAudit.Result result = AdvancedTechRecipeAudit.analyze(api, coreRecipes);
        System.out.printf(
                "AUDIT shadowed=%d shapedMismatch=%d winning=%d obtainable=%d/%d%n",
                result.shadowedRecipes(),
                result.shapedMismatch(),
                result.winningRecipes(),
                result.upstreamObtainable(),
                result.upstreamRoster());

        assertEquals(
                0,
                result.shadowedRecipes(),
                () -> "shadowed=" + result.shadowedResults() + " unobtainable=" + result.unobtainableUpstream());
        assertEquals(0, result.shapedMismatch());
        assertEquals(
                result.upstreamRoster(),
                result.upstreamObtainable(),
                () -> "unobtainable upstream ids: " + result.unobtainableUpstream());
        assertTrue(result.winningRecipes() >= result.upstreamRoster());
    }

    @Test
    void boostedCarbonadoWrongLayoutDoesNotCraft() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        AdvancedTechContent.register(
                api,
                new MinecraftItemBridge(
                        AdvancedTech.MOD_ID,
                        DeferredRegister.createItems(AdvancedTech.MOD_ID),
                        DeferredRegister.createBlocks(AdvancedTech.MOD_ID)));

        IngredientCatalog catalog = api.catalog();
        SlimefunItemId carbonado = catalog.get(SlimefunItemId.parse("slimefun:carbonado"))
                .orElseThrow()
                .id();
        LogicalItemStack stack = RecipeIngredient.ofSlimefun(carbonado).required();
        List<LogicalItemStack> wrong = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            wrong.add(stack);
        }
        Optional<SlimefunRecipe> hit =
                api.recipes().findCrafting(RecipeType.ENHANCED_CRAFTING_TABLE, wrong);
        assertFalse(hit.map(r -> r.result().equals(UpstreamBaseItems.BOOSTED_CARBONADO)).orElse(false));
    }
}