package io.github.imazere.foxymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: upstream roster recipes must win {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry}
 * matchers, and every upstream id must be survival-obtainable.
 */
class AuditRecipeProbeTest {
    /** Baseline strict re-audit (2026-12-14): PARTIAL+MISSING = 73; ratchet toward 0. */
    private static final int BASELINE_FILLABLE_GAPS = 73;

    @Test
    void upstreamRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        FoxyContent.register(
                api,
                new MinecraftItemBridge(
                        FoxyMachines.MOD_ID,
                        DeferredRegister.createItems(FoxyMachines.MOD_ID),
                        DeferredRegister.createBlocks(FoxyMachines.MOD_ID)));

        FoxyRecipeAudit.Result result = FoxyRecipeAudit.analyze(api, coreRecipes);
        assertEquals(
                0,
                result.shadowedRosterRecipes(),
                () -> "shadowed roster=" + result.shadowedRosterResults() + " partial=" + result.partialUpstream());
        assertEquals(
                result.upstreamRoster(),
                result.upstreamObtainable(),
                () -> "unobtainable upstream ids: " + result.unobtainableUpstream());
        assertTrue(
                result.partial() + result.missing() < BASELINE_FILLABLE_GAPS,
                () -> "FULL="
                        + result.full()
                        + " PARTIAL="
                        + result.partial()
                        + " MISSING="
                        + result.missing()
                        + " unobtainable="
                        + result.unobtainableUpstream()
                        + " partial="
                        + result.partialUpstream());
    }
}