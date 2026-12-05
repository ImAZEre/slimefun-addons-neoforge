package io.github.imazere.soundmuffler.listeners;

import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for SoundMuffler machines. */
public final class SoundMufflerListeners {
    private SoundMufflerListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.SOUND_MUFFLER, ctx -> true);
        listeners.onBlockInteract(Machines.AREA_MUFFLER, ctx -> true);
    }
}
