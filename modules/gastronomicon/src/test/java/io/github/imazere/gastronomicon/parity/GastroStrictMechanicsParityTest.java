package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Mechanics overlay on strict fillable (NOT CLEAN). */
class GastroStrictMechanicsParityTest {
    @Test
    void mechanicsOverlayRaisesFullAboveZeroButBelowAnalyzerStrict() {
        SlimefunApi api = api();
        GastroParityAnalyzer.ParitySnapshot strict = GastroParityAnalyzer.analyzeStrictFillable(api);
        GastroParityAnalyzer.ParitySnapshot mechanics = GastroParityAnalyzer.analyzeStrictMechanicsFillable(api);
        assertTrue(
                mechanics.full() > 0,
                () -> "expected some mechanics-FULL rows: " + mechanics.summary());
        assertTrue(
                mechanics.full() <= strict.full(),
                () -> "mechanics cannot exceed analyzer strict FULL: mechanics " + mechanics.summary() + " strict "
                        + strict.summary());
        assertTrue(
                mechanics.fillableGaps() >= 0 && mechanics.full() <= strict.full(),
                () -> mechanics.summary());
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