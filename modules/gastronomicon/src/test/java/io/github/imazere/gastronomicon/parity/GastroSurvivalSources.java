package io.github.imazere.gastronomicon.parity;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;

import io.github.imazere.gastronomicon.items.GastroCrossAddonIds;
import io.github.imazere.gastronomicon.world.GastroObtainability;
import io.github.imazere.gastronomicon.world.GastroWildHarvestCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Survival seeds for reachability BFS (world drops + assumed Slimefun progression outputs). */
public final class GastroSurvivalSources {
    private GastroSurvivalSources() {}

    /** Wild world drops only (no cross-addon seeds, trap/net loot, or station JSON bootstrap). */
    public static Set<SlimefunItemId> forHonestReachability() {
        return Set.copyOf(GastroWildHarvestCatalog.allWorldDropIds());
    }

    public static Set<SlimefunItemId> forReachability() {
        Set<SlimefunItemId> sources = new HashSet<>(forHonestReachability());
        sources.addAll(GastroObtainability.workstationSlimefunLoot());
        sources.addAll(GastroStationParityBootstrap.ids());
        for (Field field : GastroCrossAddonIds.class.getFields()) {
            if (!Modifier.isStatic(field.getModifiers()) || field.getType() != SlimefunItemId.class) {
                continue;
            }
            try {
                SlimefunItemId id = (SlimefunItemId) field.get(null);
                if (id != null) {
                    sources.add(id);
                }
            } catch (IllegalAccessException ignored) {
                // skip
            }
        }
        return Set.copyOf(sources);
    }
}