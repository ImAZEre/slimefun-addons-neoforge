package io.github.imazere.supreme.gameplay;

import java.util.Optional;

import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.SupremeMobTech;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Maps mob kills with collector tools to simple tier-0 mobtech outputs. */
public final class SupremeMobKillMapping {
    private SupremeMobKillMapping() {}

    public static boolean isCollectorTool(SlimefunItemId held) {
        return Materials.MOB_COLLECTOR_TOOL_I.equals(held)
                || Materials.MOB_COLLECTOR_TOOL_II.equals(held)
                || Materials.MOB_COLLECTOR_TOOL_III.equals(held);
    }

    /** {@code entityKind} is typically an entity type id such as {@code minecraft:zombie}. */
    public static Optional<SlimefunItemId> mobTechForKill(String entityKind, SlimefunItemId heldTool) {
        if (!isCollectorTool(heldTool)) {
            return Optional.empty();
        }
        SlimefunItemId mapped = mapEntity(entityKind);
        return mapped == null ? Optional.empty() : Optional.of(mapped);
    }

    static SlimefunItemId mapEntity(String kind) {
        if ("minecraft:bee".equals(kind)) {
            return SupremeMobTech.MT_SimpleBee0;
        }
        if ("minecraft:iron_golem".equals(kind)) {
            return SupremeMobTech.MT_SimpleGolem0;
        }
        if ("minecraft:zombie".equals(kind)) {
            return SupremeMobTech.MT_SimpleZombie0;
        }
        return null;
    }
}