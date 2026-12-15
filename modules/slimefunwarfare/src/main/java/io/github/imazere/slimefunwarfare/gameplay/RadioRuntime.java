package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

public final class RadioRuntime {
    private static volatile boolean wired;

    private RadioRuntime() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Components.RADIO, ctx -> {
            wired = true;
            return false;
        });
        wired = true;
    }

    public static boolean isWired(AddonListenerRegistry listeners) {
        return wired;
    }
}