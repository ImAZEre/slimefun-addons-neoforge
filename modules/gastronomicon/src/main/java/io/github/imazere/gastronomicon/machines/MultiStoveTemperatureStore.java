package io.github.imazere.gastronomicon.machines;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Per-machine multi-stove temperature (defaults {@link MultiStoveTemperature#MEDIUM}). */
public final class MultiStoveTemperatureStore {
    private static final Map<MachineLocation, MultiStoveTemperature> TEMPERATURES = new ConcurrentHashMap<>();

    private MultiStoveTemperatureStore() {}

    public static MultiStoveTemperature get(MachineLocation location) {
        return TEMPERATURES.getOrDefault(location, MultiStoveTemperature.MEDIUM);
    }

    public static MultiStoveTemperature cycle(MachineLocation location) {
        MultiStoveTemperature next = get(location).next();
        TEMPERATURES.put(location, next);
        return next;
    }

    public static void clear(MachineLocation location) {
        TEMPERATURES.remove(location);
    }
}