package io.github.imazere.transcendence.listeners;

import io.github.imazere.transcendence.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for TranscEndence machines. */
public final class TranscEndenceListeners {
    private TranscEndenceListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.VOID_COLLECTOR, ctx -> true);
        listeners.onBlockInteract(Machines.TRANSCENDENT_ALTAR, ctx -> true);
        listeners.onBlockInteract(Machines.HORIZON_GENERATOR, ctx -> true);
    }
}
