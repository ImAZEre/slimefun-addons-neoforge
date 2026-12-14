package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Upstream ItemSetup ECT craft roster must match port station + ingredient multisets. */
class GastroItemSetupParityTest {
    @Test
    void upstreamStationRosterMatchesItemSetup() {
        SlimefunApi api = registerCatalog();
        GastroItemSetupFidelity.AuditResult audit = GastroItemSetupFidelity.auditStationRoster(
                GastroParityAnalyzer.allGastroItems(api), GastroItemSetupFidelity.fromRegistry(api.recipes()));
        assertEquals(
                0,
                audit.mismatches().size(),
                () -> "ItemSetup station mismatches (" + audit.mismatches().size() + "): " + audit.mismatches());
        assertEquals(170, GastroUpstreamStationCatalog.rosterSize());
        assertEquals(
                170,
                io.github.imazere.gastronomicon.items.GastroUpstreamStationRecipes.UPSTREAM_STATION_RECIPE_COUNT);
    }

    @Test
    void upstreamDoughCraftsMatchItemSetup() {
        SlimefunApi api = registerCatalog();
        GastroItemSetupFidelity.DoughAuditResult audit = GastroItemSetupFidelity.auditDoughCraftRoster(api.recipes());
        assertEquals(4, audit.matches(), () -> "missing dough crafts: " + audit.mismatches());
        assertEquals(0, audit.mismatches().size());
        assertTrue(
                api.recipes()
                                .byResult(io.github.imazere.gastronomicon.items.Materials.DOUGH)
                                .size()
                        >= 4);
    }

    @Test
    void upstreamCraftRosterMatchesItemSetup() {
        SlimefunApi api = registerCatalog();
        GastroItemSetupFidelity.AuditResult audit = GastroItemSetupFidelity.auditCraftRoster(
                GastroParityAnalyzer.allGastroItems(api), GastroItemSetupFidelity.fromRegistry(api.recipes()));
        assertEquals(
                0,
                audit.mismatches().size(),
                () -> "ItemSetup craft mismatches (" + audit.mismatches().size() + "): " + audit.mismatches());
        assertTrue(audit.matches() >= GastroUpstreamCraftCatalog.craftRosterSize() - 5);
    }

    @Test
    void fillableHarnessStillZeroWithItemSetupGate() {
        SlimefunApi api = registerCatalog();
        GastroParityAnalyzer.ParitySnapshot snapshot =
                GastroParityAnalyzer.analyze(api, GastroParityAnalyzer.allGastroItems(api));
        assertEquals(
                0,
                snapshot.fillableGaps(),
                () -> snapshot.summary() + "\n" + snapshot.sampleFailures(40));
    }

    private static SlimefunApi registerCatalog() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);
        return api;
    }
}