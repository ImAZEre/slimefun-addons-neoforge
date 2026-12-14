package io.github.imazere.galactifun.travel;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.inventory.LogicalItemStack;

/** Cargo stashed for an in-flight rocket trip (upstream rocket skull storage). */
public final class GalRocketCargoStore {
    private final ConcurrentHashMap<UUID, List<LogicalItemStack>> cargoByPlayer = new ConcurrentHashMap<>();

    public void stash(UUID playerId, List<LogicalItemStack> stacks) {
        cargoByPlayer.put(playerId, new ArrayList<>(stacks));
    }

    public List<LogicalItemStack> take(UUID playerId) {
        List<LogicalItemStack> removed = cargoByPlayer.remove(playerId);
        return removed == null ? List.of() : List.copyOf(removed);
    }
}