package io.github.imazere.fnamplifications.tools.staff;

import net.minecraft.world.item.ItemStack;

import io.github.imazere.fnamplifications.registry.FnModDataComponents;

public final class FnStaffUses {
    public static final int DEFAULT_MAX_USES = 10;

    private FnStaffUses() {}

    public static boolean tryConsumeUse(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        int left = stack.getOrDefault(FnModDataComponents.STAFF_USES_LEFT.get(), DEFAULT_MAX_USES);
        if (left <= 0) {
            return false;
        }
        left--;
        stack.set(FnModDataComponents.STAFF_USES_LEFT.get(), left);
        if (left <= 0) {
            stack.shrink(1);
        }
        return true;
    }

    public static void ensureUsesInitialized(ItemStack stack) {
        if (!stack.has(FnModDataComponents.STAFF_USES_LEFT.get())) {
            stack.set(FnModDataComponents.STAFF_USES_LEFT.get(), DEFAULT_MAX_USES);
        }
    }
}