package io.github.imazere.galactifun.travel;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalTravelState;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class GalRocketLaunchService {
    private final GalTravelState travel;
    private final GalRocketFuelStore fuelStore;

    public GalRocketLaunchService(GalTravelState travel, GalRocketFuelStore fuelStore) {
        this.travel = Objects.requireNonNull(travel, "travel");
        this.fuelStore = Objects.requireNonNull(fuelStore, "fuelStore");
    }

    public GalRocketLaunch planLaunch(
            UUID playerId, GalPlanet origin, SlimefunItemId rocketId, Optional<GalPlanet> destinationOverride) {
        Optional<GalRocketProfile> profile = GalRocketProfile.forRocket(rocketId);
        if (profile.isEmpty()) {
            return GalRocketLaunch.failed("not_a_rocket");
        }
        if (origin == null) {
            return GalRocketLaunch.failed("unknown_origin");
        }
        GalPlanet destination =
                destinationOverride.orElseGet(() -> travel.selectedPlanet(playerId).orElse(null));
        if (destination == null) {
            return GalRocketLaunch.failed("no_destination");
        }
        if (destination.id().equals(origin.id())) {
            return GalRocketLaunch.failed("same_planet");
        }
        double distance = GalRocketFuelMath.distanceLightYears(origin, destination);
        GalRocketProfile rocket = profile.get();
        int fuelAvailable = fuelStore.fuel(playerId);
        if (fuelAvailable <= 0) {
            fuelAvailable = rocket.fuelCapacity();
            fuelStore.setFuel(playerId, fuelAvailable);
        }
        int required =
                GalRocketFuelMath.fuelRequired(distance, rocket.defaultFuelEfficiency());
        if (required > fuelAvailable) {
            return GalRocketLaunch.failed("insufficient_fuel");
        }
        double maxDistance =
                GalRocketFuelMath.maxDistanceLightYears(fuelAvailable, rocket.defaultFuelEfficiency());
        if (distance > maxDistance + 1e-12) {
            return GalRocketLaunch.failed("out_of_range");
        }
        fuelStore.consume(playerId, required);
        return GalRocketLaunch.ok(origin, destination, required, fuelStore.fuel(playerId));
    }

    public GalPlanet planetForDimension(String dimensionId) {
        return GalUniverse.byDimension(dimensionId).orElse(GalUniverse.EARTH);
    }
}