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
        long stored = storedJoules(player);
        if (stored < ENERGY_RIFLE_SHOT_J) {
            return false;
        }
        STORED_J.put(player, stored - ENERGY_RIFLE_SHOT_J);
        return true;
    }

    public static boolean energyRifleDrainWired() {
        return energyRifleDrainIntegrated && ENERGY_RIFLE_SHOT_J == 5L;
    }
}