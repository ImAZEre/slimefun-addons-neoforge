package io.github.imazere.fnamplifications.listeners;

import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for FNAmplifications machines. */
public final class FNAmplificationsListeners {
    private FNAmplificationsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.SCRAP_RECYCLER, ctx -> true);
        listeners.onBlockInteract(Machines.AMPLIFIER_STATION, ctx -> true);
        listeners.onBlockInteract(Machines.FAL_GENERATOR, ctx -> true);
    }
}
