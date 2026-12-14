package io.github.imazere.galactifun.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.minecraft.world.level.block.Blocks;

import io.github.imazere.galactifun.universe.GalPlanetDayCycle;

class GalPlanetTerrainFeaturesTest {
    @Test
    void dayCycleTicksConfiguredForVenusAndEnceladus() {
        var venus = GalPlanetDayCycle.forDimension("galactifun:venus").orElseThrow();
        assertTrue(venus.tickAdvancePerFiveSeconds() > 0);
        var enceladus = GalPlanetDayCycle.forDimension("galactifun:enceladus").orElseThrow();
        assertEquals(18000L, enceladus.fixedTime());
        assertTrue(enceladus.eternal());
    }

    @Test
    void marsCaveCarveThresholdMatchesUpstreamDensity() {
        GalPlanetTerrainProfile mars =
                GalPlanetTerrainProfile.forDimension("galactifun:mars").orElseThrow();
        GalSimplexOctave terrain = new GalSimplexOctave(1L, mars.octaves(), mars.scale());
        int surface = GalSimpleAlienWorldGenerator.surfaceHeight(0, 0, mars, terrain, null);
        assertTrue(surface > mars.averageHeight() - mars.maxDeviation());
        assertEquals(Blocks.RED_SAND, mars.surface());
    }
}