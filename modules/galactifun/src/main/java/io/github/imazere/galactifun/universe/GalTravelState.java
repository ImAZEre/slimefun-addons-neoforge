package io.github.imazere.galactifun.universe;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Per-player rocket destination selection (observatory / planetary analyzer). */
public final class GalTravelState {
    private final ConcurrentHashMap<UUID, String> selectedPlanetId = new ConcurrentHashMap<>();

    public void selectPlanet(UUID playerId, GalPlanet planet) {
        selectedPlanetId.put(playerId, planet.id());
    }

    public void cycleDestination(UUID playerId) {
        cycleKnownDestination(playerId, null);
    }

    public void cycleKnownDestination(UUID playerId, GalKnowledgeState knowledge) {
        var planets =
                GalUniverse.travelDestinations().stream()
                        .filter(
                                p ->
                                        knowledge == null
                                                || knowledge.canTravelTo(playerId, p)
                                                || p.id().equals(GalUniverse.EARTH.id()))
                        .toList();
        if (planets.isEmpty()) {
            return;
        }
        String current = selectedPlanetId.get(playerId);
        int index = 0;
        if (current != null) {
            for (int i = 0; i < planets.size(); i++) {
                if (planets.get(i).id().equals(current)) {
                    index = (i + 1) % planets.size();
                    break;
                }
            }
        }
        selectedPlanetId.put(playerId, planets.get(index).id());
    }

    public Optional<GalPlanet> selectedPlanet(UUID playerId) {
        String id = selectedPlanetId.get(playerId);
        if (id == null) {
            return Optional.of(GalUniverse.byId("moon").orElseThrow());
        }
        return GalUniverse.byId(id);
    }

    private GalKnowledgeState knowledge;

    public void bindKnowledge(GalKnowledgeState knowledge) {
        this.knowledge = knowledge;
    }

    public boolean canLaunchTo(UUID playerId, GalPlanet destination) {
        if (knowledge == null) {
            return true;
        }
        return knowledge.canTravelTo(playerId, destination);
    }
}