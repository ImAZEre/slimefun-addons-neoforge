package io.github.imazere.exoticgarden.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.minecraft.world.level.block.Blocks;

import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.exoticgarden.worldgen.ExoticWorldgenWiring;

class EgBreakingGrassLootTest {
    @Test
    void grassBlocksRecognized() {
        assertTrue(EgBreakingGrassLoot.isGrassBlock(Blocks.SHORT_GRASS));
        assertTrue(EgBreakingGrassLoot.isGrassBlock(Blocks.LARGE_FERN));
    }

    @Test
    void tableIncludesGrassSeedsAndExpectedCounts() {
        var ids = EgBreakingGrassLoot.allDropIds();
        assertTrue(ids.contains(Tools.GRASS_SEEDS));
        assertTrue(ids.containsAll(Plants.ALL_BUSHES));
        assertTrue(ids.containsAll(Trees.ALL_SAPLINGS));
        assertEquals(Plants.ALL_BUSHES.size() + Trees.ALL_SAPLINGS.size() + 1, ids.size());
    }

    @Test
    void weightedPickReturnsRegisteredDrops() {
        var pick = EgBreakingGrassLoot.table().pick(net.minecraft.util.RandomSource.create(7L));
        assertNotNull(pick);
        assertTrue(EgBreakingGrassLoot.allDropIds().contains(pick));
    }

    @Test
    void wildBootstrapUsesWorldgenAndGrassNotBareFiction() {
        var wild = ExoticSurvivalSources.wildBootstrap();
        assertTrue(wild.contains(Tools.GRASS_SEEDS));
        assertTrue(wild.containsAll(ExoticWorldgenWiring.worldPlantIds()));
        assertTrue(wild.contains(Plants.BLUEBERRY_BUSH));
    }
}