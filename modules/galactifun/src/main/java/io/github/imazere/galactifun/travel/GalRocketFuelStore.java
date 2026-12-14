package io.github.imazere.galactifun.travel;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Per-player rocket tank fuel mirrored from upstream block-storage {@code fuel}. */
public final class GalRocketFuelStore {
    private final ConcurrentHashMap<UUID, Integer> fuelByPlayer = new ConcurrentHashMap<>();

    public int fuel(UUID playerId) {
        return fuelByPlayer.getOrDefault(playerId, 0);
    }

    public void setFuel(UUID playerId, int amount) {
        fuelByPlayer.put(playerId, Math.max(0, amount));
    }

    public int addFuel(UUID playerId, int amount, int capacity) {
        int next = Math.min(capacity, fuel(playerId) + Math.max(0, amount));
        fuelByPlayer.put(playerId, next);
        return next;
    }

    public int consume(UUID playerId, int amount) {
        int current = fuel(playerId);
        int used = Math.min(current, amount);
        fuelByPlayer.put(playerId, current - used);
        return used;
    }
}