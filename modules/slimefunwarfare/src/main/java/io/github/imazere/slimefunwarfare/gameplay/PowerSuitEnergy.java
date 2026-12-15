package io.github.imazere.slimefunwarfare.gameplay;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Per-player suit/item energy store (Joules) for energy weapons. */
public final class PowerSuitEnergy {
    /** Upstream {@code EnergyRifle} cost per shot. */
    public static final long ENERGY_RIFLE_SHOT_J = 5L;

    private static final Map<UUID, Long> STORED_J = new ConcurrentHashMap<>();
    private static volatile boolean energyRifleDrainIntegrated;

    private PowerSuitEnergy() {}

    /** Called from {@link io.github.imazere.slimefunwarfare.listeners.WarfareListeners} when energy rifle item-use is registered. */
    public static void markEnergyRifleDrainPathRegistered() {
        energyRifleDrainIntegrated = true;
    }

    public static long storedJoules(UUID player) {
        return STORED_J.getOrDefault(player, 0L);
    }

    public static void setStoredJoules(UUID player, long joules) {
        if (joules <= 0) {
            STORED_J.remove(player);
        } else {
            STORED_J.put(player, joules);
        }
    }

    /**
     * Attempts to spend {@link #ENERGY_RIFLE_SHOT_J} for an energy-rifle shot.
     *
     * @return {@code false} when charge is insufficient
     */
    public static boolean tryConsumeEnergyRifleShot(UUID player) {
        return tryConsumeJoules(player, ENERGY_RIFLE_SHOT_J);
    }

    public static boolean tryConsumeJoules(UUID player, long joules) {
        if (joules <= 0) {
            return false;
        }
        long stored = storedJoules(player);
        if (stored < joules) {
            return false;
        }
        STORED_J.put(player, stored - joules);
        return true;
    }

    public static void addJoules(UUID player, long joules) {
        if (joules <= 0) {
            return;
        }
        STORED_J.merge(player, joules, Long::sum);
    }

    public static boolean energyRifleDrainWired() {
        return energyRifleDrainIntegrated && ENERGY_RIFLE_SHOT_J == 5L;
    }
}