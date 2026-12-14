package io.github.imazere.galactifun.travel;

import io.github.imazere.galactifun.universe.GalPlanet;

public record GalRocketLaunch(
        GalPlanet origin,
        GalPlanet destination,
        int fuelConsumed,
        int fuelRemaining,
        boolean success,
        String failureReason) {
    public static GalRocketLaunch failed(String reason) {
        return new GalRocketLaunch(null, null, 0, 0, false, reason);
    }

    public static GalRocketLaunch ok(
            GalPlanet origin,
            GalPlanet destination,
            int fuelConsumed,
            int fuelRemaining) {
        return new GalRocketLaunch(origin, destination, fuelConsumed, fuelRemaining, true, null);
    }
}