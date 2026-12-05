package io.github.imazere.compressioncraft.listeners;

import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for CompressionCraft machines. */
public final class CompressionCraftListeners {
    private CompressionCraftListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.COMPACTOR, ctx -> true);
        listeners.onBlockInteract(Machines.DECOMPRESSOR, ctx -> true);
        listeners.onBlockInteract(Machines.AUTO_COMPRESSOR, ctx -> true);
    }
}
