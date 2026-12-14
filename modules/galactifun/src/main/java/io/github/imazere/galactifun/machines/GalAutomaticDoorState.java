package io.github.imazere.galactifun.machines;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;

/** Tracks door segments opened by automatic door machines. */
public final class GalAutomaticDoorState {
    private final Set<BlockPos> opened = ConcurrentHashMap.newKeySet();

    public void markOpened(BlockPos pos) {
        opened.add(pos.immutable());
    }

    public boolean isManaged(BlockPos pos) {
        return opened.contains(pos);
    }

    public void clearAt(BlockPos pos) {
        opened.remove(pos);
    }
}