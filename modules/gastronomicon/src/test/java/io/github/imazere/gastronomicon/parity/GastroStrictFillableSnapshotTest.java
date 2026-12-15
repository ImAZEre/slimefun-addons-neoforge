package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Records strict fillable counts for independent confirm tooling (NOT a CLEAN gate).
 */
class GastroStrictFillableSnapshotTest {
    @Test
    void printsStrictFillableSnapshotOnTip() {
        SlimefunApi api = api();
        GastroParityAnalyzer.ParitySnapshot strict = GastroParityAnalyzer.analyzeStrictFillable(api);
        GastroParityAnalyzer.ParitySnapshot harness =
                GastroParityAnalyzer.analyze(api, GastroParityAnalyzer.upstreamFillablePortIds(api));
        GastroParityAnalyzer.ParitySnapshot mechanics = GastroParityAnalyzer.analyzeStrictMechanicsFillable(api);
        System.out.println("STRICT_FILLABLE " + strict.summary());
        System.out.println("STRICT_MECHANICS_FILLABLE " + mechanics.summary());
        System.out.println("HARNESS_FILLABLE " + harness.summary());
        assertTrue(strict.fillableGaps() > 0, () -> "NOT CLEAN: " + strict.summary());
        assertTrue(mechanics.fillableGaps() > 0, () -> "NOT CLEAN mechanics: " + mechanics.summary());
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