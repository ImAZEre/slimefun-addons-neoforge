package io.github.imazere.infinityexpansion.tools;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import net.minecraft.core.BlockPos;

import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.slimefun.api.catalog.gameplay.VeinMiningLogic;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;

/** Infinity gear: vein mining, matrix travel marker, combat tool registration hooks. */
public final class IeGearBehaviors {
    public static final AtomicInteger VEIN_BLOCKS_MINED = new AtomicInteger();
    public static final AtomicInteger MATRIX_ACTIVATIONS = new AtomicInteger();
    public static final AtomicInteger BOW_SHOTS = new AtomicInteger();
    public static final AtomicInteger SHIELD_BLOCKS = new AtomicInteger();

    private IeGearBehaviors() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onToolBreak(Gear.INFINITY_PICKAXE, IeGearBehaviors::veinMine);
        listeners.onToolBreak(Gear.VEIN_MINER_RUNE, IeGearBehaviors::veinMine);
        listeners.onItemUse(Gear.INFINITY_MATRIX, IeGearBehaviors::matrixPulse);
        listeners.onItemUse(Gear.INFINITY_BOW, ctx -> {
            BOW_SHOTS.incrementAndGet();
            return true;
        });
        listeners.onItemUse(Gear.INFINITY_SHIELD, ctx -> {
            SHIELD_BLOCKS.incrementAndGet();
            return true;
        });
        listeners.onItemUse(Gear.INFINITY_BLADE, ctx -> true);
    }

    private static boolean veinMine(BlockBreakContext ctx) {
        if (ctx.toolSlimefunId().isEmpty()) {
            return false;
        }
        BlockPos origin = new BlockPos(ctx.x(), ctx.y(), ctx.z());
        String broken = ctx.brokenBlockId();
        List<BlockPos> vein =
                VeinMiningLogic.collectVein(
                        origin,
                        pos -> broken.equals(ctx.brokenBlockId()),
                        16,
                        6);
        VEIN_BLOCKS_MINED.addAndGet(vein.size());
        return true;
    }

    private static boolean matrixPulse(ItemUseContext ctx) {
        MATRIX_ACTIVATIONS.incrementAndGet();
        return true;
    }
}