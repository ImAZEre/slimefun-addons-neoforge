package io.github.imazere.galactifun.machines;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.galactifun.universe.GalAtmosphericEffect;

public final class GalAreaProtectionProfile {
    private static final Map<String, GalAreaProtectionProfile> BY_KEY = Map.ofEntries(
            Map.entry("cooling_unit_1", cooling(GalAtmosphericEffect.HEAT, 2, 8)),
            Map.entry("cooling_unit_2", cooling(GalAtmosphericEffect.HEAT, 4, 10)),
            Map.entry("cooling_unit_3", cooling(GalAtmosphericEffect.HEAT, 6, 12)),
            Map.entry("space_heater_1", cooling(GalAtmosphericEffect.COLD, 2, 8)),
            Map.entry("space_heater_2", cooling(GalAtmosphericEffect.COLD, 4, 10)),
            Map.entry("space_heater_3", cooling(GalAtmosphericEffect.COLD, 6, 12)),
            Map.entry("ion_disperser_1", cooling(GalAtmosphericEffect.RADIATION, 2, 8)),
            Map.entry("ion_disperser_2", cooling(GalAtmosphericEffect.RADIATION, 4, 10)),
            Map.entry("oxygen_sealer", new GalAreaProtectionProfile(6, Map.of(), true)),
            Map.entry(
                    "environmental_forcefield_generator",
                    new GalAreaProtectionProfile(
                            10,
                            Map.of(
                                    GalAtmosphericEffect.HEAT, 5,
                                    GalAtmosphericEffect.COLD, 5,
                                    GalAtmosphericEffect.RADIATION, 5),
                            true)),
            Map.entry("super_fan", new GalAreaProtectionProfile(5, Map.of(GalAtmosphericEffect.HEAT, 1), false)));

    private final int radius;
    private final Map<GalAtmosphericEffect, Integer> effects;
    private final boolean sealsOxygen;

    private GalAreaProtectionProfile(
            int radius, Map<GalAtmosphericEffect, Integer> effects, boolean sealsOxygen) {
        this.radius = radius;
        this.effects = Map.copyOf(effects);
        this.sealsOxygen = sealsOxygen;
    }

    private static GalAreaProtectionProfile cooling(GalAtmosphericEffect mitigates, int level, int radius) {
        return new GalAreaProtectionProfile(radius, Map.of(mitigates, level), false);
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

    public static Optional<GalAreaProtectionProfile> forKey(String key) {
        return Optional.ofNullable(BY_KEY.get(key));
    }

    public EnumMap<GalAtmosphericEffect, Integer> effectMap() {
        EnumMap<GalAtmosphericEffect, Integer> map = new EnumMap<>(GalAtmosphericEffect.class);
        map.putAll(effects);
        return map;
    }
}