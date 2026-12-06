package io.github.imazere.soundmuffler.listeners;

import java.util.UUID;

import io.github.imazere.soundmuffler.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for soundmuffler; researched unlocks gated via guide progress. */
public final class SoundMufflerListeners {
    private SoundMufflerListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.SOUND_MUFFLER, ctx -> !canUse(guide, ctx.playerId(), Machines.SOUND_MUFFLER));
        listeners.onBlockInteract(
                Machines.AREA_MUFFLER, ctx -> !canUse(guide, ctx.playerId(), Machines.AREA_MUFFLER));
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
