package io.github.imazere.galactifun.travel;

import java.util.Map;
import java.util.Optional;

import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream rocket tier capacities and default chemical fuel efficiency. */
public final class GalRocketProfile {
    private static final Map<SlimefunItemId, GalRocketProfile> BY_ID =
            Map.of(
                    RocketsAndSuits.ROCKET_TIER_ONE,
                    new GalRocketProfile(10, 1.0),
                    RocketsAndSuits.ROCKET_TIER_TWO,
                    new GalRocketProfile(100, 1.0),
                    RocketsAndSuits.ROCKET_TIER_THREE,
                    new GalRocketProfile(500, 1.0),
                    RocketsAndSuits.ION_ROCKET,
                    new GalRocketProfile(500, 18.0));

    private final int fuelCapacity;
    private final double defaultFuelEfficiency;

    private GalRocketProfile(int fuelCapacity, double defaultFuelEfficiency) {
        this.fuelCapacity = fuelCapacity;
        this.defaultFuelEfficiency = defaultFuelEfficiency;
    }

    public int fuelCapacity() {
        return fuelCapacity;
    }

    public double defaultFuelEfficiency() {
        return defaultFuelEfficiency;
    }

    public static Optional<GalRocketProfile> forRocket(SlimefunItemId id) {
        return Optional.ofNullable(BY_ID.get(id));
    }
}