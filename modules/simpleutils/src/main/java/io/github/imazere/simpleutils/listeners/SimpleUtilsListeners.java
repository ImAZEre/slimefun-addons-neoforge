package io.github.imazere.simpleutils.listeners;

import java.util.UUID;

import io.github.imazere.simpleutils.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for simpleutils; researched unlocks gated via guide progress. */
public final class SimpleUtilsListeners {
    private SimpleUtilsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.AUTO_CRAFTER, ctx -> !canUse(guide, ctx.playerId(), Machines.AUTO_CRAFTER));
        listeners.onBlockInteract(
                Machines.BLOCK_PLACER, ctx -> !canUse(guide, ctx.playerId(), Machines.BLOCK_PLACER));
        listeners.onBlockInteract(Machines.BLOCK_BREAKER, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
