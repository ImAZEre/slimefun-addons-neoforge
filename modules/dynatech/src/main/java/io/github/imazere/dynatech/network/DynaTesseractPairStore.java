package io.github.imazere.dynatech.network;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Per-world tesseract pair locations (upstream {@code tesseract-pair-location} block storage). */
public final class DynaTesseractPairStore {
    private final Map<String, MachineLocation> pairs = new ConcurrentHashMap<>();
    private final Map<UUID, MachineLocation> binderStash = new ConcurrentHashMap<>();
    private final Map<String, UUID> pairChannels = new ConcurrentHashMap<>();

    public void stashBinderLocation(UUID playerId, MachineLocation location) {
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(location, "location");
        binderStash.put(playerId, location);
    }

    public Optional<MachineLocation> binderStashOf(UUID playerId) {
        return Optional.ofNullable(binderStash.get(Objects.requireNonNull(playerId, "playerId")));
    }

    public void clearBinderStash(UUID playerId) {
        binderStash.remove(Objects.requireNonNull(playerId, "playerId"));
    }

    /** Sets {@code from} to transfer with {@code to} (upstream sneak-bind on second tesseract). */
    public boolean bind(MachineLocation from, MachineLocation to, UUID channelId) {
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        if (from.equals(to)) {
            return false;
        }
        Optional<String> fromDim = from.dimension();
        Optional<String> toDim = to.dimension();
        if (fromDim.isPresent() && toDim.isPresent() && !fromDim.get().equals(toDim.get())) {
            return false;
        }
        pairs.put(from.key(), to);
        pairChannels.put(from.key(), Objects.requireNonNull(channelId, "channelId"));
        return true;
    }

    public Optional<MachineLocation> pairTarget(MachineLocation from) {
        Objects.requireNonNull(from, "from");
        return Optional.ofNullable(pairs.get(from.key()));
    }

    public Optional<UUID> pairChannel(MachineLocation from) {
        return pairTarget(from).flatMap(ignored -> Optional.ofNullable(pairChannels.get(from.key())));
    }

    public List<MachineLocation> pairSources() {
        List<MachineLocation> result = new ArrayList<>();
        for (String key : pairs.keySet()) {
            result.add(MachineLocation.of(key));
        }
        return List.copyOf(result);
    }

    public void clearAt(MachineLocation location) {
        Objects.requireNonNull(location, "location");
        pairs.remove(location.key());
        pairChannels.remove(location.key());
        binderStash.entrySet().removeIf(e -> location.equals(e.getValue()));
        pairs.entrySet().removeIf(e -> location.equals(e.getValue()));
    }
}