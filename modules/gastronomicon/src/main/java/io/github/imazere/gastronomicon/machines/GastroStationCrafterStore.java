package io.github.imazere.gastronomicon.machines;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Last player who opened or used a gastro workstation at a world location. */
public final class GastroStationCrafterStore {
    private static final Map<MachineLocation, UUID> PLAYERS = new ConcurrentHashMap<>();

    private GastroStationCrafterStore() {}

    public static void touch(MachineLocation location, UUID playerId) {
        if (playerId == null) {
            return;
        }
        PLAYERS.put(location, playerId);
    }

    public static Optional<UUID> playerAt(MachineLocation location) {
        return Optional.ofNullable(PLAYERS.get(location));
    }

    public static void clearForTests() {
        PLAYERS.clear();
    }
}