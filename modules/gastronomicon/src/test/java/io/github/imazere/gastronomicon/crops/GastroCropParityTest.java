package io.github.imazere.gastronomicon.crops;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Probe: planting kinds, harvest tables, and place-and-harvest dupe closed. */
class GastroCropParityTest {
    @AfterEach
    void reset() {
        CropGrowthTracker.resetForTests();
    }

    @Test
    void unknownPositionsAreImmature() {
        MachineLocation loc = MachineLocation.of("overworld", 0, 64, 0);
        assertFalse(CropGrowthTracker.isMature(loc));
    }

    @Test
    void simpleSeedsPlantThemselves() {
        assertEquals(
                RemainingDishes.RICE,
                GastroCropCatalog.spec(RemainingDishes.RICE).orElseThrow().plantBlock());
        assertEquals(
                Crops.CUMIN_SEEDS,
                GastroCropCatalog.spec(Crops.CUMIN_SEEDS).orElseThrow().plantBlock());
        assertEquals(
                Crops.SESAME_SEEDS,
                GastroCropCatalog.spec(Crops.SESAME_SEEDS).orElseThrow().plantBlock());
        assertEquals(
                Crops.QUINOA, GastroCropCatalog.spec(Crops.QUINOA).orElseThrow().plantBlock());
        assertTrue(GastroCropCatalog.isPlantable(Crops.CELERY));
    }

    @Test
    void saplingStagesFruitOnlyWhenTwoThirdsMature() {
        var lychee = GastroCropCatalog.spec(Crops.LYCHEE_SAPLING).orElseThrow();
        assertEquals(Crops.LYCHEE_SAPLING, GastroCropGrowthStages.blockFor(lychee, 5));
        assertEquals(Crops.LYCHEE, GastroCropGrowthStages.blockFor(lychee, CropGrowthTracker.MATURE));
    }

    @Test
    void fruitingStagesUseStemThenFruit() {
        var squash = GastroCropCatalog.spec(Crops.SQUASH_SEEDS).orElseThrow();
        assertEquals(Crops.SQUASH_SEEDS, GastroCropGrowthStages.blockFor(squash, 10));
        assertEquals(Crops.SQUASH_STEM, GastroCropGrowthStages.blockFor(squash, CropGrowthTracker.MATURE / 2 + 1));
        assertEquals(Crops.SQUASH, GastroCropGrowthStages.blockFor(squash, CropGrowthTracker.MATURE));
    }

    @Test
    void cropSeedsPlaceCropBlocksAndFruitingSeedsPlaceStems() {
        assertEquals(
                Crops.BARLEY, GastroCropCatalog.spec(Crops.BARLEY_SEEDS).orElseThrow().plantBlock());
        assertEquals(
                Crops.SQUASH_SEEDS,
                GastroCropCatalog.spec(Crops.SQUASH_SEEDS).orElseThrow().plantBlock());
        assertEquals(
                Crops.LYCHEE_SAPLING,
                GastroCropCatalog.spec(Crops.LYCHEE_SAPLING).orElseThrow().plantBlock());
        assertTrue(GastroCropCatalog.isCropProductOnly(Crops.BARLEY));
        assertFalse(GastroCropCatalog.isCropProductOnly(Crops.QUINOA));
    }

    @Test
    void harvestTablesMatchSeedKinds() {
        var barley = GastroCropHarvestDrops.harvestDrops(Crops.BARLEY_SEEDS, Crops.BARLEY, 1, true);
        assertEquals(2, barley.size());
        assertTrue(barley.stream().anyMatch(d -> d.id().equals(Crops.BARLEY_SEEDS)));
        assertTrue(barley.stream().anyMatch(d -> d.id().equals(Crops.BARLEY)));

        var rice = GastroCropHarvestDrops.harvestDrops(RemainingDishes.RICE, RemainingDishes.RICE, 2, true);
        assertEquals(1, rice.size());
        assertEquals(RemainingDishes.RICE, rice.get(0).id());

        var immature = GastroCropHarvestDrops.harvestDrops(Crops.BARLEY_SEEDS, Crops.BARLEY, 2, false);
        assertEquals(1, immature.size());
        assertEquals(Crops.BARLEY_SEEDS, immature.get(0).id());
    }

    @Test
    void extraPlantBlocksAreBoundAndSeedsStayItems() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);

        assertTrue(bridge.get(RemainingDishes.RICE).orElseThrow().hasBlock());
        assertTrue(bridge.get(Crops.CUMIN_SEEDS).orElseThrow().hasBlock());
        assertTrue(bridge.get(Crops.SESAME_SEEDS).orElseThrow().hasBlock());
        assertTrue(bridge.get(Crops.SQUASH_SEEDS).orElseThrow().hasBlock());
        assertTrue(bridge.get(Crops.LYCHEE_SAPLING).orElseThrow().hasBlock());
        assertTrue(!bridge.get(Crops.BARLEY_SEEDS).orElseThrow().hasBlock());
    }

    @Test
    void growthAndPersistRoundTrip() {
        MachineLocation loc = MachineLocation.of("minecraft:overworld", 3, 70, 3);
        CropGrowthTracker.registerPlanted(loc, Crops.BARLEY_SEEDS);
        assertFalse(CropGrowthTracker.isMature(loc));
        for (int i = 0; i < 20; i++) {
            CropGrowthTracker.tickGrowth();
        }
        assertTrue(CropGrowthTracker.isMature(loc));
        var snap = CropGrowthTracker.snapshot();
        CropGrowthTracker.resetForTests();
        assertFalse(CropGrowthTracker.isMature(loc));
        CropGrowthTracker.loadSnapshot(snap);
        assertTrue(CropGrowthTracker.isMature(loc));
        assertEquals(Crops.BARLEY_SEEDS, CropGrowthTracker.seedAt(loc).orElseThrow());
    }
}
