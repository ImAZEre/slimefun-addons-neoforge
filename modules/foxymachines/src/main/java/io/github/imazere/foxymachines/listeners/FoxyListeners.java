package io.github.imazere.foxymachines.listeners;

import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers item-use / block-interact listeners for FoxyMachines gear, tools, and machines.
 *
 * <p>Combat FX and forcefields remain TODO; listeners claim events for wiring tests.
 */
public final class FoxyListeners {
    private FoxyListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Gear.CURSED_SWORD, ctx -> true);
        listeners.onItemUse(Gear.CELESTIAL_SWORD, ctx -> true);
        listeners.onItemUse(Gear.ELUCIDATOR, ctx -> true);
        listeners.onItemUse(Gear.HEALING_BOW, ctx -> true);
        listeners.onItemUse(Gear.ACRI_ARCUM, ctx -> true);

        listeners.onItemUse(Tools.ELECTRIC_WIND_STAFF, ctx -> true);
        listeners.onItemUse(Tools.ELECTRIC_FIRE_STAFF, ctx -> true);
        listeners.onItemUse(Tools.ELECTRIC_FIRE_STAFF_II, ctx -> true);
        listeners.onItemUse(Tools.POSEIDONS_FISHING_ROD, ctx -> true);
        listeners.onItemUse(Tools.REMOTE_CONTROLLER, ctx -> true);
        listeners.onItemUse(Tools.FILL_WAND, ctx -> true);
        listeners.onItemUse(Tools.SPONGE_WAND, ctx -> true);
        listeners.onItemUse(Tools.GHOST_BLOCK_REMOVER, ctx -> true);

        listeners.onToolBreak(Gear.CURSED_SWORD, ctx -> true);
        listeners.onToolBreak(Gear.ELUCIDATOR, ctx -> true);
        listeners.onToolBreak(Tools.BERRY_BUSH_TRIMMER, ctx -> true);

        listeners.onBlockInteract(Machines.ELECTRIC_FURNACE, ctx -> true);
        listeners.onBlockInteract(Machines.IMPROVEMENT_CHAMBER, ctx -> true);
        listeners.onBlockInteract(Machines.ELECTRIC_GOLD_REFINERY, ctx -> true);
        listeners.onBlockInteract(Machines.POTION_MIXER, ctx -> true);
        listeners.onBlockInteract(Machines.IMPROVEMENT_FORGE, ctx -> true);
        listeners.onBlockInteract(Machines.FORCEFIELD_ENGINE, ctx -> true);
        listeners.onBlockInteract(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE, ctx -> true);
    }
}
