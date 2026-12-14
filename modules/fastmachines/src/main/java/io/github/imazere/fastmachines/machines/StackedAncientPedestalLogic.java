package io.github.imazere.fastmachines.machines;

import java.util.concurrent.atomic.AtomicInteger;

/** Logical use counter for stacked ancient pedestal → 4× ancient pedestal (upstream ItemUseHandler). */
public final class StackedAncientPedestalLogic {
    private static final AtomicInteger CONVERSIONS = new AtomicInteger();

    private StackedAncientPedestalLogic() {}

    public static int conversions() {
        return CONVERSIONS.get();
    }

    public static void resetForTests() {
        CONVERSIONS.set(0);
    }

    public static boolean onUse() {
        CONVERSIONS.incrementAndGet();
        return true;
    }
}