package io.github.imazere.galactifun.travel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

class GalRocketFuelCatalogTest {
    @Test
    void chemicalEfficienciesMatchUpstream() {
        var fuel = SlimefunItemId.parse("slimefun:fuel_bucket");
        assertEquals(1.0, GalRocketFuelCatalog.efficiency(RocketsAndSuits.ROCKET_TIER_ONE, fuel).orElseThrow());
        assertEquals(6.0, GalRocketFuelCatalog.efficiency(RocketsAndSuits.ROCKET_TIER_TWO, Gases.METHANE).orElseThrow());
    }

    @Test
    void ionOnlyAcceptsArgon() {
        assertEquals(18.0, GalRocketFuelCatalog.efficiency(RocketsAndSuits.ION_ROCKET, Gases.ARGON).orElseThrow());
        assertTrue(GalRocketFuelCatalog.efficiency(RocketsAndSuits.ION_ROCKET, Gases.METHANE).isEmpty());
    }
}