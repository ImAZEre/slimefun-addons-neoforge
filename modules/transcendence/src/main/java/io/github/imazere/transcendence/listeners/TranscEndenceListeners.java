package io.github.imazere.transcendence.listeners;

import java.util.UUID;

import io.github.imazere.transcendence.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for transcendence; researched unlocks gated via guide progress. */
public final class TranscEndenceListeners {
    private TranscEndenceListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.VOID_COLLECTOR, ctx -> !canUse(guide, ctx.playerId(), Machines.VOID_COLLECTOR));
        listeners.onBlockInteract(
                Machines.TRANSCENDENT_ALTAR, ctx -> !canUse(guide, ctx.playerId(), Machines.TRANSCENDENT_ALTAR));
        listeners.onBlockInteract(Machines.HORIZON_GENERATOR, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
