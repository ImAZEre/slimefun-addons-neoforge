package io.github.imazere.galactifun.travel;

import java.util.Map;
import java.util.Optional;

import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream rocket tier capacities, cargo slots, and fuel families. */
public final class GalRocketProfile {
    private static final Map<SlimefunItemId, GalRocketProfile> BY_ID =
            Map.of(
                    RocketsAndSuits.ROCKET_TIER_ONE,
                    new GalRocketProfile(10, 9, false),
                    RocketsAndSuits.ROCKET_TIER_TWO,
                    new GalRocketProfile(100, 18, false),
                    RocketsAndSuits.ROCKET_TIER_THREE,
                    new GalRocketProfile(500, 36, false),
                    RocketsAndSuits.ION_ROCKET,
                    new GalRocketProfile(500, 18, true));

    private final int fuelCapacity;
    private final int storageCapacity;
    private final boolean ionRocket;

    private GalRocketProfile(int fuelCapacity, int storageCapacity, boolean ionRocket) {
        this.fuelCapacity = fuelCapacity;
        this.storageCapacity = storageCapacity;
        this.ionRocket = ionRocket;
    }

    public int fuelCapacity() {
        return fuelCapacity;
    }

    public int storageCapacity() {
        return storageCapacity;
    }

    public boolean ionRocket() {
        return ionRocket;
    }

    public static Optional<GalRocketProfile> forRocket(SlimefunItemId id) {
        return Optional.ofNullable(BY_ID.get(id));
    }
}