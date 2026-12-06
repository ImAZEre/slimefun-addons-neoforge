package io.github.imazere.foxymachines.ghost;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Tracks forcefield / altar gameplay ghost-block positions so {@code ghost_block_remover} can
 * clear them.
 *
 * <p>Dynamic {@code GHOST_BLOCK_*} catalog ids and {@code _UI_*} chest panes remain intentional
 * skips (cosmetic / ARR). This store only covers live gameplay ghosts placed by forcefield
 * engines.
 */
public final class GhostBlockStore {
    public record GhostBlock(MachineLocation location, SlimefunItemId hostId, String materialHint) {}

    private final Map<MachineLocation, GhostBlock> ghosts = new LinkedHashMap<>();

    public void place(MachineLocation location, SlimefunItemId hostId, String materialHint) {
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(hostId, "hostId");
        ghosts.put(
                location,
                new GhostBlock(location, hostId, materialHint == null ? "" : materialHint));
    }

    public boolean contains(MachineLocation location) {
        return ghosts.containsKey(Objects.requireNonNull(location, "location"));
    }

    public Optional<GhostBlock> get(MachineLocation location) {
        return Optional.ofNullable(ghosts.get(Objects.requireNonNull(location, "location")));
    }

    /** Removes a ghost at the target; returns true when one existed. */
    public boolean remove(MachineLocation location) {
        return ghosts.remove(Objects.requireNonNull(location, "location")) != null;
    }

    public int size() {
        return ghosts.size();
    }

    public Map<MachineLocation, GhostBlock> all() {
        return Collections.unmodifiableMap(ghosts);
    }

    public void clear() {
        ghosts.clear();
    }
}
