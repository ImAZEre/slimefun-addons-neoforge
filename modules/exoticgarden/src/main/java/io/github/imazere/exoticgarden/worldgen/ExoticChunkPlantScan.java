package io.github.imazere.exoticgarden.worldgen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.worldgen.PlantFeatureDefinition;
import io.github.imazere.slimefun.api.worldgen.WorldgenRegistry;

/**
 * Logical chunk-scan placer over ExoticGarden {@link PlantFeatureDefinition}s.
 *
 * <p>Live NeoForge placement uses biome modifiers; this helper mirrors plant bookkeeping for unit
 * tests and addon-side world hooks (one deterministic origin per overworld plant per chunk).
 */
public final class ExoticChunkPlantScan {
    public record PlantPlacement(SlimefunItemId plantId, int chunkX, int chunkZ, int x, int y, int z) {}

    private final WorldgenRegistry worldgen;
    private final List<PlantPlacement> placements = new ArrayList<>();

    public ExoticChunkPlantScan(WorldgenRegistry worldgen) {
        this.worldgen = Objects.requireNonNull(worldgen, "worldgen");
    }

    public List<PlantPlacement> placements() {
        return Collections.unmodifiableList(placements);
    }

    public int placementCount() {
        return placements.size();
    }

    /** Deterministic scan for unit tests (fixed plant origin at chunk corner, Y=64). */
    public int scanChunkDeterministic(int chunkX, int chunkZ) {
        int before = placements.size();
        for (PlantFeatureDefinition plant : worldgen.plants()) {
            if (!matchesOverworld(plant)) {
                continue;
            }
            int x = chunkX << 4;
            int z = chunkZ << 4;
            placements.add(new PlantPlacement(plant.id(), chunkX, chunkZ, x, 64, z));
        }
        return placements.size() - before;
    }

    private static boolean matchesOverworld(PlantFeatureDefinition plant) {
        if (plant.dimensions().isEmpty()) {
            return true;
        }
        return plant.dimensions().contains("minecraft:overworld")
                || plant.dimensions().contains("overworld");
    }
}
