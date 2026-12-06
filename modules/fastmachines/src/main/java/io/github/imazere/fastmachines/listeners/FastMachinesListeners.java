package io.github.imazere.fastmachines.listeners;

import java.util.UUID;

import io.github.imazere.fastmachines.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for fastmachines; researched unlocks gated via guide progress. */
public final class FastMachinesListeners {
    private FastMachinesListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.FAST_FURNACE, ctx -> !canUse(guide, ctx.playerId(), Machines.FAST_FURNACE));
        listeners.onBlockInteract(
                Machines.FAST_CRUSHER, ctx -> !canUse(guide, ctx.playerId(), Machines.FAST_CRUSHER));
        listeners.onBlockInteract(Machines.FAST_SMELTERY, ctx -> false);
        listeners.onBlockInteract(Machines.FAST_PRESS, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
