package io.github.imazere.advancedtech.listeners;

import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for AdvancedTech machines. */
public final class AdvancedTechListeners {
    private AdvancedTechListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.ADVANCED_ASSEMBLER, ctx -> true);
        listeners.onBlockInteract(Machines.MATTER_FABRICATOR, ctx -> true);
        listeners.onBlockInteract(Machines.QUANTUM_GENERATOR, ctx -> true);
    }
}
