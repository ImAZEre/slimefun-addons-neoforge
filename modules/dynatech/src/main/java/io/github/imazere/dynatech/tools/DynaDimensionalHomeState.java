package io.github.imazere.dynatech.tools;

import java.util.Map;
import java.util.Optional;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/** Chunk assignment + in-home flag for dimensional home teleports. */
public final class DynaDimensionalHomeState {
    private final AtomicInteger nextChunkId = new AtomicInteger();
    private final Map<UUID, Integer> chunkByPlayer = new ConcurrentHashMap<>();
    private final Map<UUID, Boolean> inHome = new ConcurrentHashMap<>();
    private final Map<UUID, ReturnPosition> returnPosition = new ConcurrentHashMap<>();

    public record ReturnPosition(String dimension, double x, double y, double z) {}

    public int assignChunk(UUID playerId) {
        return chunkByPlayer.computeIfAbsent(Objects.requireNonNull(playerId, "playerId"), id -> nextChunkId.incrementAndGet());
    }

    public int chunkId(UUID playerId) {
        return chunkByPlayer.getOrDefault(playerId, 0);
    }

    public boolean toggleHome(UUID playerId) {
        boolean now = !inHome.getOrDefault(playerId, false);
        inHome.put(playerId, now);
        return now;
    }

    public boolean isInHome(UUID playerId) {
        return inHome.getOrDefault(playerId, false);
    }

    public void rememberReturn(UUID playerId, ReturnPosition position) {
        returnPosition.put(playerId, position);
    }

    public Optional<ReturnPosition> returnPosition(UUID playerId) {
        return Optional.ofNullable(returnPosition.get(playerId));
    }

    public double homeX(int chunkId) {
        return 16.0 * chunkId + 8.0;
    }
}