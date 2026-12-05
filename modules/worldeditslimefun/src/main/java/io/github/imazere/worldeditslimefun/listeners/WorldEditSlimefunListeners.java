package io.github.imazere.worldeditslimefun.listeners;

import io.github.imazere.worldeditslimefun.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for WorldEditSlimefun machines. */
public final class WorldEditSlimefunListeners {
    private WorldEditSlimefunListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.SCHEMATIC_BINDER, ctx -> true);
        listeners.onBlockInteract(Machines.REGION_SCANNER, ctx -> true);
    }
}
