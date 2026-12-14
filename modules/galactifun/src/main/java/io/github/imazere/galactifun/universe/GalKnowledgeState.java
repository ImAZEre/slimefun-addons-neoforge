package io.github.imazere.galactifun.universe;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Per-player planet knowledge (upstream {@code KnowledgeLevel}). */
public final class GalKnowledgeState {
    /** Upstream observatory / analyzer duration (30 minutes). */
    public static final int OBSERVE_TICKS = 30 * 60 * 20;

    private final ConcurrentHashMap<UUID, Map<String, GalKnowledgeLevel>> levels = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<UUID, ObserveJob> observeJobs = new ConcurrentHashMap<>();

    public GalKnowledgeLevel level(UUID playerId, String planetId) {
        return levels.getOrDefault(playerId, Map.of()).getOrDefault(planetId, GalKnowledgeLevel.NONE);
    }

    public void grant(UUID playerId, String planetId, GalKnowledgeLevel level) {
        levels.computeIfAbsent(playerId, ignored -> new ConcurrentHashMap<>()).put(planetId, level);
    }

    public boolean canTravelTo(UUID playerId, GalPlanet planet) {
        if (planet.id().equals(GalUniverse.EARTH.id())) {
            return true;
        }
        return level(playerId, planet.id()).ordinal() >= GalKnowledgeLevel.BASIC.ordinal();
    }

    public boolean isObserving(UUID playerId) {
        return observeJobs.containsKey(playerId);
    }

    public boolean startObserve(UUID playerId, String targetPlanetId, int durationTicks) {
        if (observeJobs.containsKey(playerId)) {
            return false;
        }
        observeJobs.put(playerId, new ObserveJob(targetPlanetId, durationTicks));
        return true;
    }

    public void tickObserveJobs() {
        for (var iterator = observeJobs.entrySet().iterator(); iterator.hasNext(); ) {
            var entry = iterator.next();
            ObserveJob job = entry.getValue();
            int left = job.ticksRemaining() - 1;
            if (left <= 0) {
                grant(entry.getKey(), job.planetId(), GalKnowledgeLevel.BASIC);
                iterator.remove();
            } else {
                entry.setValue(new ObserveJob(job.planetId(), left));
            }
        }
    }

    private record ObserveJob(String planetId, int ticksRemaining) {}
}