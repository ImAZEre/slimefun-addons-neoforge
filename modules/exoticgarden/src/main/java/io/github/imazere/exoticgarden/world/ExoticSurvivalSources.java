package io.github.imazere.exoticgarden.world;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Wild survival seeds for ExoticGarden obtainability probes (worldgen + grass drops). */
public final class ExoticSurvivalSources {
    private ExoticSurvivalSources() {}

    public static Set<SlimefunItemId> wildBootstrap() {
        Set<SlimefunItemId> ids = new HashSet<>();
        ids.addAll(Plants.ALL_BUSHES);
        ids.addAll(Trees.ALL_SAPLINGS);
        ids.addAll(Trees.ALL_FRUIT_BLOCKS);
        ids.addAll(MagicalPlants.ALL_PLANTS);
        ids.add(Tools.GRASS_SEEDS);
        return Set.copyOf(ids);
    }
}