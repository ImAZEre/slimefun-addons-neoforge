package io.github.imazere.galactifun;

import io.github.imazere.galactifun.atmosphere.GalOxygenSealedAreas;
import io.github.imazere.galactifun.atmosphere.GalProtectionManager;
import io.github.imazere.galactifun.atmosphere.GalSpaceSuitState;
import io.github.imazere.galactifun.atmosphere.GalSuitUpgradePersist;
import io.github.imazere.galactifun.machines.GalAutomaticDoorState;
import io.github.imazere.galactifun.machines.GalMachineFacingStore;
import io.github.imazere.galactifun.travel.GalLaunchPadFuelStore;
import io.github.imazere.galactifun.travel.GalRocketCargoStore;
import io.github.imazere.galactifun.travel.GalRocketLaunchService;
import io.github.imazere.galactifun.travel.GalStargateNetwork;
import io.github.imazere.galactifun.universe.GalKnowledgeState;
import io.github.imazere.galactifun.universe.GalTravelState;

/** Live Galactifun platform services (dimensions, travel, atmosphere, worldgen). */
public final class GalactifunRuntime {
    private final GalTravelState travel = new GalTravelState();
    private final GalKnowledgeState knowledge = new GalKnowledgeState();
    private final GalLaunchPadFuelStore launchPadFuel = new GalLaunchPadFuelStore();
    private final GalRocketCargoStore rocketCargo = new GalRocketCargoStore();
    private final GalRocketLaunchService rocketLaunch = new GalRocketLaunchService(travel, launchPadFuel);
    private final GalSpaceSuitState suits = new GalSpaceSuitState();
    private final GalOxygenSealedAreas sealedAreas = new GalOxygenSealedAreas();
    private final GalProtectionManager protection = new GalProtectionManager();
    private final GalStargateNetwork stargates = new GalStargateNetwork();
    private final GalAutomaticDoorState automaticDoors = new GalAutomaticDoorState();
    private final GalMachineFacingStore facing = new GalMachineFacingStore();
    private final GalSuitUpgradePersist suitUpgrades = new GalSuitUpgradePersist();

    private static GalactifunRuntime instance;

    public GalactifunRuntime() {
        travel.bindKnowledge(knowledge);
    }

    public GalTravelState travel() {
        return travel;
    }

    public GalKnowledgeState knowledge() {
        return knowledge;
    }

    public GalLaunchPadFuelStore launchPadFuel() {
        return launchPadFuel;
    }

    public GalRocketCargoStore rocketCargo() {
        return rocketCargo;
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

    public GalMachineFacingStore facing() {
        return facing;
    }

    public GalSuitUpgradePersist suitUpgrades() {
        return suitUpgrades;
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