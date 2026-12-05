package io.github.imazere.infinityexpansion.listeners;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers item-use / tool-break / block-interact listeners for InfinityExpansion gear and key
 * machines. World effects remain TODO; listeners claim events for wiring tests.
 */
public final class InfinityListeners {
    private InfinityListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onItemUse(Gear.INFINITY_PICKAXE, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_AXE, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_SHOVEL, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_BLADE, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_BOW, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_SHIELD, ctx -> true);
        listeners.onItemUse(Gear.VEIN_MINER_RUNE, ctx -> true);
        listeners.onItemUse(Gear.INFINITY_MATRIX, ctx -> true);

        listeners.onToolBreak(Gear.INFINITY_PICKAXE, ctx -> true);
        listeners.onToolBreak(Gear.INFINITY_AXE, ctx -> true);
        listeners.onToolBreak(Gear.INFINITY_SHOVEL, ctx -> true);

        listeners.onBlockInteract(Machines.VOID_HARVESTER, ctx -> true);
        listeners.onBlockInteract(Machines.COBBLE_PRESS, ctx -> true);
        listeners.onBlockInteract(Quarries.BASIC_QUARRY, ctx -> true);
        listeners.onBlockInteract(Blocks.INFINITY_FORGE, ctx -> true);
        listeners.onBlockInteract(Storage.STORAGE_FORGE, ctx -> true);
        listeners.onBlockInteract(Storage.BASIC_STORAGE, ctx -> true);
    }
}
