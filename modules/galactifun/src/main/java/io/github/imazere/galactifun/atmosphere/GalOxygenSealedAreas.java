package io.github.imazere.galactifun.atmosphere;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/** Positions within sealed oxygen bubbles (upstream {@code ProtectionManager#isOxygenBlock}). */
public final class GalOxygenSealedAreas {
    private final Set<SealedPos> sealed = ConcurrentHashMap.newKeySet();

    public void clear() {
        sealed.clear();
    }

    public void sealAll(String dimensionId, Set<BlockPos> positions) {
        for (BlockPos pos : positions) {
            sealed.add(new SealedPos(dimensionId, pos));
        }
    }

    public void seal(ResourceKey<Level> dimension, BlockPos center, int radius) {
        seal(dimension.identifier().toString(), center, radius);
    }

    public void seal(String dimensionId, BlockPos center, int radius) {
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x * x + y * y + z * z <= radius * radius) {
                        sealed.add(new SealedPos(dimensionId, center.offset(x, y, z)));
                    }
                }
            }
        }
    }

    public boolean isSealed(String dimensionId, BlockPos pos) {
        return sealed.contains(new SealedPos(dimensionId, pos));
    }

    private record SealedPos(String dimension, BlockPos pos) {}
}