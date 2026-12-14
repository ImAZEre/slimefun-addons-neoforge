package io.github.imazere.galactifun.atmosphere;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;

import io.github.imazere.galactifun.universe.GalAtmosphericEffect;

/** Upstream {@code ProtectionManager} block-scoped effect mitigation. */
public final class GalProtectionManager {
    private final ConcurrentHashMap<ProtectedPos, EnumMap<GalAtmosphericEffect, Integer>> protections =
            new ConcurrentHashMap<>();
    private final ConcurrentHashMap<ProtectedPos, Boolean> oxygenBlocks = new ConcurrentHashMap<>();

    public void clear() {
        protections.clear();
        oxygenBlocks.clear();
    }

    public void markOxygen(String dimensionId, Iterable<BlockPos> positions) {
        for (BlockPos pos : positions) {
            oxygenBlocks.put(new ProtectedPos(dimensionId, pos), true);
        }
    }

    public void apply(
            String dimensionId,
            BlockPos center,
            int radius,
            Map<GalAtmosphericEffect, Integer> levels,
            boolean sealsOxygen) {
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x * x + y * y + z * z > radius * radius) {
                        continue;
                    }
                    ProtectedPos pos = new ProtectedPos(dimensionId, center.offset(x, y, z));
                    if (sealsOxygen) {
                        oxygenBlocks.put(pos, true);
                    }
                    for (var entry : levels.entrySet()) {
                        protections
                                .computeIfAbsent(pos, ignored -> new EnumMap<>(GalAtmosphericEffect.class))
                                .merge(entry.getKey(), entry.getValue(), Integer::sum);
                    }
                }
            }
        }
    }

    public void applyBlocks(
            String dimensionId,
            Iterable<BlockPos> positions,
            Map<GalAtmosphericEffect, Integer> levels,
            boolean sealsOxygen) {
        for (BlockPos pos : positions) {
            ProtectedPos key = new ProtectedPos(dimensionId, pos);
            if (sealsOxygen) {
                oxygenBlocks.put(key, true);
            }
            for (var entry : levels.entrySet()) {
                protections
                        .computeIfAbsent(key, ignored -> new EnumMap<>(GalAtmosphericEffect.class))
                        .merge(entry.getKey(), entry.getValue(), Integer::sum);
            }
        }
    }

    public int protectionAt(String dimensionId, BlockPos pos, GalAtmosphericEffect effect) {
        EnumMap<GalAtmosphericEffect, Integer> map = protections.get(new ProtectedPos(dimensionId, pos));
        return map == null ? 0 : map.getOrDefault(effect, 0);
    }

    public boolean isOxygenBlock(String dimensionId, BlockPos pos) {
        return oxygenBlocks.containsKey(new ProtectedPos(dimensionId, pos));
    }

    private record ProtectedPos(String dimension, BlockPos pos) {}
}