package io.github.imazere.galactifun.universe;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Weighted atmospheric harvest per planet (upstream {@code Gas#setRecipes}). */
public final class GalPlanetGases {
    private static final List<SlimefunItemId> EARTH_GASES =
            List.of(Gases.OXYGEN, Gases.NITROGEN, Gases.CARBON_DIOXIDE, Gases.WATER, Gases.ARGON);
    private static final List<SlimefunItemId> TITAN_GASES = List.of(Gases.HYDROCARBONS, Gases.METHANE, Gases.NITROGEN);
    private static final List<SlimefunItemId> MARS_GASES = List.of(Gases.CARBON_DIOXIDE, Gases.ARGON, Gases.NITROGEN);

    private GalPlanetGases() {}

    public static Optional<SlimefunItemId> randomHarvest(GalPlanet planet) {
        List<SlimefunItemId> pool = poolFor(planet);
        if (pool.isEmpty()) {
            return Optional.empty();
        }
        double pressure = planet.atmosphere().pressure();
        if (pressure <= 0 && ThreadLocalRandom.current().nextDouble() > pressure) {
            return Optional.empty();
        }
        return Optional.of(pool.get(ThreadLocalRandom.current().nextInt(pool.size())));
    }

    private static List<SlimefunItemId> poolFor(GalPlanet planet) {
        return switch (planet.id()) {
            case "earth_orbit", "moon" -> EARTH_GASES;
            case "mars" -> MARS_GASES;
            case "titan" -> TITAN_GASES;
            case "venus", "io" -> List.of(Gases.CARBON_DIOXIDE, Gases.ARGON);
            default -> EARTH_GASES;
        };
    }
}