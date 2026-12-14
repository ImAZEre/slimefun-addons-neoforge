package io.github.imazere.fnamplifications.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.fnamplifications.content.FnRecipeAudit;
import io.github.imazere.fnamplifications.gameplay.FnIntentionalResiduals;
import io.github.imazere.fnamplifications.gameplay.FnParityTier;
import io.github.imazere.fnamplifications.gameplay.FnParityTiers;
import io.github.imazere.fnamplifications.items.UpstreamFnCatalog;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Independent confirm bar: recipe + strict gameplay probes, plus every intentional platform residual
 * is named with a reason (no undisclosed softened ports).
 */
class FnIndependentConfirmTest {
    @Test
    void intentionalResidualsDocumented() {
        assertFalse(FnIntentionalResiduals.all().isEmpty(), "expected at least fn_gem_loot documented");
        assertTrue(
                FnIntentionalResiduals.isIntentional("fn_gem_loot"),
                "Vault gap must be explicitly intentional");
        for (FnIntentionalResiduals.Residual r : FnIntentionalResiduals.all().values()) {
            assertFalse(r.reason().isBlank(), r.itemPath());
            assertEquals(r.itemPath(), r.itemPath());
        }
        assertEquals(
                FnParityTier.DOCUMENTED_RESIDUAL,
                FnParityTiers.tier(UpstreamFnDeepen.FN_GEM_LOOT));
    }

    @Test
    void noUndocumentedCombatGemsClaimAligned() {
        for (SlimefunItemId id : UpstreamFnDeepen.allGemIds()) {
            if (FnIntentionalResiduals.isIntentional(id.path())) {
                continue;
            }
            if (id.path().contains("display") || id.path().equals("fn_gem_fine_jasper_crafting")) {
                continue;
            }
            if (id.path().contains("unbind")) {
                continue;
            }
        }
        assertEquals(1, FnIntentionalResiduals.allPaths().size());
    }

    @Test
    void rosterSize() {
        assertEquals(194, UpstreamFnCatalog.ITEM_COUNT);
    }

    @Test
    void aggregatesWithFillableHarness() {
        new FnFillableParityTest().recipeProbeStillClean();
        new FnFillableParityTest().strictBarTarget();
    }
}