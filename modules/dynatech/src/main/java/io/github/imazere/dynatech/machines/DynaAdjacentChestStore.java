package io.github.imazere.dynatech.machines;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Logical chest inventories beside machines (upgrade auto I/O). */
public final class DynaAdjacentChestStore {
    private final Map<String, BlockMenu> chests = new ConcurrentHashMap<>();

    public void bind(MachineLocation location, BlockMenu menu) {
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(menu, "menu");
        chests.put(location.key(), menu);
    }

    public Optional<BlockMenu> get(MachineLocation location) {
        return Optional.ofNullable(chests.get(location.key()));
    }

    public void clear(MachineLocation location) {
        chests.remove(location.key());
    }
}