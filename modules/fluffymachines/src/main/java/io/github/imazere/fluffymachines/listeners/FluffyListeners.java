package io.github.imazere.fluffymachines.listeners;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers item-use / tool-break / block-interact listeners for FluffyMachines tools and key
 * machines. World effects remain TODO; listeners claim events for wiring tests.
 */
public final class FluffyListeners {
    private FluffyListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(ToolsAndMisc.WATERING_CAN, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.SCYTHE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.FLUFFY_WRENCH, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.PAXEL, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.UPGRADED_LUMBER_AXE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.WARP_PAD_CONFIGURATOR, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.CARGO_MANIPULATOR, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.HELICOPTER_HAT, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.FIREPROOF_RUNE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.DOLLY, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.SMALL_PORTABLE_CHARGER, ctx -> true);

        listeners.onToolBreak(ToolsAndMisc.SCYTHE, ctx -> true);
        listeners.onToolBreak(ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE, ctx -> true);
        listeners.onToolBreak(ToolsAndMisc.UPGRADED_LUMBER_AXE, ctx -> true);

        listeners.onBlockInteract(Machines.WARP_PAD, ctx -> true);
        listeners.onBlockInteract(Machines.ALTERNATE_ELEVATOR_PLATE, ctx -> true);
        listeners.onBlockInteract(Machines.MINI_FLUFFY_BARREL, ctx -> true);
        listeners.onBlockInteract(Machines.DUST_FABRICATOR, ctx -> true);
        listeners.onBlockInteract(Machines.CHARGING_BENCH, ctx -> true);
    }
}
