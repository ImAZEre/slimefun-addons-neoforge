package io.github.imazere.simpleutils.listeners;

import io.github.imazere.simpleutils.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for SimpleUtils machines. */
public final class SimpleUtilsListeners {
    private SimpleUtilsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.AUTO_CRAFTER, ctx -> true);
        listeners.onBlockInteract(Machines.BLOCK_PLACER, ctx -> true);
        listeners.onBlockInteract(Machines.BLOCK_BREAKER, ctx -> true);
    }
}
