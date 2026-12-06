package io.github.imazere.mechanization.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.worldgen.OreFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.WorldgenRegistry;

/**
 * Logical chunk-scan placer over {@link WorldgenRegistry} ore definitions.
 *
 * <p>Upstream Mechanization generates custom ores via chunk scans. NeoForge live placement goes
 * through {@code RegistryDrivenOreFeature}; this helper mirrors the scan bookkeeping for tests and
 * addon-side world hooks (vein attempts per chunk × registered definitions).
 */
public final class MechChunkOreScan {
    public record OrePlacement(SlimefunItemId oreId, int chunkX, int chunkZ, int x, int y, int z) {}

    private final WorldgenRegistry worldgen;
    private final List<OrePlacement> placements = new ArrayList<>();

    public MechChunkOreScan(WorldgenRegistry worldgen) {
        this.worldgen = Objects.requireNonNull(worldgen, "worldgen");
    }

    public List<OrePlacement> placements() {
        return Collections.unmodifiableList(placements);
    }

    public int placementCount() {
        return placements.size();
    }

    /**
     * Scans one chunk and records logical ore vein origins for every overworld definition.
     *
     * @return number of vein origins recorded
     */
    public int scanChunk(int chunkX, int chunkZ) {
        int before = placements.size();
        for (OreFeatureDefinition ore : worldgen.ores()) {
            if (!matchesOverworld(ore)) {
                continue;
            }
            int attempts = Math.max(1, ore.countPerChunk());
            for (int i = 0; i < attempts; i++) {
                if (ThreadLocalRandom.current().nextInt(4) == 0) {
                    // Sparse logical sample — not every attempt succeeds.
                    continue;
                }
                int x = (chunkX << 4) + ThreadLocalRandom.current().nextInt(16);
                int z = (chunkZ << 4) + ThreadLocalRandom.current().nextInt(16);
                int minY = ore.minY();
                int maxY = Math.max(minY, ore.maxY());
                int y = minY + ThreadLocalRandom.current().nextInt(maxY - minY + 1);
                placements.add(new OrePlacement(ore.id(), chunkX, chunkZ, x, y, z));
            }
        }
        return placements.size() - before;
    }

    /** Deterministic scan for unit tests (fixed vein per definition at chunk origin). */
    public int scanChunkDeterministic(int chunkX, int chunkZ) {
        int before = placements.size();
        for (OreFeatureDefinition ore : worldgen.ores()) {
            if (!matchesOverworld(ore)) {
                continue;
            }
            int x = chunkX << 4;
            int z = chunkZ << 4;
            int y = Math.max(ore.minY(), Math.min(ore.maxY(), 32));
            placements.add(new OrePlacement(ore.id(), chunkX, chunkZ, x, y, z));
        }
        return placements.size() - before;
    }

    private static boolean matchesOverworld(OreFeatureDefinition ore) {
        if (ore.dimensions().isEmpty()) {
            return true;
        }
        return ore.dimensions().contains("minecraft:overworld")
                || ore.dimensions().contains("overworld");
    }
}
