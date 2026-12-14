package io.github.imazere.electricspawners.listeners;

import java.util.UUID;

import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners; upstream Powered Spawners research gates placement/use. */
public final class ElectricSpawnersListeners {
    private ElectricSpawnersListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        for (SlimefunItemId itemId : UpstreamSpawners.all()) {
            listeners.onBlockInteract(itemId, ctx -> !canUse(guide, ctx.playerId(), itemId));
        }
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}