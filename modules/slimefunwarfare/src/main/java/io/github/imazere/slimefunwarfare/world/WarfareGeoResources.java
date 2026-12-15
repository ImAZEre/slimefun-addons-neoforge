package io.github.imazere.slimefunwarfare.world;

import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.RareEarths;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.geo.GeoResourceRegistry;

/** Upstream {@code Arsenic} / {@code Monazite} GEO resources for survival GEO miner extraction. */
public final class WarfareGeoResources {
    private WarfareGeoResources() {}

    public static void register(GeoResourceRegistry geo) {
        geo.register(new GeoResource(
                "arsenic",
                "Arsenic",
                Explosives.ARSENIC,
                1,
                true,
                1,
                5,
                0));
        geo.register(new GeoResource(
                "monazite",
                "Monazite",
                RareEarths.MONAZITE,
                3,
                true,
                4,
                0,
                0));
    }
}