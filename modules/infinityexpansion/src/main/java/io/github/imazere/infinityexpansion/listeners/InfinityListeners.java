package io.github.imazere.infinityexpansion.listeners;

import java.util.UUID;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.infinityexpansion.tools.IeGearBehaviors;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Registers item-use / tool-break / block-interact listeners for InfinityExpansion gear and key
 * machines. Researched items are gated through {@code guide().progress()}.
 */
public final class InfinityListeners {
    private InfinityListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        IeGearBehaviors.register(listeners);
        listeners.onItemUse(
                Gear.INFINITY_PICKAXE, ctx -> canUse(guide, ctx.playerId(), Gear.INFINITY_PICKAXE));
        listeners.onItemUse(Gear.INFINITY_AXE, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_SHOVEL, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_BLADE, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_BOW, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_SHIELD, ctx -> true);
        listeners.onItemUse(
                Gear.VEIN_MINER_RUNE, ctx -> canUse(guide, ctx.playerId(), Gear.VEIN_MINER_RUNE));
        listeners.onItemUse(Gear.INFINITY_MATRIX, ctx -> true);

        listeners.onToolBreak(
                Gear.INFINITY_PICKAXE, ctx -> canUse(guide, ctx.playerId(), Gear.INFINITY_PICKAXE));
        listeners.onToolBreak(Gear.INFINITY_AXE, ctx -> true);
        listeners.onToolBreak(Gear.INFINITY_SHOVEL, ctx -> true);

        listeners.onBlockInteract(
                Machines.VOID_HARVESTER,
                ctx -> !canUse(guide, ctx.playerId(), Machines.VOID_HARVESTER));
        listeners.onBlockInteract(
                Generators.INFINITE_PANEL,
                ctx -> !canUse(guide, ctx.playerId(), Generators.INFINITE_PANEL));
        listeners.onBlockInteract(Machines.COBBLE_PRESS, ctx -> false);
        listeners.onBlockInteract(Quarries.BASIC_QUARRY, ctx -> false);
        listeners.onBlockInteract(Blocks.INFINITY_FORGE, ctx -> false);
        listeners.onBlockInteract(Storage.STORAGE_FORGE, ctx -> false);
        listeners.onBlockInteract(Storage.BASIC_STORAGE, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
