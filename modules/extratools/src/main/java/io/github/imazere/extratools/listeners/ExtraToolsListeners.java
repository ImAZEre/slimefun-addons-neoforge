package io.github.imazere.extratools.listeners;

import java.util.UUID;

import io.github.imazere.extratools.items.Machines;
import io.github.imazere.extratools.items.UpstreamMachines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for extratools; researched unlocks gated via guide progress. */
public final class ExtraToolsListeners {
    private ExtraToolsListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.TOOL_FORGE, ctx -> !canUse(guide, ctx.playerId(), Machines.TOOL_FORGE));
        listeners.onBlockInteract(
                UpstreamMachines.GOLD_TRANSMUTER,
                ctx -> !canUse(guide, ctx.playerId(), UpstreamMachines.GOLD_TRANSMUTER));
        listeners.onBlockInteract(
                UpstreamMachines.ELECTRIC_COMPOSTER,
                ctx -> !canUse(guide, ctx.playerId(), UpstreamMachines.ELECTRIC_COMPOSTER));
        listeners.onBlockInteract(
                UpstreamMachines.ELECTRIC_COMPOSTER_2,
                ctx -> !canUse(guide, ctx.playerId(), UpstreamMachines.ELECTRIC_COMPOSTER_2));
        listeners.onBlockInteract(
                UpstreamMachines.COBBLESTONE_GENERATOR,
                ctx -> !canUse(guide, ctx.playerId(), UpstreamMachines.COBBLESTONE_GENERATOR));
        listeners.onBlockInteract(
                UpstreamMachines.VAPORIZER, ctx -> !canUse(guide, ctx.playerId(), UpstreamMachines.VAPORIZER));
        listeners.onBlockInteract(
                UpstreamMachines.CONCRETE_FACTORY,
                ctx -> !canUse(guide, ctx.playerId(), UpstreamMachines.CONCRETE_FACTORY));
        listeners.onBlockInteract(
                UpstreamMachines.PULVERIZER, ctx -> !canUse(guide, ctx.playerId(), UpstreamMachines.PULVERIZER));
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}