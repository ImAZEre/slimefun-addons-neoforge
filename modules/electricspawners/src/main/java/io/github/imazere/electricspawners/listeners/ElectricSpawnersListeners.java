package io.github.imazere.electricspawners.listeners;

import java.util.UUID;

import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for electricspawners; researched unlocks gated via guide progress. */
public final class ElectricSpawnersListeners {
    private ElectricSpawnersListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.ELECTRIC_SPAWNER_ZOMBIE, ctx -> !canUse(guide, ctx.playerId(), Machines.ELECTRIC_SPAWNER_ZOMBIE));
        listeners.onBlockInteract(
                Machines.ELECTRIC_SPAWNER_SKELETON, ctx -> !canUse(guide, ctx.playerId(), Machines.ELECTRIC_SPAWNER_SKELETON));
        listeners.onBlockInteract(Machines.ELECTRIC_SPAWNER_COW, ctx -> false);
        listeners.onBlockInteract(Machines.ESSENCE_EXTRACTOR, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
