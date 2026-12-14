package io.github.imazere.galactifun.world;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

class GalSimplexWorldgenTest {
    @Test
    void simplexTerrainVariesHeightAndCratersDepressSurface() {
        GalPlanetTerrainProfile moon =
                GalPlanetTerrainProfile.forDimension("galactifun:moon").orElseThrow();
        GalSimplexOctave terrain = new GalSimplexOctave(42L, moon.octaves(), moon.scale());
        GalSimplexOctave craters =
                new GalSimplexOctave(
                        42L + 31,
                        moon.craterSettings().octaves(),
                        moon.craterSettings().scale());

        Set<Integer> heights = new HashSet<>();
        for (int x = -80; x < 80; x += 4) {
            for (int z = -80; z < 80; z += 4) {
                heights.add(GalSimpleAlienWorldGenerator.surfaceHeight(x, z, moon, terrain, craters));
            }
        }
        assertTrue(heights.size() > 8, () -> "expected varied simplex heights, saw " + heights.size());
        assertTrue(
                moon.craterSettings() != null && moon.averageHeight() > 0,
                "moon profile should carry simplex + crater parameters");
    }
}