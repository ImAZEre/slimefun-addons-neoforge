package io.github.imazere.galactifun.universe;

import java.util.Map;
import java.util.Optional;

/** Upstream {@code DayCycle} per alien dimension. */
public final class GalPlanetDayCycle {
    private static final Map<String, GalPlanetDayCycle> BY_DIMENSION =
            Map.ofEntries(
                    Map.entry("galactifun:venus", new GalPlanetDayCycle(false, 6000, 117, 0)),
                    Map.entry("galactifun:io", new GalPlanetDayCycle(false, 6000, 0, 42)),
                    Map.entry("galactifun:mars", new GalPlanetDayCycle(false, 6000, 1, 1)),
                    Map.entry("galactifun:titan", new GalPlanetDayCycle(false, 6000, 0, 24)),
                    Map.entry("galactifun:enceladus", new GalPlanetDayCycle(true, 18000, 0, 0)),
                    Map.entry("galactifun:moon", earthLike()),
                    Map.entry("galactifun:europa", earthLike()),
                    Map.entry("galactifun:earth_orbit", eternalDay()));

    private final boolean eternal;
    private final long fixedTime;
    private final int daysPerFiveSeconds;
    private final int hoursPerFiveSeconds;

    private GalPlanetDayCycle(boolean eternal, long fixedTime, int daysPerFiveSeconds, int hoursPerFiveSeconds) {
        this.eternal = eternal;
        this.fixedTime = fixedTime;
        this.daysPerFiveSeconds = daysPerFiveSeconds;
        this.hoursPerFiveSeconds = hoursPerFiveSeconds;
    }

    public static Optional<GalPlanetDayCycle> forDimension(String dimensionId) {
        return Optional.ofNullable(BY_DIMENSION.get(dimensionId));
    }

    public static GalPlanetDayCycle earthLike() {
        return new GalPlanetDayCycle(false, 6000, 0, 24);
    }

    public static GalPlanetDayCycle eternalDay() {
        return new GalPlanetDayCycle(true, 6000, 0, 0);
    }

    public boolean eternal() {
        return eternal;
    }

    public long fixedTime() {
        return fixedTime;
    }

    public long tickAdvancePerFiveSeconds() {
        return (long) daysPerFiveSeconds * 100L + (long) hoursPerFiveSeconds * 4L;
    }
}