package io.github.imazere.supreme.world;

import java.util.LinkedHashSet;
import java.util.Set;

import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Bootstrap ids obtainable without Supreme crafting (vanilla + core Slimefun catalog). */
public final class SupremeSurvivalSources {
    private SupremeSurvivalSources() {}

    public static Set<SlimefunItemId> bootstrap(SlimefunApi api) {
        Set<SlimefunItemId> have = new LinkedHashSet<>();
        for (var item : api.items().all()) {
            SlimefunItemId id = item.getId();
            if ("slimefun".equals(id.namespace())) {
                have.add(id);
            }
        }
        for (var ore : api.worldgen().ores()) {
            have.add(ore.oreBlockId());
        }
        return have;
    }

    /** Simple mobtech from collector production, not NULL recipe seeds. */
    public static Set<SlimefunItemId> simpleMobTechFromCollection() {
        return Set.of(SupremeMobTech.MT_SimpleBee0, SupremeMobTech.MT_SimpleGolem0, SupremeMobTech.MT_SimpleZombie0);
    }
}