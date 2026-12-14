package io.github.imazere.galactifun.atmosphere;

import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Per-player suit oxygen + upgrade protection (upstream {@code SpaceSuitProfile} snapshot).
 */
public final class GalSpaceSuitState {
  /** Upstream consumes ~0.05 oxygen units per tick while breathing. */
    public static final double OXYGEN_PER_TICK = 0.05;

    private final ConcurrentHashMap<UUID, PlayerState> states = new ConcurrentHashMap<>();

    public int oxygen(UUID playerId) {
        return states.computeIfAbsent(playerId, ignored -> new PlayerState()).oxygen;
    }

    public void setOxygen(UUID playerId, int amount) {
        PlayerState state = states.computeIfAbsent(playerId, ignored -> new PlayerState());
        state.oxygen = Math.max(0, Math.min(1000, amount));
    }

    public void addOxygen(UUID playerId, int amount) {
        PlayerState state = states.computeIfAbsent(playerId, ignored -> new PlayerState());
        state.oxygen = Math.min(1000, state.oxygen + Math.max(0, amount));
    }

    public boolean consumeOxygen(UUID playerId, int ticksSinceLastBreath) {
        PlayerState state = states.computeIfAbsent(playerId, ignored -> new PlayerState());
        int consume = (int) Math.ceil(ticksSinceLastBreath * OXYGEN_PER_TICK);
        if (state.oxygen >= consume) {
            state.oxygen -= consume;
            return true;
        }
        state.oxygen = 0;
        return false;
    }

    public int protection(GalSuitStat stat, UUID playerId) {
        return states.computeIfAbsent(playerId, ignored -> new PlayerState()).stats.getOrDefault(stat, 0);
    }

    public void setProtection(UUID playerId, GalSuitStat stat, int value) {
        states.computeIfAbsent(playerId, ignored -> new PlayerState()).stats.put(stat, Math.max(0, value));
    }

    public void clear(UUID playerId) {
        states.remove(playerId);
    }

    private static final class PlayerState {
        private int oxygen = 400;
        private final EnumMap<GalSuitStat, Integer> stats = new EnumMap<>(GalSuitStat.class);
    }
}