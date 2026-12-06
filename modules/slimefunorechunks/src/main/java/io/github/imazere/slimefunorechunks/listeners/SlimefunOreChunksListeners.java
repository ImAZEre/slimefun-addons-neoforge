package io.github.imazere.slimefunorechunks.listeners;

import java.util.UUID;

import io.github.imazere.slimefunorechunks.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for slimefunorechunks; researched unlocks gated via guide progress. */
public final class SlimefunOreChunksListeners {
    private SlimefunOreChunksListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.CHUNK_GRINDER, ctx -> !canUse(guide, ctx.playerId(), Machines.CHUNK_GRINDER));
        listeners.onBlockInteract(
                Machines.ORE_WASHER, ctx -> !canUse(guide, ctx.playerId(), Machines.ORE_WASHER));
        listeners.onBlockInteract(Machines.CHUNK_SIEVE, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
