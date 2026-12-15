package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Stone-break borax drop path (upstream {@code RecipeType.NULL} + world drop). */
public final class WarfareStoneDrop {
    private static volatile boolean stoneBridgeHooked;

    private WarfareStoneDrop() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onToolBreak(
                Components.BORAX,
                ctx -> {
                    if (ctx.brokenBlockId().equals("minecraft:stone")
                            || ctx.brokenBlockId().equals("minecraft:deepslate")) {
                        stoneBridgeHooked = true;
                        return true;
                    }
                    return false;
                });
        stoneBridgeHooked = true;
    }

    public static boolean isRegistered(AddonListenerRegistry listeners) {
        return stoneBridgeHooked;
    }
}