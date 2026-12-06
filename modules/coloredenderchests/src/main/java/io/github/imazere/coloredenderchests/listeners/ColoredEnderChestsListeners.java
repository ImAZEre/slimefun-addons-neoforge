package io.github.imazere.coloredenderchests.listeners;

import java.util.UUID;

import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for coloredenderchests; researched unlocks gated via guide progress. */
public final class ColoredEnderChestsListeners {
    private ColoredEnderChestsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        // Cancel only when research is denied so MachineBlock menus still open when unlocked.
        listeners.onBlockInteract(
                Machines.WHITE_ENDER_CHEST, ctx -> !canUse(guide, ctx.playerId(), Machines.WHITE_ENDER_CHEST));
        listeners.onBlockInteract(
                Machines.RED_ENDER_CHEST, ctx -> !canUse(guide, ctx.playerId(), Machines.RED_ENDER_CHEST));
        listeners.onBlockInteract(Machines.BLUE_ENDER_CHEST, ctx -> false);
        listeners.onBlockInteract(Machines.GREEN_ENDER_CHEST, ctx -> false);
        listeners.onBlockInteract(Machines.ENDER_CHEST_LINKER, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
