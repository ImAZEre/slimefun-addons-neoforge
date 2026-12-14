package io.github.imazere.galactifun.universe;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/**
 * Planet atmosphere model aligned with upstream Galactifun {@code Atmosphere}.
 */
public final class GalAtmosphere {
    private final double oxygenPercent;
    private final double pressure;
    private final Map<GalAtmosphericEffect, Integer> effects;

    private GalAtmosphere(
            double oxygenPercent, double pressure, Map<GalAtmosphericEffect, Integer> effects) {
        this.oxygenPercent = oxygenPercent;
        this.pressure = pressure;
        this.effects = Collections.unmodifiableMap(new EnumMap<>(effects));
    }

  /** Upstream {@code Atmosphere.EARTH_LIKE} oxygen share (~20.946%). */
    public static GalAtmosphere earthLike() {
        return builder().oxygenPercent(20.946).pressure(1.0).build();
    }

    public static GalAtmosphere noneWithCold(int coldLevel) {
        return builder().oxygenPercent(0).pressure(0).effect(GalAtmosphericEffect.COLD, coldLevel).build();
    }

    public static Builder builder() {
        return new Builder();
    }

    public double oxygenPercent() {
        return oxygenPercent;
    }

    public double pressure() {
        return pressure;
    }

    public Map<GalAtmosphericEffect, Integer> effects() {
        return effects;
    }

    /** Matches upstream {@link io.github.addoncommunity.galactifun.api.universe.attributes.atmosphere.Atmosphere#requiresOxygenTank}. */
    public boolean requiresOxygenTank() {
        return oxygenPercent < 16.0;
    }

    public int effectLevel(GalAtmosphericEffect effect) {
        return effects.getOrDefault(effect, 0);
    }

    public static final class Builder {
        private double oxygenPercent;
        private double pressure;
        private final EnumMap<GalAtmosphericEffect, Integer> effects = new EnumMap<>(GalAtmosphericEffect.class);

        public Builder oxygenPercent(double value) {
            this.oxygenPercent = value;
            return this;
        }

        public Builder pressure(double value) {
            this.pressure = value;
            return this;
        }

        public Builder effect(GalAtmosphericEffect effect, int level) {
            if (level > 0) {
                effects.put(effect, level);
            }
            return this;
        }

        public GalAtmosphere build() {
            return new GalAtmosphere(oxygenPercent, pressure, effects);
        }
    }
}