package io.github.imazere.galactifun.universe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/**
 * Base-universe roster from upstream {@code BaseUniverse} (distances + atmosphere snapshots).
 */
public final class GalUniverse {
    public static final double KM_PER_LIGHT_YEAR = 9.461e12;

    public static final String EARTH_ID = "earth";
    public static final GalPlanet EARTH =
            new GalPlanet(
                    EARTH_ID,
                    "Earth",
                    Level.OVERWORLD,
                    0,
                    GalAtmosphere.earthLike(),
                    1.0,
                    false);

    private static final Map<String, GalPlanet> BY_ID = new LinkedHashMap<>();
    private static final Map<String, GalPlanet> BY_DIMENSION = new LinkedHashMap<>();
    private static final List<GalPlanet> TRAVEL_DESTINATIONS = new ArrayList<>();

    static {
        register(EARTH);
        register(moon());
        register(mars());
        register(venus());
        register(earthOrbit());
        register(io());
        register(europa());
        register(titan());
        register(enceladus());
    }

    private GalUniverse() {}

    private static void register(GalPlanet planet) {
        BY_ID.put(planet.id(), planet);
        BY_DIMENSION.put(planet.dimensionId(), planet);
        if (planet.selectableDestination()) {
            TRAVEL_DESTINATIONS.add(planet);
        }
    }

    public static List<GalPlanet> travelDestinations() {
        return Collections.unmodifiableList(TRAVEL_DESTINATIONS);
    }

    public static Optional<GalPlanet> byId(String id) {
        return Optional.ofNullable(BY_ID.get(id));
    }

    public static Optional<GalPlanet> byDimension(String dimensionId) {
        return Optional.ofNullable(BY_DIMENSION.get(dimensionId));
    }

    public static Optional<GalPlanet> byDimension(ResourceKey<Level> dimension) {
        return byDimension(dimension.identifier().toString());
    }

    public static double distanceLightYears(GalPlanet from, GalPlanet to) {
        if (from.id().equals(to.id())) {
            return 0;
        }
        if (from.id().equals(EARTH_ID)) {
            return to.distanceLightYears();
        }
        if (to.id().equals(EARTH_ID)) {
            return from.distanceLightYears();
        }
        return from.distanceLightYears() + to.distanceLightYears();
    }

    private static GalPlanet moon() {
        return new GalPlanet(
                "moon",
                "The Moon",
                GalPlanet.levelKey("moon"),
                orbitLyKm(382_500L),
                GalAtmosphere.noneWithCold(1),
                0.165,
                true);
    }

    private static GalPlanet mars() {
        return new GalPlanet(
                "mars",
                "Mars",
                GalPlanet.levelKey("mars"),
                orbitLyKm(227_943_824L),
                GalAtmosphere.builder()
                        .oxygenPercent(0)
                        .pressure(0.006)
                        .effect(GalAtmosphericEffect.COLD, 2)
                        .build(),
                0.379,
                true);
    }

    private static GalPlanet venus() {
        return new GalPlanet(
                "venus",
                "Venus",
                GalPlanet.levelKey("venus"),
                orbitLyKm(108_860_000L),
                GalAtmosphere.builder()
                        .oxygenPercent(0)
                        .pressure(93)
                        .effect(GalAtmosphericEffect.HEAT, 10)
                        .build(),
                0.905,
                true);
    }

    private static GalPlanet earthOrbit() {
        return new GalPlanet(
                "earth_orbit",
                "Earth Orbit",
                GalPlanet.levelKey("earth_orbit"),
                orbitLyKm(24_000L),
                GalAtmosphere.builder().oxygenPercent(0).pressure(0).effect(GalAtmosphericEffect.COLD, 3).build(),
                0,
                true);
    }

    private static GalPlanet io() {
        return new GalPlanet(
                "io",
                "Io",
                GalPlanet.levelKey("io"),
                orbitLyKm(421_800L),
                GalAtmosphere.builder()
                        .oxygenPercent(0)
                        .pressure(0)
                        .effect(GalAtmosphericEffect.HEAT, 5)
                        .effect(GalAtmosphericEffect.RADIATION, 3)
                        .build(),
                0.183,
                true);
    }

    private static GalPlanet europa() {
        return new GalPlanet(
                "europa",
                "Europa",
                GalPlanet.levelKey("europa"),
                orbitLyKm(671_100L),
                GalAtmosphere.builder().oxygenPercent(0).pressure(0).effect(GalAtmosphericEffect.COLD, 3).build(),
                0.134,
                true);
    }

    private static GalPlanet titan() {
        return new GalPlanet(
                "titan",
                "Titan",
                GalPlanet.levelKey("titan"),
                orbitLyKm(1_200_000L),
                GalAtmosphere.builder()
                        .oxygenPercent(0)
                        .pressure(1.5)
                        .effect(GalAtmosphericEffect.COLD, 6)
                        .build(),
                0.138,
                true);
    }

    private static GalPlanet enceladus() {
        return new GalPlanet(
                "enceladus",
                "Enceladus",
                GalPlanet.levelKey("enceladus"),
                orbitLyKm(237_948L),
                GalAtmosphere.builder().oxygenPercent(0).pressure(0).effect(GalAtmosphericEffect.COLD, 3).build(),
                0.0113,
                true);
    }

    private static double orbitLyKm(long kilometers) {
        return kilometers / KM_PER_LIGHT_YEAR;
    }
}