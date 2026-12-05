package io.github.imazere.sfcalc.listeners;

import io.github.imazere.sfcalc.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for SFCalc machines. */
public final class SFCalcListeners {
    private SFCalcListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.RECIPE_ANALYZER, ctx -> true);
        listeners.onBlockInteract(Machines.COST_PROJECTOR, ctx -> true);
    }
}
