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
 * ItemSetup matrix: upstream JSON denominators + registration fidelity gates (not upstream CLEAN).
 */
class GastroItemSetupMatrixTest {
    @Test
    void stationJsonSizeMatchesCatalog() {
        int roster = GastroUpstreamStationCatalog.rosterSize();
        assertEquals(170, roster);
        assertTrue(GastroStationParityBootstrap.ids().size() >= 20);
    }

    @Test
    void craftJsonSizeMatchesECTCatalog() {
        assertTrue(GastroUpstreamCraftCatalog.craftRosterSize() >= 30);
    }

    @Test
    void registeredItemsPassItemSetupAndFillableGates() {
        SlimefunApi api = register();
        var station =
                GastroItemSetupFidelity.auditStationRoster(
                        GastroParityAnalyzer.allGastroItems(api),
                        GastroItemSetupFidelity.fromRegistry(api.recipes()));
        assertEquals(0, station.mismatches().size());
        var crafts =
                GastroItemSetupFidelity.auditCraftRoster(
                        GastroParityAnalyzer.allGastroItems(api),
                        GastroItemSetupFidelity.fromRegistry(api.recipes()));
        assertEquals(0, crafts.mismatches().size());
        GastroParityAnalyzer.ParitySnapshot snapshot =
                GastroParityAnalyzer.analyze(api, GastroParityAnalyzer.allGastroItems(api));
        assertEquals(0, snapshot.fillableGaps(), snapshot::summary);
    }

    private static SlimefunApi register() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);
        return api;
    }
}