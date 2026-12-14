package io.github.imazere.galactifun.travel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;

class GalRocketLaunchServiceTest {
    @Test
    void launchConsumesFuelByUpstreamDistanceRule() {
        GalactifunRuntime runtime = new GalactifunRuntime();
        GalactifunRuntime.bind(runtime);
        UUID player = UUID.randomUUID();
        GalPlanet moon = GalUniverse.byId("moon").orElseThrow();
        runtime.travel().selectPlanet(player, moon);

        GalRocketLaunch launch =
                runtime.rocketLaunch()
                        .planLaunch(
                                player,
                                GalUniverse.EARTH,
                                RocketsAndSuits.ROCKET_TIER_TWO,
                                Optional.empty());
        assertTrue(launch.success());
        assertEquals(moon.id(), launch.destination().id());
        assertTrue(launch.fuelConsumed() > 0);
        assertEquals(100 - launch.fuelConsumed(), launch.fuelRemaining());
    }

    @Test
    void tierOneCannotReachMarsWithoutExtraFuel() {
        GalactifunRuntime runtime = new GalactifunRuntime();
        UUID player = UUID.randomUUID();
        runtime.travel().selectPlanet(player, GalUniverse.byId("mars").orElseThrow());

        GalRocketLaunch launch =
                runtime.rocketLaunch()
                        .planLaunch(
                                player,
                                GalUniverse.EARTH,
                                RocketsAndSuits.ROCKET_TIER_ONE,
                                Optional.empty());
        assertTrue(!launch.success());
        assertEquals("insufficient_fuel", launch.failureReason());
    }
}