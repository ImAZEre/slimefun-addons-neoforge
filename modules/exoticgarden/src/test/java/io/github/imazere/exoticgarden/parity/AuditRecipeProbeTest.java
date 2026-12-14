package io.github.imazere.exoticgarden.parity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.content.ExoticContent;
import io.github.imazere.exoticgarden.items.UpstreamExoticGarden;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Committed strict probe (P0 ratchet). Baseline at reaudit: FULL=99 PARTIAL=123 shadowed=89
 * obtainable=144/215.
 */
class AuditRecipeProbeTest {
    private static final int BASELINE_SHADOWED = 89;
    private static final int BASELINE_OBTAINABLE = 144;
    private static final int BASELINE_PARTIAL = 123;

    @Test
    void upstreamRecipesImproveMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        ExoticContent.register(
                api,
                new MinecraftItemBridge(
                        ExoticGarden.MOD_ID,
                        DeferredRegister.createItems(ExoticGarden.MOD_ID),
                        DeferredRegister.createBlocks(ExoticGarden.MOD_ID)));

        ExoticRecipeAudit.Snapshot snapshot = ExoticRecipeAudit.analyze(api, coreRecipes);
        assertTrue(
                snapshot.shadowedRecipes() < BASELINE_SHADOWED,
                () -> snapshot.summary() + " shadowed=" + snapshot.shadowedResults());
        assertTrue(
                snapshot.obtainableStacks() > BASELINE_OBTAINABLE,
                () -> snapshot.summary() + " missing stacks sample=" + snapshot.missingIds().stream().limit(12).toList());
        assertTrue(
                snapshot.partial() < BASELINE_PARTIAL,
                () -> snapshot.summary() + " partial sample=" + snapshot.partialIds().stream().limit(12).toList());
        System.out.println(
                "EG_STRICT_PROBE "
                        + snapshot.summary()
                        + " winning="
                        + snapshot.winningRecipes()
                        + " fillableUnits="
                        + (snapshot.full() + snapshot.partial() + snapshot.missing()));
    }
}