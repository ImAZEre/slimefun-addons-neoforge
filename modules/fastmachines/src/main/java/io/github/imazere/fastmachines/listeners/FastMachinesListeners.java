package io.github.imazere.fastmachines.listeners;

import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for FastMachines machines. */
public final class FastMachinesListeners {
    private FastMachinesListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.FAST_FURNACE, ctx -> true);
        listeners.onBlockInteract(Machines.FAST_CRUSHER, ctx -> true);
        listeners.onBlockInteract(Machines.FAST_SMELTERY, ctx -> true);
        listeners.onBlockInteract(Machines.FAST_PRESS, ctx -> true);
    }
}
