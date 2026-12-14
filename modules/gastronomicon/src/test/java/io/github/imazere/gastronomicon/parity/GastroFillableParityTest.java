package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Strict bar gate: every registered {@code gastronomicon:} id must be survival-obtainable (world drops +
 * recipe BFS) and every crafted recipe must match {@link io.github.imazere.slimefun.api.recipe.RecipeMatcher}.
 */
class GastroFillableParityTest {
    /**
     * Ratchet (was 163 after P0; 114 after cook/loot/plant harvest obtainability): lower toward 0 as P1/P2 land.
     * replace {@link #fillableGapsDoNotExceedRatchet()} with a hard {@code assertEquals(0, gaps)} gate.
     */
    private static final int MAX_FILLABLE_GAPS = 114;

    @Test
    void fillableGapsDoNotExceedRatchet() {
        GastroParityAnalyzer.ParitySnapshot snapshot = snapshot();
        assertTrue(
                snapshot.fillableGaps() <= MAX_FILLABLE_GAPS,
                () -> snapshot.summary() + "\n" + snapshot.sampleFailures(40));
        assertEquals(0, snapshot.partial(), () -> "RecipeMatcher probe failures:\n" + snapshot.sampleFailures(40));
    }

    @Test
    void reportsAuthoritativeCounts() {
        GastroParityAnalyzer.ParitySnapshot snapshot = snapshot();
        assertTrue(snapshot.full() + snapshot.partial() + snapshot.missing() >= GastroContent.CATALOG_ITEM_COUNT);
    }

    private static GastroParityAnalyzer.ParitySnapshot snapshot() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);
        return GastroParityAnalyzer.analyze(api, GastroParityAnalyzer.allGastroItems(api));
    }
}