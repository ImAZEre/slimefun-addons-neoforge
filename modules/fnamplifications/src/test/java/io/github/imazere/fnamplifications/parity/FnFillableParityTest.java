package io.github.imazere.fnamplifications.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.content.FNAmplificationsContent;
import io.github.imazere.fnamplifications.content.FnRecipeAudit;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Strict bar: fillable PARTIAL + MISSING must reach 0 for the 194-upstream roster (excludes 8 port-only).
 */
class FnFillableParityTest {
    /** Ratchet locked at 0 — strict bar enabled via {@link #strictBarTarget()}. */
    private static final int MAX_FILLABLE_GAPS = 0;

    @Test
    void recipeProbeStillClean() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        register(api);
        var recipes = FnRecipeAudit.analyze(api, core);
        assertEquals(0, recipes.shadowedRecipes());
        assertEquals(recipes.upstreamRoster(), recipes.upstreamObtainable());
    }

    @Test
    void fillableGapsRatchet() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        var behaviors = register(api);
        FnFillableParityAnalyzer.Snapshot snapshot = FnFillableParityAnalyzer.analyze(api, behaviors, core);
        assertTrue(
                snapshot.fillableGaps() <= MAX_FILLABLE_GAPS,
                () -> snapshot.summary() + "\n" + snapshot.sampleFailures(35));
    }

    @Test
    void strictBarTarget() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        var behaviors = register(api);
        FnFillableParityAnalyzer.Snapshot snapshot = FnFillableParityAnalyzer.analyze(api, behaviors, core);
        assertEquals(
                FnFillableParityAnalyzer.upstreamFillableCount(),
                snapshot.full(),
                () -> snapshot.summary() + "\n" + snapshot.sampleFailures(50));
    }

    private static MachineBehaviors register(SlimefunApi api) {
        return FNAmplificationsContent.register(
                api,
                new MinecraftItemBridge(
                        FNAmplifications.MOD_ID,
                        DeferredRegister.createItems(FNAmplifications.MOD_ID),
                        DeferredRegister.createBlocks(FNAmplifications.MOD_ID)));
    }
}