package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

public final class DummyRuntime {
    private static volatile boolean wired;

    private DummyRuntime() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Melee.DUMMY, ctx -> {
            wired = true;
            return true;
        });
        wired = true;
    }

    public static boolean isWired(AddonListenerRegistry listeners) {
        return wired;
    }
}