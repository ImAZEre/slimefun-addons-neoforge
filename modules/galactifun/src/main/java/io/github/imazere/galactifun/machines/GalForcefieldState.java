package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;

/** Tracks light-block forcefield segments per generator origin. */
public final class GalForcefieldState {
    private final Map<BlockPos, Field> fields = new ConcurrentHashMap<>();

    public void setActive(BlockPos origin, boolean active, List<BlockPos> lights) {
        fields.put(origin.immutable(), new Field(active, List.copyOf(lights)));
    }

    public boolean isActive(BlockPos origin) {
        Field field = fields.get(origin);
        return field != null && field.active();
    }

    public List<BlockPos> lights(BlockPos origin) {
        Field field = fields.get(origin);
        return field == null ? List.of() : field.lights();
    }

    public void clear(BlockPos origin) {
        fields.remove(origin);
    }

    private record Field(boolean active, List<BlockPos> lights) {}
}