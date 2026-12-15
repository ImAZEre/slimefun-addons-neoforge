package io.github.imazere.slimefunwarfare.world;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Wild survival seeds for obtainability BFS (stone borax, GEO, slimefun core catalog). */
public final class WarfareSurvivalSources {
    private WarfareSurvivalSources() {}

    public static Set<SlimefunItemId> bootstrap(SlimefunApi api) {
        Set<SlimefunItemId> ids = new HashSet<>();
        ids.add(Components.BORAX);
        for (GeoResource resource : api.geo().all()) {
            if (resource.itemId().namespace().equals(SlimefunWarfare.MOD_ID)) {
                ids.add(resource.itemId());
            }
        }
        for (var item : api.items().all()) {
            SlimefunItemId id = item.getId();
            if ("slimefun".equals(id.namespace())) {
                ids.add(id);
            }
        }
        for (var ore : api.worldgen().ores()) {
            ids.add(ore.oreBlockId());
        }
        for (var structure : api.worldgen().structures()) {
            structure.placeBlockId().ifPresent(block -> ids.add(SlimefunItemId.parse(block)));
        }
        return Set.copyOf(ids);
    }
}