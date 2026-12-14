package io.github.imazere.exoticgarden.world;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.exoticgarden.worldgen.ExoticWorldgenWiring;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Wild survival seeds for obtainability probes (worldgen, grass-break drops — no blind id fiction). */
public final class ExoticSurvivalSources {
    private ExoticSurvivalSources() {}

    public static Set<SlimefunItemId> wildBootstrap() {
        Set<SlimefunItemId> ids = new HashSet<>();
        ids.addAll(ExoticWorldgenWiring.worldPlantIds());
        ids.addAll(EgBreakingGrassLoot.allDropIds());
        return Set.copyOf(ids);
    }
}