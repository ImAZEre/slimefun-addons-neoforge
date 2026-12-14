package io.github.imazere.galactifun;

import io.github.imazere.galactifun.universe.GalTravelState;

/** Live Galactifun platform services (dimensions, travel, atmosphere, worldgen). */
public final class GalactifunRuntime {
    private final GalTravelState travel = new GalTravelState();

    private static GalactifunRuntime instance;

    public GalTravelState travel() {
        return travel;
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