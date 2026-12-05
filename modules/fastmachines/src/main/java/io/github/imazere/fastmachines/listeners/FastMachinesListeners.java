package io.github.imazere.fastmachines.listeners;

import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for FastMachines machines. */
public final class FastMachinesListeners {
    private FastMachinesListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.FAST_FURNACE, ctx -> true);
        listeners.onBlockInteract(Machines.FAST_CRUSHER, ctx -> true);
        listeners.onBlockInteract(Machines.FAST_SMELTERY, ctx -> true);
        listeners.onBlockInteract(Machines.FAST_PRESS, ctx -> true);
    }
}
