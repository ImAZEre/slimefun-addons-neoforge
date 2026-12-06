package io.github.imazere.worldeditslimefun.listeners;

import java.util.UUID;

import io.github.imazere.worldeditslimefun.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for worldeditslimefun; researched unlocks gated via guide progress. */
public final class WorldEditSlimefunListeners {
    private WorldEditSlimefunListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.SCHEMATIC_BINDER, ctx -> !canUse(guide, ctx.playerId(), Machines.SCHEMATIC_BINDER));
        listeners.onBlockInteract(
                Machines.REGION_SCANNER, ctx -> !canUse(guide, ctx.playerId(), Machines.REGION_SCANNER));
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
