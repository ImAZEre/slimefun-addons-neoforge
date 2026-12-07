package io.github.imazere.coloredenderchests.listeners;

import java.util.UUID;

import io.github.imazere.coloredenderchests.items.Machines;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Block-interact listeners for coloredenderchests.
 *
 * <p>Upstream {@code canOpen} always returns true (research gates crafting/guide, not open). Demo
 * first-slice chests keep a soft research gate; RGB matrix never cancels so menus open.
 */
public final class ColoredEnderChestsListeners {
    private ColoredEnderChestsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.WHITE_ENDER_CHEST, ctx -> !canUse(guide, ctx.playerId(), Machines.WHITE_ENDER_CHEST));
        listeners.onBlockInteract(
                Machines.RED_ENDER_CHEST, ctx -> !canUse(guide, ctx.playerId(), Machines.RED_ENDER_CHEST));
        listeners.onBlockInteract(Machines.BLUE_ENDER_CHEST, ctx -> false);
        listeners.onBlockInteract(Machines.GREEN_ENDER_CHEST, ctx -> false);
        listeners.onBlockInteract(Machines.ENDER_CHEST_LINKER, ctx -> false);

        // Representative upstream samples: never cancel (mirrors upstream canOpen → true).
        listeners.onBlockInteract(UpstreamColoredChests.SMALL_0_0_0, ctx -> false);
        listeners.onBlockInteract(UpstreamColoredChests.BIG_15_15_15, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
