package io.github.imazere.gastronomicon.machines;

/** Upstream multi-stove heat setting for recipe gating. */
public enum MultiStoveTemperature {
    LOW,
    MEDIUM,
    HIGH;

    public MultiStoveTemperature next() {
        return switch (this) {
            case LOW -> MEDIUM;
            case MEDIUM -> HIGH;
            case HIGH -> LOW;
        };
    }
}