package io.github.imazere.infinityexpansion.tools;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Logical sweep around a center point for infinity blade AOE. */
public final class IeInfinityBladeSweep {
    private static final double RADIUS = 2.5;
    private static volatile java.util.function.Predicate<UUID> damageActor = id -> true;

    private IeInfinityBladeSweep() {}

    public static void installDamageActor(java.util.function.Predicate<UUID> actor) {
        damageActor = actor == null ? id -> true : actor;
    }

    /** Entity ids within box around center (test-friendly pure helper). */
    public static List<UUID> entitiesInBox(
            Vec3 center, List<Vec3> entityPositions, List<UUID> entityIds) {
        if (entityPositions.size() != entityIds.size()) {
            return List.of();
        }
        AABB box = new AABB(
                        center.x - RADIUS,
                        center.y - 1.0,
                        center.z - RADIUS,
                        center.x + RADIUS,
                        center.y + 2.0,
                        center.z + RADIUS);
        List<UUID> hits = new ArrayList<>();
        for (int i = 0; i < entityPositions.size(); i++) {
            Vec3 pos = entityPositions.get(i);
            if (box.contains(pos) && damageActor.test(entityIds.get(i))) {
                hits.add(entityIds.get(i));
            }
        }
        return hits;
    }
}