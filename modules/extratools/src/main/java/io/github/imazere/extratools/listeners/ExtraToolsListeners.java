package io.github.imazere.extratools.listeners;

import io.github.imazere.extratools.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for ExtraTools machines. */
public final class ExtraToolsListeners {
    private ExtraToolsListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.TOOL_FORGE, ctx -> true);
    }
}
