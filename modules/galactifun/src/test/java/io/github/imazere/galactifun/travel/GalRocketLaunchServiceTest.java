package io.github.imazere.galactifun.travel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.universe.GalKnowledgeLevel;
import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

class GalRocketLaunchServiceTest {
    private static final String PAD = "test@0,64,0";

    @Test
    void launchConsumesFuelByUpstreamDistanceRule() {
        GalactifunRuntime runtime = new GalactifunRuntime();
        GalactifunRuntime.bind(runtime);
        UUID player = UUID.randomUUID();
        GalPlanet moon = GalUniverse.byId("moon").orElseThrow();
        runtime.knowledge().grant(player, moon.id(), GalKnowledgeLevel.BASIC);
        runtime.travel().selectPlanet(player, moon);

        runtime.launchPadFuel().tank(PAD).tryAdd(
                SlimefunItemId.parse("slimefun:fuel_bucket"), 100, 100);

        GalRocketLaunch launch =
                runtime.rocketLaunch()
                        .planLaunch(
                                player,
                                PAD,
                                GalUniverse.EARTH,
                                RocketsAndSuits.ROCKET_TIER_TWO,
                                Optional.empty());
        assertTrue(launch.success());
        assertEquals(moon.id(), launch.destination().id());
        assertTrue(launch.fuelConsumed() > 0);
        assertEquals(100 - launch.fuelConsumed(), launch.fuelRemaining());
    }

    @Test
    void tierOneCannotReachMarsWithoutEnoughFuel() {
        GalactifunRuntime runtime = new GalactifunRuntime();
        UUID player = UUID.randomUUID();
        runtime.knowledge().grant(player, "mars", GalKnowledgeLevel.BASIC);
        runtime.travel().selectPlanet(player, GalUniverse.byId("mars").orElseThrow());
        runtime.launchPadFuel().tank(PAD).tryAdd(
                SlimefunItemId.parse("slimefun:fuel_bucket"), 10, 10);

        GalRocketLaunch launch =
                runtime.rocketLaunch()
                        .planLaunch(
                                player,
                                PAD,
                                GalUniverse.EARTH,
                                RocketsAndSuits.ROCKET_TIER_ONE,
                                Optional.empty());
        assertTrue(!launch.success());
        assertEquals("insufficient_fuel", launch.failureReason());
    }

    @Test
    void ionRocketRejectsChemicalFuel() {
        GalactifunRuntime runtime = new GalactifunRuntime();
        UUID player = UUID.randomUUID();
        runtime.knowledge().grant(player, "moon", GalKnowledgeLevel.BASIC);
        runtime.travel().selectPlanet(player, GalUniverse.byId("moon").orElseThrow());
        runtime.launchPadFuel().tank(PAD).tryAdd(Gases.ARGON, 500, 500);

        GalRocketLaunch ok =
                runtime.rocketLaunch()
                        .planLaunch(
                                player,
                                PAD,
                                GalUniverse.EARTH,
                                RocketsAndSuits.ION_ROCKET,
                                Optional.empty());
        assertTrue(ok.success());

        runtime.launchPadFuel().tank(PAD).clear();
        runtime.launchPadFuel().tank(PAD).tryAdd(Gases.METHANE, 500, 500);
        GalRocketLaunch bad =
                runtime.rocketLaunch()
                        .planLaunch(
                                player,
                                PAD,
                                GalUniverse.EARTH,
                                RocketsAndSuits.ION_ROCKET,
                                Optional.empty());
        assertEquals("invalid_fuel_type", bad.failureReason());
    }
}