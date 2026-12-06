package io.github.imazere.dynatech.listeners;

import java.util.Objects;

import io.github.imazere.dynatech.fluid.DynaFluidWiring;
import io.github.imazere.dynatech.guide.DynaResearchGating;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Registers item-use / block-interact listeners for DynaTech tools and key machines. Researched
 * items are gated through {@code guide().progress()}. Portable tanks touch {@link DynaFluidWiring}.
 */
public final class DynaListeners {
    private DynaListeners() {}

    public static void register(
            AddonListenerRegistry listeners, GuideIndex guide, DynaFluidWiring fluid) {
        Objects.requireNonNull(fluid, "fluid");
        listeners.onItemUse(Tools.ELECTRICAL_STIMULATOR, ctx -> true);
        listeners.onItemUse(Tools.ANGEL_GEM, ctx -> true);
        listeners.onItemUse(Tools.INVENTORY_FILTER, ctx -> true);
        listeners.onItemUse(Tools.PICNIC_BASKET, ctx -> true);
        listeners.onItemUse(Tools.SOUL_BOUND_PICNIC_BASKET, ctx -> true);
        listeners.onItemUse(Tools.DIMENSIONAL_HOME, ctx -> true);
        listeners.onItemUse(Tools.ITEM_BAND_HASTE, ctx -> true);
        listeners.onItemUse(Tools.ITEM_BAND_HEALTH, ctx -> true);
        listeners.onItemUse(
                Tools.TESSERACT_BINDER,
                ctx -> DynaResearchGating.canUse(guide, ctx.playerId(), Tools.TESSERACT_BINDER));
        listeners.onItemUse(Tools.FLUID_TANK, ctx -> {
            fluid.fillFluidTank(1_000L);
            return true;
        });
        listeners.onItemUse(Tools.LIQUID_TANK, ctx -> {
            fluid.fillLiquidTank(1_000L);
            return true;
        });

        listeners.onBlockInteract(
                Machines.GROWTH_CHAMBER,
                ctx -> DynaResearchGating.canUse(guide, ctx.playerId(), Machines.GROWTH_CHAMBER));
        listeners.onBlockInteract(
                Machines.GROWTH_CHAMBER_MK2,
                ctx -> DynaResearchGating.canUse(guide, ctx.playerId(), Machines.GROWTH_CHAMBER_MK2));
        listeners.onBlockInteract(Machines.MATERIAL_HIVE, ctx -> true);
        listeners.onBlockInteract(Machines.ORECHID, ctx -> true);
        listeners.onBlockInteract(
                Machines.TESSERACT,
                ctx -> DynaResearchGating.canUse(guide, ctx.playerId(), Machines.TESSERACT));
        listeners.onBlockInteract(Machines.WIRELESS_CHARGER, ctx -> true);
        listeners.onBlockInteract(
                Machines.HYDRO_TURBINE,
                ctx -> DynaResearchGating.canUse(guide, ctx.playerId(), Machines.HYDRO_TURBINE));
        listeners.onBlockInteract(
                Machines.WATER_MILL,
                ctx -> DynaResearchGating.canUse(guide, ctx.playerId(), Machines.WATER_MILL));
    }
}
