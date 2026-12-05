package io.github.imazere.fluffymachines.listeners;

import java.util.UUID;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Registers item-use / tool-break / block-interact listeners for FluffyMachines tools and key
 * machines. Researched items are gated through {@code guide().progress()}.
 */
public final class FluffyListeners {
    private FluffyListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onItemUse(
                ToolsAndMisc.WATERING_CAN,
                ctx -> canUse(guide, ctx.playerId(), ToolsAndMisc.WATERING_CAN));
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
        listeners.onBlockInteract(
                Machines.GENERATOR_CORE, ctx -> canUse(guide, ctx.playerId(), Machines.GENERATOR_CORE));
        listeners.onBlockInteract(
                Machines.AUTO_CRAFTING_TABLE,
                ctx -> canUse(guide, ctx.playerId(), Machines.AUTO_CRAFTING_TABLE));
        listeners.onBlockInteract(
                Machines.SMART_FACTORY, ctx -> canUse(guide, ctx.playerId(), Machines.SMART_FACTORY));
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
