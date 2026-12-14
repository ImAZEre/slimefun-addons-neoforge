package io.github.imazere.galactifun.machines;

import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.Direction;

import io.github.imazere.slimefun.api.machine.MachineLocation;

public final class GalMachineFacingStore {
    private final ConcurrentHashMap<MachineLocation, Direction> facing = new ConcurrentHashMap<>();

    public Direction get(MachineLocation location) {
        return facing.getOrDefault(location, Direction.EAST);
    }

    public void set(MachineLocation location, Direction direction) {
        Direction horizontal = direction.getAxis().isVertical() ? Direction.EAST : direction;
        facing.put(location, horizontal);
    }
}
