package io.github.imazere.mechanization.listeners;

import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers useful item-use / block-interact / tool-break listeners for Mechanization gadgets.
 *
 * <p>World effects (flight, mining speed, teleports) remain TODO until core bridges expose more
 * player/world mutation helpers; listeners currently claim the event for wiring tests.
 */
public final class MechListeners {
    private MechListeners() {}

    public static void register(AddonListenerRegistry listeners) {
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

        listeners.onSlimefunBlockBreak(Machines.TIER1_BATTERY, ctx -> true);
        listeners.onSlimefunBlockBreak(Machines.TIER2_BATTERY, ctx -> true);
        listeners.onSlimefunBlockBreak(Machines.TIER3_BATTERY, ctx -> true);
    }
}
