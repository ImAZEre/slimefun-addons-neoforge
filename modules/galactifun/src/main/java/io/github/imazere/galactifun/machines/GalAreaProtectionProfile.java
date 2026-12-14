package io.github.imazere.galactifun.machines;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.galactifun.universe.GalAtmosphericEffect;

/** Upstream CoolingUnit / SpaceHeater / IonDisperser / OxygenSealer flood ranges. */
public final class GalAreaProtectionProfile {
    private static final Map<String, GalAreaProtectionProfile> BY_KEY = Map.ofEntries(
            Map.entry("cooling_unit_1", protecting(GalAtmosphericEffect.HEAT, 2, 1000)),
            Map.entry("cooling_unit_2", protecting(GalAtmosphericEffect.HEAT, 4, 1500)),
            Map.entry("cooling_unit_3", protecting(GalAtmosphericEffect.HEAT, 6, 2000)),
            Map.entry("space_heater_1", protecting(GalAtmosphericEffect.COLD, 2, 1000)),
            Map.entry("space_heater_2", protecting(GalAtmosphericEffect.COLD, 4, 1500)),
            Map.entry("space_heater_3", protecting(GalAtmosphericEffect.COLD, 6, 2000)),
            Map.entry("ion_disperser_1", protecting(GalAtmosphericEffect.RADIATION, 2, 1000)),
            Map.entry("ion_disperser_2", protecting(GalAtmosphericEffect.RADIATION, 4, 1500)),
            Map.entry("oxygen_sealer", new GalAreaProtectionProfile(0, Map.of(), true, 1000)));

    private final int radius;
    private final Map<GalAtmosphericEffect, Integer> effects;
    private final boolean sealsOxygen;
    private final int floodFillMax;

    private GalAreaProtectionProfile(
            int radius, Map<GalAtmosphericEffect, Integer> effects, boolean sealsOxygen, int floodFillMax) {
        this.radius = radius;
        this.effects = Map.copyOf(effects);
        this.sealsOxygen = sealsOxygen;
        this.floodFillMax = floodFillMax;
    }

    private static GalAreaProtectionProfile protecting(
            GalAtmosphericEffect mitigates, int level, int floodFillMax) {
        return new GalAreaProtectionProfile(0, Map.of(mitigates, level), false, floodFillMax);
    }

    public int radius() {
        return radius;
    }

    public Map<GalAtmosphericEffect, Integer> effects() {
        return effects;
    }

    public boolean sealsOxygen() {
        return sealsOxygen;
    }

    public int floodFillMax() {
        return floodFillMax;
    }

    public static Optional<GalAreaProtectionProfile> forKey(String key) {
        return Optional.ofNullable(BY_KEY.get(key));
    }

    public EnumMap<GalAtmosphericEffect, Integer> effectMap() {
        EnumMap<GalAtmosphericEffect, Integer> map = new EnumMap<>(GalAtmosphericEffect.class);
        map.putAll(effects);
        return map;
    }
}
