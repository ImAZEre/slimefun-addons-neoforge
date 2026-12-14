package io.github.imazere.fnamplifications.gameplay;

import java.util.Set;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Staffs verified against upstream cast behavior (expand from independent recheck). */
public final class FnStaffStrictParity {
    private static final Set<String> FULL = Set.of(
            "fn_staff_hellfire",
            "fn_staff_deepfreeze",
            "fn_staff_confusion",
            "fn_staff_gravity",
            "fn_staff_force",
            "fn_staff_healing",
            "fn_staff_invulnerability",
            "fn_staff_explosion",
            "fn_staff_fangs",
            "fn_staff_invi",
            "fn_staff_cobweb",
            "fn_staff_awareness",
            "fn_staff_locomotion");

    private FnStaffStrictParity() {}

    public static boolean isFull(SlimefunItemId id) {
        return FULL.contains(id.path());
    }
}