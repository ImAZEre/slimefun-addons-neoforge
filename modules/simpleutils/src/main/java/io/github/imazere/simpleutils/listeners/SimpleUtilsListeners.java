package io.github.imazere.simpleutils.listeners;

import io.github.imazere.simpleutils.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for SimpleUtils machines. */
public final class SimpleUtilsListeners {
    private SimpleUtilsListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.AUTO_CRAFTER, ctx -> true);
        listeners.onBlockInteract(Machines.BLOCK_PLACER, ctx -> true);
        listeners.onBlockInteract(Machines.BLOCK_BREAKER, ctx -> true);
    }
}
