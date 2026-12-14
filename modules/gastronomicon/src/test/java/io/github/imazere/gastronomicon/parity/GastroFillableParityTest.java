package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    @Test
    void fillablePartialAndMissingAreZero() {
        GastroParityAnalyzer.ParitySnapshot snapshot = snapshot();
        assertEquals(
                0,
                snapshot.fillableGaps(),
                () -> snapshot.summary() + "\n" + snapshot.sampleFailures(50));
        assertEquals(0, snapshot.partial(), () -> "RecipeMatcher probe failures:\n" + snapshot.sampleFailures(50));
    }

    @Test
    void reportsAuthoritativeCounts() {
        RegisteredCatalog catalog = registerCatalog();
        GastroParityAnalyzer.ParitySnapshot snapshot =
                GastroParityAnalyzer.analyze(catalog.api(), GastroParityAnalyzer.allGastroItems(catalog.api()));
        assertEquals(
                GastroContent.catalogItemCount(catalog.api()),
                snapshot.full() + snapshot.partial() + snapshot.missing());
    }

    private static GastroParityAnalyzer.ParitySnapshot snapshot() {
        RegisteredCatalog catalog = registerCatalog();
        return GastroParityAnalyzer.analyze(catalog.api(), GastroParityAnalyzer.allGastroItems(catalog.api()));
    }

    private static RegisteredCatalog registerCatalog() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);
        return new RegisteredCatalog(api);
    }

    private record RegisteredCatalog(SlimefunApi api) {}
}