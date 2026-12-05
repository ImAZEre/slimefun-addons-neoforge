package io.github.imazere.coloredenderchests.listeners;

import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for ColoredEnderChests machines. */
public final class ColoredEnderChestsListeners {
    private ColoredEnderChestsListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.WHITE_ENDER_CHEST, ctx -> true);
        listeners.onBlockInteract(Machines.RED_ENDER_CHEST, ctx -> true);
        listeners.onBlockInteract(Machines.BLUE_ENDER_CHEST, ctx -> true);
        listeners.onBlockInteract(Machines.GREEN_ENDER_CHEST, ctx -> true);
        listeners.onBlockInteract(Machines.ENDER_CHEST_LINKER, ctx -> true);
    }
}
