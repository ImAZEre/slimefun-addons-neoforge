package io.github.imazere.galactifun.travel;

import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalUniverse;

/** Upstream {@code Rocket} fuel / distance rules ({@code DISTANCE_PER_FUEL}). */
public final class GalRocketFuelMath {
    public static final double DISTANCE_PER_FUEL =
            2_000_000 / GalUniverse.KM_PER_LIGHT_YEAR;

    private GalRocketFuelMath() {}

    public static double distanceLightYears(GalPlanet from, GalPlanet to) {
        return GalUniverse.distanceLightYears(from, to);
    }

    public static int fuelRequired(double distanceLy, double fuelEfficiency) {
        if (distanceLy <= 0) {
            return 0;
        }
        double effective = Math.max(1e-6, fuelEfficiency);
        return (int) Math.ceil(distanceLy / (DISTANCE_PER_FUEL * effective));
    }

    public static double maxDistanceLightYears(int fuelUnits, double fuelEfficiency) {
        return fuelUnits * DISTANCE_PER_FUEL * Math.max(1e-6, fuelEfficiency);
    }
}