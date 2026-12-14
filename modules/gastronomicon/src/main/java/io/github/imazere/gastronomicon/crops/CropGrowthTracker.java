package io.github.imazere.gastronomicon.crops;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Tracks crop block maturity (0–100) until harvest-ready drops match upstream mature crops. */
public final class CropGrowthTracker {
    private static final int MATURE = 100;
    private static final int GROWTH_PER_TICK = 5;
    private static final Map<MachineLocation, Integer> MATURITY = new ConcurrentHashMap<>();

    private CropGrowthTracker() {}

    public static void registerPlanted(MachineLocation location) {
        MATURITY.put(location, 0);
    }

    public static void clear(MachineLocation location) {
        MATURITY.remove(location);
    }

    public static boolean isMature(MachineLocation location) {
        return MATURITY.getOrDefault(location, MATURE) >= MATURE;
    }

    public static void tickGrowth() {
        MATURITY.replaceAll((loc, age) -> Math.min(MATURE, age + GROWTH_PER_TICK));
    }
}