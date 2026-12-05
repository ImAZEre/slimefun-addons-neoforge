package io.github.imazere.extratools.listeners;

import io.github.imazere.extratools.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for ExtraTools machines. */
public final class ExtraToolsListeners {
    private ExtraToolsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.TOOL_FORGE, ctx -> true);
    }
}
