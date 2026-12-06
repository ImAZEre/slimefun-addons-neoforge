package io.github.imazere.advancedtech.listeners;

import java.util.UUID;

import io.github.imazere.advancedtech.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for advancedtech; researched unlocks gated via guide progress. */
public final class AdvancedTechListeners {
    private AdvancedTechListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.ADVANCED_ASSEMBLER, ctx -> !canUse(guide, ctx.playerId(), Machines.ADVANCED_ASSEMBLER));
        listeners.onBlockInteract(
                Machines.MATTER_FABRICATOR, ctx -> !canUse(guide, ctx.playerId(), Machines.MATTER_FABRICATOR));
        listeners.onBlockInteract(Machines.QUANTUM_GENERATOR, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
