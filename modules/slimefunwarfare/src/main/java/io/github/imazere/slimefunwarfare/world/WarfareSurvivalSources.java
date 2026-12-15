package io.github.imazere.slimefunwarfare.world;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.geo.GeoResourceRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Wild survival seeds for obtainability BFS (stone borax, GEO outputs — no synthetic fiction). */
public final class WarfareSurvivalSources {
    private WarfareSurvivalSources() {}

    public static Set<SlimefunItemId> bootstrap(GeoResourceRegistry geo) {
        Set<SlimefunItemId> ids = new HashSet<>();
        ids.add(Components.BORAX);
        for (GeoResource resource : geo.all()) {
            if (resource.itemId().namespace().equals("slimefunwarfare")) {
                ids.add(resource.itemId());
            }
        }
        return Set.copyOf(ids);
    }
}