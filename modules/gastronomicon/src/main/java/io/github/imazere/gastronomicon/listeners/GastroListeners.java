package io.github.imazere.gastronomicon.listeners;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers item-use / block-interact listeners for Gastronomicon tools and machines.
 *
 * <p>Harvest / hunger FX remain TODO; listeners claim events for wiring tests.
 */
public final class GastroListeners {
    private GastroListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Tools.ROLLING_PIN, ctx -> true);
        listeners.onItemUse(Tools.BLENDER, ctx -> true);
        listeners.onItemUse(Tools.MORTAR_AND_PESTLE, ctx -> true);
        listeners.onItemUse(Tools.PEELER, ctx -> true);
        listeners.onItemUse(Tools.WHISK, ctx -> true);
        listeners.onItemUse(Tools.BAKING_TRAY, ctx -> true);
        listeners.onItemUse(Tools.FRYING_PAN, ctx -> true);
        listeners.onItemUse(Tools.CHEFS_HAT, ctx -> true);

        listeners.onToolBreak(Tools.WOODEN_SICKLE, ctx -> true);
        listeners.onToolBreak(Tools.STEEL_SICKLE, ctx -> true);
        listeners.onToolBreak(Tools.REINFORCED_SICKLE, ctx -> true);

        listeners.onBlockInteract(Machines.ELECTRIC_STOVE, ctx -> true);
        listeners.onBlockInteract(Machines.FERMENTER, ctx -> true);
        listeners.onBlockInteract(Machines.GRAIN_MILL, ctx -> true);
        listeners.onBlockInteract(Machines.ELECTRIC_KITCHEN, ctx -> true);
        listeners.onBlockInteract(Machines.CULINARY_WORKBENCH, ctx -> true);
        listeners.onBlockInteract(Machines.REFRIGERATOR, ctx -> true);
        listeners.onBlockInteract(Machines.MULTI_STOVE, ctx -> true);
    }
}
