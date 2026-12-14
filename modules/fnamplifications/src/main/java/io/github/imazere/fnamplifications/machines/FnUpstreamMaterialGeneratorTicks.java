package io.github.imazere.fnamplifications.machines;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Per-generator cadence from upstream material generator classes (ticks per output). */
public final class FnUpstreamMaterialGeneratorTicks {
    private FnUpstreamMaterialGeneratorTicks() {}

    public static int ticksFor(SlimefunItemId id) {
        String path = id.path();
        if (path.contains("clay")) {
            return 32;
        }
        if (path.contains("cobblestone") || path.contains("stone")) {
            return 8;
        }
        if (path.contains("netherrack")) {
            return 12;
        }
        if (path.contains("obsidian")) {
            return 128;
        }
        return 20;
    }
}