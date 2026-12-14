package io.github.imazere.dynatech.world;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Survival BFS roots for DynaTech NULL-root materials (mob/world parity). */
public final class DynaSurvivalSources {
    private DynaSurvivalSources() {}

    public static Set<SlimefunItemId> forReachability() {
        Set<SlimefunItemId> sources = new HashSet<>();
        sources.add(Materials.GHOSTLY_ESSENCE);
        sources.add(Materials.VEX_GEM);
        sources.add(Materials.LIVINGROCK);
        sources.add(Materials.LIVINGWOOD);
        sources.add(Materials.LAVA_BOTTLE);
        sources.add(Materials.MILK_BOTTLE);
        sources.add(Materials.HONEY_BUCKET);
        sources.add(Materials.POTION_BUCKET);
        sources.add(Materials.BEE);
        sources.add(Materials.STARDUST_METEOR);
        return Set.copyOf(sources);
    }
}