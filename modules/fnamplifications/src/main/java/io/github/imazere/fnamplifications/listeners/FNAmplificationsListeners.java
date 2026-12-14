package io.github.imazere.fnamplifications.listeners;

import io.github.imazere.fnamplifications.tools.FnToolBehaviors;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact and handheld listeners for fnamplifications. */
public final class FNAmplificationsListeners {
    private FNAmplificationsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        FnToolBehaviors.register(listeners, guide);
    }
}