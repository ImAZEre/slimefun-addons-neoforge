package io.github.imazere.dynatech.listeners;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers item-use / block-interact listeners for DynaTech tools and key machines. World effects
 * remain TODO; listeners claim events for wiring tests.
 */
public final class DynaListeners {
    private DynaListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Tools.ELECTRICAL_STIMULATOR, ctx -> true);
        listeners.onItemUse(Tools.ANGEL_GEM, ctx -> true);
        listeners.onItemUse(Tools.INVENTORY_FILTER, ctx -> true);
        listeners.onItemUse(Tools.PICNIC_BASKET, ctx -> true);
        listeners.onItemUse(Tools.SOUL_BOUND_PICNIC_BASKET, ctx -> true);
        listeners.onItemUse(Tools.DIMENSIONAL_HOME, ctx -> true);
        listeners.onItemUse(Tools.ITEM_BAND_HASTE, ctx -> true);
        listeners.onItemUse(Tools.ITEM_BAND_HEALTH, ctx -> true);
        listeners.onItemUse(Tools.TESSERACT_BINDER, ctx -> true);
        listeners.onItemUse(Tools.FLUID_TANK, ctx -> true);
        listeners.onItemUse(Tools.LIQUID_TANK, ctx -> true);

        listeners.onBlockInteract(Machines.GROWTH_CHAMBER, ctx -> true);
        listeners.onBlockInteract(Machines.MATERIAL_HIVE, ctx -> true);
        listeners.onBlockInteract(Machines.ORECHID, ctx -> true);
        listeners.onBlockInteract(Machines.TESSERACT, ctx -> true);
        listeners.onBlockInteract(Machines.WIRELESS_CHARGER, ctx -> true);
    }
}
