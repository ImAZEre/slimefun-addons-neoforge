package io.github.imazere.extratools.listeners;

import java.util.UUID;

import io.github.imazere.extratools.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for extratools; researched unlocks gated via guide progress. */
public final class ExtraToolsListeners {
    private ExtraToolsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.TOOL_FORGE, ctx -> !canUse(guide, ctx.playerId(), Machines.TOOL_FORGE));
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
