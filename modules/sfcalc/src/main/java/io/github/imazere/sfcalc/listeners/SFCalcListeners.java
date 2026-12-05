package io.github.imazere.sfcalc.listeners;

import io.github.imazere.sfcalc.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for SFCalc machines. */
public final class SFCalcListeners {
    private SFCalcListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.RECIPE_ANALYZER, ctx -> true);
        listeners.onBlockInteract(Machines.COST_PROJECTOR, ctx -> true);
    }
}
