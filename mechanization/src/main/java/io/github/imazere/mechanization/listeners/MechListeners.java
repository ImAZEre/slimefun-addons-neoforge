package io.github.imazere.mechanization.listeners;

import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Registers useful item-use / block-interact / tool-break listeners for Mechanization gadgets.
 *
 * <p>Researched items are gated through {@code guide().progress()}.
 */
public final class MechListeners {
    private MechListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onItemUse(Gadgets.DRILL, ctx -> true);
        listeners.onItemUse(Gadgets.EPAC, ctx -> true);
        listeners.onItemUse(Gadgets.JETPACK, ctx -> true);
        listeners.onItemUse(Gadgets.NIGHT_VISION_GOGGLES, ctx -> true);
        listeners.onItemUse(Gadgets.PORTABLE_BATTERY, ctx -> true);
        listeners.onItemUse(Materials.WRENCH, ctx -> true);
        listeners.onItemUse(Materials.MULTIMETER, ctx -> true);
        listeners.onItemUse(Materials.PIPE_WRENCH, ctx -> true);

        listeners.onToolBreak(Gadgets.DRILL, ctx -> true);

        listeners.onBlockInteract(Machines.TELEPORTER, ctx -> true);
        listeners.onBlockInteract(Machines.QUARRY, ctx -> true);
        listeners.onBlockInteract(Gadgets.TINKER_TABLE, ctx -> true);
        listeners.onBlockInteract(Gadgets.CHARGING_STATION, ctx -> true);
        listeners.onBlockInteract(
                Machines.SOLAR_PANEL, ctx -> canUse(guide, ctx.playerId(), Machines.SOLAR_PANEL));
        listeners.onBlockInteract(
                Machines.TIER1_BATTERY, ctx -> canUse(guide, ctx.playerId(), Machines.TIER1_BATTERY));
        listeners.onBlockInteract(
                Nuclear.REACTOR_CORE, ctx -> canUse(guide, ctx.playerId(), Nuclear.REACTOR_CORE));

        listeners.onSlimefunBlockBreak(
                Machines.TIER1_BATTERY, ctx -> canUse(guide, ctx.playerId(), Machines.TIER1_BATTERY));
        listeners.onSlimefunBlockBreak(Machines.TIER2_BATTERY, ctx -> true);
        listeners.onSlimefunBlockBreak(Machines.TIER3_BATTERY, ctx -> true);
    }

    private static boolean canUse(GuideIndex guide, java.util.UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
