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
        return Optional.of(mapEntity(entityKind));
    }

    static SlimefunItemId mapEntity(String kind) {
        String k = kind == null ? "" : kind.toLowerCase();
        if (k.contains("bee")) {
            return SupremeMobTech.MT_SimpleBee0;
        }
        if (k.contains("golem")) {
            return SupremeMobTech.MT_SimpleGolem0;
        }
        return SupremeMobTech.MT_SimpleZombie0;
    }
}