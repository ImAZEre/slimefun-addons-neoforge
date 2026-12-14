package io.github.imazere.galactifun.universe;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class GalPlanetGasesTest {
    @Test
    void marsYieldsHarvestableGas() {
        GalPlanet mars = GalUniverse.byId("mars").orElseThrow();
        assertFalse(GalPlanetGases.randomHarvest(mars).isEmpty());
    }
}