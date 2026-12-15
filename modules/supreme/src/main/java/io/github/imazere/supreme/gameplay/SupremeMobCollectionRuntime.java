package io.github.imazere.supreme.gameplay;

import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;

/** Mob collector tool + mob tech collector machine wiring for simple mobtech production. */
public final class SupremeMobCollectionRuntime {
    private static volatile boolean demonstrated;

    private SupremeMobCollectionRuntime() {}

    public static void markDemonstrated() {
        demonstrated = true;
    }

    public static boolean demonstrated() {
        return demonstrated;
    }

    public static boolean collectionWired(SlimefunApi api) {
        return demonstrated
                && api.items().contains(Materials.MOB_COLLECTOR_TOOL_I)
                && api.items().contains(Machines.MOB_TECH_COLLECTOR_MACHINE);
    }
}