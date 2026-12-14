package io.github.imazere.galactifun.universe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GalUniverseTest {
    @Test
    void registersEightAlienDimensionsPlusEarth() {
        assertTrue(GalUniverse.byId("moon").isPresent());
        assertTrue(GalUniverse.byId("mars").isPresent());
        assertTrue(GalUniverse.byId("venus").isPresent());
        assertTrue(GalUniverse.byId("earth_orbit").isPresent());
        assertTrue(GalUniverse.byId("io").isPresent());
        assertTrue(GalUniverse.byId("europa").isPresent());
        assertTrue(GalUniverse.byId("titan").isPresent());
        assertTrue(GalUniverse.byId("enceladus").isPresent());
        assertEquals(8, GalUniverse.travelDestinations().size());
    }

    @Test
    void moonAtmosphereRequiresOxygen() {
        GalPlanet moon = GalUniverse.byId("moon").orElseThrow();
        assertTrue(moon.atmosphere().requiresOxygenTank());
        assertEquals(1, moon.atmosphere().effectLevel(GalAtmosphericEffect.COLD));
    }

    @Test
    void earthDoesNotRequireSuitOxygen() {
        assertFalse(GalUniverse.EARTH.atmosphere().requiresOxygenTank());
    }

    @Test
    void dimensionsUseGalactifunNamespace() {
        GalPlanet mars = GalUniverse.byId("mars").orElseThrow();
        assertEquals("galactifun:mars", mars.dimensionId());
        assertTrue(GalUniverse.byDimension("galactifun:mars").isPresent());
    }
}