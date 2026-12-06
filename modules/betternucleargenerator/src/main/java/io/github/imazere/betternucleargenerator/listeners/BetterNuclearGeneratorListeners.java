package io.github.imazere.betternucleargenerator.listeners;

import java.util.UUID;

import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for betternucleargenerator; researched unlocks gated via guide progress. */
public final class BetterNuclearGeneratorListeners {
    private BetterNuclearGeneratorListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.NUCLEAR_REACTOR, ctx -> !canUse(guide, ctx.playerId(), Machines.NUCLEAR_REACTOR));
        listeners.onBlockInteract(
                Machines.FUEL_ENRICHER, ctx -> !canUse(guide, ctx.playerId(), Machines.FUEL_ENRICHER));
        listeners.onBlockInteract(Machines.COOLANT_INJECTOR, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
