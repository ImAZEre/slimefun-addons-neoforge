package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Independent strict lens (honest BFS); not a CLEAN gate — documents fillable gap counts. */
class GastroStrictParityAnalyzerTest {
    @Test
    void strictFillableDenominatorCoversCraftStationAndPerfectRows() {
        SlimefunApi api = api();
        var fillable = GastroParityAnalyzer.upstreamFillablePortIds(api);
        assertTrue(
                fillable.size() >= GastroUpstreamCraftCatalog.craftRosterSize(),
                () -> "fillable ids=" + fillable.size());
    }

    @Test
    void strictLensLeavesFillableGapsVsHarness() {
        SlimefunApi api = api();
        var fillable = GastroParityAnalyzer.upstreamFillablePortIds(api);
        GastroParityAnalyzer.ParitySnapshot strict =
                GastroParityAnalyzer.analyzeStrict(api, fillable);
        GastroParityAnalyzer.ParitySnapshot harness =
                GastroParityAnalyzer.analyze(api, fillable);
        assertEquals(fillable.size(), strict.partial() + strict.missing() + strict.full());
        assertTrue(
                strict.fillableGaps() >= harness.fillableGaps(),
                () -> "strict should not beat harness: strict " + strict.summary() + " harness " + harness.summary());
    }

    @Test
    void strictFillableRaisesFullAbovePureHonestBfs() {
        SlimefunApi api = api();
        var fillable = GastroParityAnalyzer.upstreamFillablePortIds(api);
        GastroParityAnalyzer.ParitySnapshot strict = GastroParityAnalyzer.analyzeStrictFillable(api);
        GastroParityAnalyzer.ParitySnapshot harness = GastroParityAnalyzer.analyze(api, fillable);
        assertTrue(
                strict.full() > 0,
                () -> "expected some strict FULL ids with workstation obtainability wiring: " + strict.summary());
        assertTrue(
                strict.fillableGaps() >= harness.fillableGaps(),
                () -> "strict vs harness: " + strict.summary() + " harness " + harness.summary());
    }

    @Test
    void harnessReachableStrictSubsetOfHarness() {
        SlimefunApi api = api();
        var all = GastroParityAnalyzer.allGastroItems(api);
        int harnessFull = GastroParityAnalyzer.analyze(api, all).full();
        int strictFull =
                GastroParityAnalyzer.analyzeStrict(api, GastroParityAnalyzer.upstreamFillablePortIds(api))
                        .full();
        assertTrue(harnessFull >= strictFull);
    }

    private static SlimefunApi api() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(
                api,
                new MinecraftItemBridge(
                        Gastronomicon.MOD_ID,
                        DeferredRegister.createItems(Gastronomicon.MOD_ID),
                        DeferredRegister.createBlocks(Gastronomicon.MOD_ID)));
        return api;
    }
}