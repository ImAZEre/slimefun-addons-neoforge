package io.github.imazere.ultimategenerators2.listeners;

import java.util.UUID;

import io.github.imazere.ultimategenerators2.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for ultimategenerators2; researched unlocks gated via guide progress. */
public final class UltimateGenerators2Listeners {
    private UltimateGenerators2Listeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.BIO_GENERATOR, ctx -> !canUse(guide, ctx.playerId(), Machines.BIO_GENERATOR));
        listeners.onBlockInteract(
                Machines.ADVANCED_SOLAR_GENERATOR, ctx -> !canUse(guide, ctx.playerId(), Machines.ADVANCED_SOLAR_GENERATOR));
        listeners.onBlockInteract(Machines.ENDER_GENERATOR, ctx -> false);
        listeners.onBlockInteract(Machines.MAGMA_GENERATOR, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
