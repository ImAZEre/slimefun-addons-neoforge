package io.github.imazere.gastronomicon.listeners;

import java.util.UUID;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Registers item-use / block-interact listeners for Gastronomicon tools and machines.
 *
 * <p>Kitchen / harvest researches are gated through {@code guide().progress()}.
 */
public final class GastroListeners {
    private GastroListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onItemUse(
                Tools.CHEFS_HAT, ctx -> canUse(guide, ctx.playerId(), Tools.CHEFS_HAT));
        listeners.onItemUse(Tools.ROLLING_PIN, ctx -> true);
        listeners.onItemUse(Tools.BLENDER, ctx -> true);
        listeners.onItemUse(Tools.MORTAR_AND_PESTLE, ctx -> true);
        listeners.onItemUse(Tools.PEELER, ctx -> true);
        listeners.onItemUse(Tools.WHISK, ctx -> true);
        listeners.onItemUse(Tools.BAKING_TRAY, ctx -> true);
        listeners.onItemUse(Tools.FRYING_PAN, ctx -> true);

        listeners.onToolBreak(
                Tools.WOODEN_SICKLE, ctx -> canUse(guide, ctx.playerId(), Tools.WOODEN_SICKLE));
        listeners.onToolBreak(
                Tools.STEEL_SICKLE, ctx -> canUse(guide, ctx.playerId(), Tools.STEEL_SICKLE));
        listeners.onToolBreak(Tools.REINFORCED_SICKLE, ctx -> true);

        listeners.onBlockInteract(
                Machines.ELECTRIC_STOVE,
                ctx -> !canUse(guide, ctx.playerId(), Machines.ELECTRIC_STOVE));
        listeners.onBlockInteract(Machines.FERMENTER, ctx -> false);
        listeners.onBlockInteract(Machines.GRAIN_MILL, ctx -> false);
        listeners.onBlockInteract(
                Machines.ELECTRIC_KITCHEN,
                ctx -> !canUse(guide, ctx.playerId(), Machines.ELECTRIC_KITCHEN));
        listeners.onBlockInteract(Machines.CULINARY_WORKBENCH, ctx -> false);
        listeners.onBlockInteract(Machines.REFRIGERATOR, ctx -> false);
        listeners.onBlockInteract(Machines.MULTI_STOVE, ctx -> true);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
