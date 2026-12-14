package io.github.imazere.galactifun;

import io.github.imazere.galactifun.travel.GalRocketFuelStore;
import io.github.imazere.galactifun.travel.GalRocketLaunchService;
import io.github.imazere.galactifun.universe.GalTravelState;

/** Live Galactifun platform services (dimensions, travel, atmosphere, worldgen). */
public final class GalactifunRuntime {
    private final GalTravelState travel = new GalTravelState();
    private final GalRocketFuelStore rocketFuel = new GalRocketFuelStore();
    private final GalRocketLaunchService rocketLaunch = new GalRocketLaunchService(travel, rocketFuel);

    private static GalactifunRuntime instance;

    public GalTravelState travel() {
        return travel;
    }

    public GalRocketFuelStore rocketFuel() {
        return rocketFuel;
    }

    public GalRocketLaunchService rocketLaunch() {
        return rocketLaunch;
    }

    public static void bind(GalactifunRuntime runtime) {
        instance = runtime;
    }

    public static GalactifunRuntime get() {
        if (instance == null) {
            throw new IllegalStateException("GalactifunRuntime not bound");
        }
        return instance;
    }

    public static GalactifunRuntime getOrNull() {
        return instance;
    }
}