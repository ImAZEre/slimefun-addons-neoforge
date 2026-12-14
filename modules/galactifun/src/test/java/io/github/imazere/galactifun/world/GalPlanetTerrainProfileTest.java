package io.github.imazere.galactifun.world;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.galactifun.universe.GalUniverse;

class GalPlanetTerrainProfileTest {
    @Test
    void everyTravelDestinationHasTerrainProfile() {
        for (var planet : GalUniverse.travelDestinations()) {
            assertTrue(
                    GalPlanetTerrainProfile.forDimension(planet.dimensionId()).isPresent(),
                    planet.id());
        }
    }
}