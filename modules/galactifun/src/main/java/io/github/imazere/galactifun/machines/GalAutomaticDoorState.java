package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;

/** Tracks automatic door segments per machine origin. */
public final class GalAutomaticDoorState {
    private final Map<BlockPos, List<BlockPos>> retractedByOrigin = new ConcurrentHashMap<>();

    public void rememberRetracted(BlockPos origin, List<BlockPos> placed) {
        retractedByOrigin.put(origin.immutable(), List.copyOf(placed));
    }

    public List<BlockPos> retracted(BlockPos origin) {
        return retractedByOrigin.getOrDefault(origin, List.of());
    }

    public void clearRetracted(BlockPos origin) {
        retractedByOrigin.remove(origin);
    }
}