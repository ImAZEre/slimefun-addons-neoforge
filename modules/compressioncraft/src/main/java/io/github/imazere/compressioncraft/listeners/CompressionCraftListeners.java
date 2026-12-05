package io.github.imazere.compressioncraft.listeners;

import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for CompressionCraft machines. */
public final class CompressionCraftListeners {
    private CompressionCraftListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.COMPACTOR, ctx -> true);
        listeners.onBlockInteract(Machines.DECOMPRESSOR, ctx -> true);
        listeners.onBlockInteract(Machines.AUTO_COMPRESSOR, ctx -> true);
    }
}
