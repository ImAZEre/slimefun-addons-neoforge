package io.github.imazere.slimefunorechunks.listeners;

import io.github.imazere.slimefunorechunks.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for SlimefunOreChunks machines. */
public final class SlimefunOreChunksListeners {
    private SlimefunOreChunksListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.CHUNK_GRINDER, ctx -> true);
        listeners.onBlockInteract(Machines.ORE_WASHER, ctx -> true);
        listeners.onBlockInteract(Machines.CHUNK_SIEVE, ctx -> true);
    }
}
