package io.github.imazere.sfcalc.listeners;

import java.util.UUID;

import io.github.imazere.sfcalc.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for sfcalc; researched unlocks gated via guide progress. */
public final class SFCalcListeners {
    private SFCalcListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.RECIPE_ANALYZER, ctx -> !canUse(guide, ctx.playerId(), Machines.RECIPE_ANALYZER));
        listeners.onBlockInteract(
                Machines.COST_PROJECTOR, ctx -> !canUse(guide, ctx.playerId(), Machines.COST_PROJECTOR));
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
