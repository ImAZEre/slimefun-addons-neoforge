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
    private final GalLaunchPadFuelStore padFuel;

    public GalRocketLaunchService(GalTravelState travel, GalLaunchPadFuelStore padFuel) {
        this.travel = Objects.requireNonNull(travel, "travel");
        this.padFuel = Objects.requireNonNull(padFuel, "padFuel");
    }

    public GalLaunchPadFuelStore padFuel() {
        return padFuel;
    }

    public GalRocketLaunch planLaunch(
            UUID playerId,
            String launchPadKey,
            GalPlanet origin,
            SlimefunItemId rocketId,
            Optional<GalPlanet> destinationOverride) {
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
        if (!travel.canLaunchTo(playerId, destination)) {
            return GalRocketLaunch.failed("no_knowledge");
        }
        if (destination.id().equals(origin.id())) {
            return GalRocketLaunch.failed("same_planet");
        }
        GalLaunchPadFuelTank tank = padFuel.tank(launchPadKey);
        int fuelAvailable = tank.fuel();
        if (fuelAvailable <= 0 || tank.fuelType().isEmpty()) {
            return GalRocketLaunch.failed("no_fuel");
        }
        SlimefunItemId fuelType = tank.fuelType().get();
        Optional<Double> efficiency = GalRocketFuelCatalog.efficiency(rocketId, fuelType);
        if (efficiency.isEmpty()) {
            return GalRocketLaunch.failed("invalid_fuel_type");
        }
        double distance = GalRocketFuelMath.distanceLightYears(origin, destination);
        GalRocketProfile rocket = profile.get();
        int required = GalRocketFuelMath.fuelRequired(distance, efficiency.get());
        if (required > fuelAvailable) {
            return GalRocketLaunch.failed("insufficient_fuel");
        }
        double maxDistance = GalRocketFuelMath.maxDistanceLightYears(fuelAvailable, efficiency.get());
        if (distance > maxDistance + 1e-12) {
            return GalRocketLaunch.failed("out_of_range");
        }
        int remaining = fuelAvailable - tank.consume(required);
        return GalRocketLaunch.ok(origin, destination, required, remaining);
    }

    public GalPlanet planetForDimension(String dimensionId) {
        return GalUniverse.byDimension(dimensionId).orElse(GalUniverse.EARTH);
    }
}