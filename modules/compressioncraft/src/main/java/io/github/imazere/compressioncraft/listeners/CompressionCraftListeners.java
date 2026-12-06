package io.github.imazere.compressioncraft.listeners;

import java.util.UUID;

import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for compressioncraft; researched unlocks gated via guide progress. */
public final class CompressionCraftListeners {
    private CompressionCraftListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        // Cancel only when research is denied so MachineBlock menus still open when unlocked.
        listeners.onBlockInteract(
                Machines.COMPACTOR, ctx -> !canUse(guide, ctx.playerId(), Machines.COMPACTOR));
        listeners.onBlockInteract(
                Machines.DECOMPRESSOR, ctx -> !canUse(guide, ctx.playerId(), Machines.DECOMPRESSOR));
        listeners.onBlockInteract(Machines.AUTO_COMPRESSOR, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
