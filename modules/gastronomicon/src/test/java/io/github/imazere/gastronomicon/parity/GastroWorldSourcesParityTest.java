package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.world.GastroObtainability;
import io.github.imazere.gastronomicon.world.GastroWildHarvestCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Wild harvest tables and planting expansion for NULL crop/world sources. */
class GastroWorldSourcesParityTest {
    @Test
    void wildHarvestCatalogMatchesUpstreamTables() {
        Set<SlimefunItemId> drops = GastroWildHarvestCatalog.allWorldDropIds();
        assertTrue(drops.size() >= 45);
        assertTrue(drops.contains(Crops.BARLEY_SEEDS));
        assertTrue(drops.contains(Crops.FIDDLEHEADS));
        assertTrue(drops.contains(Crops.RAW_SQUID));
        assertTrue(drops.contains(Crops.GUARDIAN_FIN));
        assertTrue(drops.contains(RemainingDishes.RICE));
    }

    @Test
    void survivalReachabilitySeedsIncludeWildDrops() {
        Set<SlimefunItemId> reach = GastroSurvivalSources.forReachability();
        assertTrue(reach.containsAll(GastroWildHarvestCatalog.allWorldDropIds()));
    }

    @Test
    void plantHarvestExpansionUnlocksCropsFromSeeds() {
        Set<SlimefunItemId> expanded =
                GastroObtainability.expandPlantHarvest(GastroWildHarvestCatalog.allWorldDropIds());
        assertTrue(expanded.contains(Crops.BARLEY));
        assertTrue(expanded.contains(Crops.BARLEY_SEEDS));
        assertTrue(expanded.contains(Crops.AVOCADO));
        assertTrue(expanded.contains(Crops.VANILLA_BEANS));
    }
}