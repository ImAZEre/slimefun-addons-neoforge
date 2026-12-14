package io.github.imazere.gastronomicon.listeners;

import java.util.UUID;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Research gates for machine GUIs. Gameplay for food, harvest, and planting lives in
 * {@link io.github.imazere.gastronomicon.bridge.GastroGameEvents}.
 */
public final class GastroListeners {
    private GastroListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onItemUse(
                Tools.CHEFS_HAT, ctx -> canUse(guide, ctx.playerId(), Tools.CHEFS_HAT));

        listeners.onBlockInteract(
                Machines.ELECTRIC_STOVE,
                ctx -> !canUse(guide, ctx.playerId(), Machines.ELECTRIC_STOVE));
        listeners.onBlockInteract(
                Machines.FERMENTER,
                ctx -> !canUse(guide, ctx.playerId(), Machines.FERMENTER));
        listeners.onBlockInteract(
                Machines.GRAIN_MILL,
                ctx -> !canUse(guide, ctx.playerId(), Machines.GRAIN_MILL));
        listeners.onBlockInteract(
                Machines.ELECTRIC_KITCHEN,
                ctx -> !canUse(guide, ctx.playerId(), Machines.ELECTRIC_KITCHEN));
        listeners.onBlockInteract(
                Machines.CULINARY_WORKBENCH,
                ctx -> !canUse(guide, ctx.playerId(), Machines.CULINARY_WORKBENCH));
        listeners.onBlockInteract(
                Machines.REFRIGERATOR,
                ctx -> !canUse(guide, ctx.playerId(), Machines.REFRIGERATOR));
        listeners.onBlockInteract(
                Machines.FISHING_NET,
                ctx -> !canUse(guide, ctx.playerId(), Machines.FISHING_NET));
        listeners.onBlockInteract(
                Machines.HUNTING_TRAP,
                ctx -> !canUse(guide, ctx.playerId(), Machines.HUNTING_TRAP));
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}