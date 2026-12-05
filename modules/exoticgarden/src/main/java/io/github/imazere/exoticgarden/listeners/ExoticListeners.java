package io.github.imazere.exoticgarden.listeners;

import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers item-use / tool-break / block-interact listeners for ExoticGarden tools and bushes.
 * Harvest world effects remain TODO; listeners claim events for wiring tests.
 */
public final class ExoticListeners {
    private ExoticListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Tools.CROOK, ctx -> true);
        listeners.onItemUse(Tools.GRASS_SEEDS, ctx -> true);

        listeners.onToolBreak(Tools.CROOK, ctx -> true);

        listeners.onBlockInteract(Tools.KITCHEN, ctx -> true);
        listeners.onBlockInteract(Plants.GRAPE_BUSH, ctx -> true);
        listeners.onBlockInteract(Plants.STRAWBERRY_BUSH, ctx -> true);
        listeners.onBlockInteract(Plants.TOMATO_BUSH, ctx -> true);
        listeners.onBlockInteract(Plants.COWBERRY_BUSH, ctx -> true);

        listeners.onSlimefunBlockBreak(Plants.GRAPE_BUSH, ctx -> true);
        listeners.onSlimefunBlockBreak(Plants.BLUEBERRY_BUSH, ctx -> true);
    }
}
