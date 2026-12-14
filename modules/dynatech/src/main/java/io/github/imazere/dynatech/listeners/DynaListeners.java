package io.github.imazere.dynatech.listeners;

import io.github.imazere.dynatech.DynaTechRuntime;
import io.github.imazere.dynatech.guide.DynaResearchGating;
import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.tools.DynaToolBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Registers item-use / block-interact listeners for DynaTech tools and key machines. Researched
 * items are gated through {@code guide().progress()}. Portable tanks intentionally omit item-use
 * handlers so {@code Capabilities.Fluid.ITEM} transfer in {@code DynaPortableFluidEvents} is not
 * canceled by {@code AddonListenerGameEvents}.
 */
public final class DynaListeners {
    private DynaListeners() {}

    public static void register(SlimefunApi api, DynaTechRuntime runtime, GuideIndex guide) {
        DynaToolBehaviors.register(api, runtime, api.listeners(), guide);

        api.listeners().onBlockInteract(
                Machines.GROWTH_CHAMBER,
                ctx -> !DynaResearchGating.canUse(guide, ctx.playerId(), Machines.GROWTH_CHAMBER));
        api.listeners().onBlockInteract(
                Machines.GROWTH_CHAMBER_MK2,
                ctx -> !DynaResearchGating.canUse(guide, ctx.playerId(), Machines.GROWTH_CHAMBER_MK2));
        api.listeners().onBlockInteract(Machines.MATERIAL_HIVE, ctx -> false);
        api.listeners().onBlockInteract(Machines.ORECHID, ctx -> false);
        api.listeners().onBlockInteract(
                Machines.TESSERACT,
                ctx -> DynaResearchGating.canUse(guide, ctx.playerId(), Machines.TESSERACT));
        api.listeners().onBlockInteract(Machines.WIRELESS_CHARGER, ctx -> false);
        api.listeners().onBlockInteract(
                Machines.HYDRO_TURBINE,
                ctx -> !DynaResearchGating.canUse(guide, ctx.playerId(), Machines.HYDRO_TURBINE));
        api.listeners().onBlockInteract(
                Machines.WATER_MILL,
                ctx -> !DynaResearchGating.canUse(guide, ctx.playerId(), Machines.WATER_MILL));
    }
}