package io.github.imazere.galactifun.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.content.GalactifunContent;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GalFillableParityTest {
    @Test
    void fillablePartialAndMissingAreZero() {
        GalParityAnalyzer.ParitySnapshot snapshot = snapshot();
        assertEquals(
                0,
                snapshot.fillableGaps(),
                () -> snapshot.summary() + "\n" + snapshot.sampleFailures(60));
    }


    private static GalParityAnalyzer.ParitySnapshot snapshot() {
        SlimefunApi api = SlimefunApi.createDefault();
        MinecraftItemBridge bridge =
                new MinecraftItemBridge(
                        Galactifun.MOD_ID,
                        DeferredRegister.createItems(Galactifun.MOD_ID),
                        DeferredRegister.createBlocks(Galactifun.MOD_ID));
        GalactifunContent.register(api, bridge);
        return GalParityAnalyzer.analyze(api, GalParityAnalyzer.registeredUpstreamRoster(api));
    }
}