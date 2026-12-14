package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.food.GastroFoodEdibles;
import io.github.imazere.gastronomicon.food.GastroUpstreamFoodStats;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Consolidated MT-225 harness gates (ItemSetup + fillable + food stats). Gastronomicon stays NOT CLEAN
 * until the full per-id matrix and upstream planting/workstation gameplay match.
 */
class GastroParityGatesTest {
    @Test
    void itemSetupStationAndCraftRostersAreClean() {
        SlimefunApi api = registered();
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
        assertEquals(
                0,
                GastroItemSetupFidelity.auditDoughCraftRoster(api.recipes()).mismatches().size());
    }

    @Test
    void fillableParitySnapshotHasNoGaps() {
        SlimefunApi api = registered();
        GastroParityAnalyzer.ParitySnapshot snapshot =
                GastroParityAnalyzer.analyze(api, GastroParityAnalyzer.allGastroItems(api));
        assertEquals(0, snapshot.fillableGaps(), snapshot::summary);
        assertEquals(0, snapshot.partial(), () -> snapshot.sampleFailures(20));
    }

    @Test
    void gastroFoodEdiblesHaveUpstreamStats() {
        for (var id : GastroFoodEdibles.IDS) {
            assertTrue(
                    GastroUpstreamFoodStats.get(id).isPresent(),
                    () -> "missing upstream stats for " + id);
        }
    }

    private static SlimefunApi registered() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);
        return api;
    }
}