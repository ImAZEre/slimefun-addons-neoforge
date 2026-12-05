package io.github.imazere.ultimategenerators2.listeners;

import io.github.imazere.ultimategenerators2.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for UltimateGenerators2 machines. */
public final class UltimateGenerators2Listeners {
    private UltimateGenerators2Listeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.BIO_GENERATOR, ctx -> true);
        listeners.onBlockInteract(Machines.ADVANCED_SOLAR_GENERATOR, ctx -> true);
        listeners.onBlockInteract(Machines.ENDER_GENERATOR, ctx -> true);
        listeners.onBlockInteract(Machines.MAGMA_GENERATOR, ctx -> true);
    }
}
