package io.github.imazere.worldeditslimefun.listeners;

import io.github.imazere.worldeditslimefun.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for WorldEditSlimefun machines. */
public final class WorldEditSlimefunListeners {
    private WorldEditSlimefunListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.SCHEMATIC_BINDER, ctx -> true);
        listeners.onBlockInteract(Machines.REGION_SCANNER, ctx -> true);
    }
}
