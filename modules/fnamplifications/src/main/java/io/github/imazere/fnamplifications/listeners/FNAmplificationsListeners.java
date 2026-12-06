package io.github.imazere.fnamplifications.listeners;

import java.util.UUID;

import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for fnamplifications; researched unlocks gated via guide progress. */
public final class FNAmplificationsListeners {
    private FNAmplificationsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.SCRAP_RECYCLER, ctx -> !canUse(guide, ctx.playerId(), Machines.SCRAP_RECYCLER));
        listeners.onBlockInteract(
                Machines.AMPLIFIER_STATION, ctx -> !canUse(guide, ctx.playerId(), Machines.AMPLIFIER_STATION));
        listeners.onBlockInteract(Machines.FAL_GENERATOR, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
