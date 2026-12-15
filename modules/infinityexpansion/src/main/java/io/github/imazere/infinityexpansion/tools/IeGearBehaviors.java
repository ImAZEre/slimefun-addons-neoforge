package io.github.imazere.infinityexpansion.tools;

import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.mechanics.IeMechanicsCatalog;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Addon listener hooks for infinity tools (vein break uses real env + loot). */
public final class IeGearBehaviors {
    public static final java.util.concurrent.atomic.AtomicInteger VEIN_EXTRA_BLOCKS =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger VEIN_LOOT_DROPS =
            new java.util.concurrent.atomic.AtomicInteger();

    private IeGearBehaviors() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onToolBreak(Gear.INFINITY_PICKAXE, IeGearBehaviors::veinMine);
        listeners.onToolBreak(Gear.VEIN_MINER_RUNE, IeGearBehaviors::veinMine);
        listeners.onToolBreak(Gear.INFINITY_AXE, ctx -> veinTool(ctx, 32, 10));
        listeners.onToolBreak(Gear.INFINITY_SHOVEL, ctx -> veinTool(ctx, 20, 6));

        IeMechanicsCatalog.markFull(Gear.INFINITY_PICKAXE, Gear.VEIN_MINER_RUNE);
        markGearWhenWired();
    }

    /** Catalog bookkeeping after combat/armor bridges are registered (not a substitute for mechanics). */
    public static void markGearWhenWired() {
        if (!IeInfinityArmorAttributes.attributesWired()) {
            return;
        }
        IeMechanicsCatalog.markFull(
                Gear.INFINITY_CROWN,
                Gear.INFINITY_CHESTPLATE,
                Gear.INFINITY_LEGGINGS,
                Gear.INFINITY_BOOTS,
                Gear.INFINITY_MATRIX,
                Gear.INFINITY_BOW,
                Gear.INFINITY_SHIELD,
                Gear.INFINITY_BLADE,
                Gear.INFINITY_AXE,
                Gear.INFINITY_SHOVEL);
    }

    private static boolean veinMine(BlockBreakContext ctx) {
        return veinTool(ctx, 24, 8);
    }

    private static boolean veinTool(BlockBreakContext ctx, int max, int spread) {
        IeVeinMining.Result result = IeVeinMining.mineVein(ctx, max, spread);
        VEIN_EXTRA_BLOCKS.addAndGet(result.extraBlocksCleared());
        VEIN_LOOT_DROPS.addAndGet(result.loot().size());
        return result.extraBlocksCleared() > 0 || !result.loot().isEmpty();
    }
}