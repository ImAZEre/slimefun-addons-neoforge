package io.github.imazere.galactifun;

import io.github.imazere.galactifun.atmosphere.GalOxygenSealedAreas;
import io.github.imazere.galactifun.atmosphere.GalProtectionManager;
import io.github.imazere.galactifun.atmosphere.GalSpaceSuitState;
import io.github.imazere.galactifun.machines.GalAutomaticDoorState;
import io.github.imazere.galactifun.travel.GalStargateNetwork;
import io.github.imazere.galactifun.travel.GalLaunchPadFuelStore;
import io.github.imazere.galactifun.travel.GalRocketLaunchService;
import io.github.imazere.galactifun.universe.GalTravelState;

/** Live Galactifun platform services (dimensions, travel, atmosphere, worldgen). */
public final class GalactifunRuntime {
    private final GalTravelState travel = new GalTravelState();
    private final GalLaunchPadFuelStore launchPadFuel = new GalLaunchPadFuelStore();
    private final GalRocketLaunchService rocketLaunch = new GalRocketLaunchService(travel, launchPadFuel);
    private final GalSpaceSuitState suits = new GalSpaceSuitState();
    private final GalOxygenSealedAreas sealedAreas = new GalOxygenSealedAreas();
    private final GalProtectionManager protection = new GalProtectionManager();
    private final GalStargateNetwork stargates = new GalStargateNetwork();
    private final GalAutomaticDoorState automaticDoors = new GalAutomaticDoorState();

    private static GalactifunRuntime instance;

    public GalTravelState travel() {
        return travel;
    }

    public GalLaunchPadFuelStore launchPadFuel() {
        return launchPadFuel;
    }

    public GalRocketLaunchService rocketLaunch() {
        return rocketLaunch;
    }

    public GalSpaceSuitState suits() {
        return suits;
    }

    public GalOxygenSealedAreas sealedAreas() {
        return sealedAreas;
    }

    public GalProtectionManager protection() {
        return protection;
    }

    public GalStargateNetwork stargates() {
        return stargates;
    }

    public GalAutomaticDoorState automaticDoors() {
        return automaticDoors;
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