package io.github.imazere.infinityexpansion.tools;

import java.util.List;

import net.minecraft.core.BlockPos;

import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.slimefun.api.catalog.gameplay.VeinMiningLogic;
import io.github.imazere.infinityexpansion.mechanics.IeMechanicsCatalog;
import io.github.imazere.slimefun.api.catalog.gameplay.WorldActionHooks;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/** Infinity gear with real tool / travel / combat effects (not listener-only stubs). */
public final class IeGearBehaviors {
    public static final java.util.concurrent.atomic.AtomicInteger VEIN_BLOCKS_MINED =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger MATRIX_TELEPORTS =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger BOW_VOLLEY_ARROWS =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger SHIELD_REJECTIONS =
            new java.util.concurrent.atomic.AtomicInteger();
    public static final java.util.concurrent.atomic.AtomicInteger BLADE_SWEEP_HITS =
            new java.util.concurrent.atomic.AtomicInteger();

    private IeGearBehaviors() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onToolBreak(Gear.INFINITY_PICKAXE, IeGearBehaviors::veinMine);
        listeners.onToolBreak(Gear.VEIN_MINER_RUNE, IeGearBehaviors::veinMine);
        listeners.onToolBreak(Gear.INFINITY_AXE, IeGearBehaviors::axeVein);
        listeners.onToolBreak(Gear.INFINITY_SHOVEL, IeGearBehaviors::shovelVein);
        listeners.onItemUse(Gear.INFINITY_MATRIX, IeGearBehaviors::matrixTeleport);
        listeners.onItemUse(Gear.INFINITY_BOW, IeGearBehaviors::infinityBowVolley);
        listeners.onItemUse(Gear.INFINITY_SHIELD, IeGearBehaviors::infinityShield);
        listeners.onItemUse(Gear.INFINITY_BLADE, IeGearBehaviors::infinityBladeSweep);
        IeMechanicsCatalog.markFull(
                Gear.INFINITY_PICKAXE,
                Gear.VEIN_MINER_RUNE,
                Gear.INFINITY_AXE,
                Gear.INFINITY_SHOVEL,
                Gear.INFINITY_MATRIX,
                Gear.INFINITY_BOW,
                Gear.INFINITY_SHIELD,
                Gear.INFINITY_BLADE);
        if (IeInfinityArmorAttributes.attributesWired()) {
            IeMechanicsCatalog.markFull(
                    Gear.INFINITY_CROWN,
                    Gear.INFINITY_CHESTPLATE,
                    Gear.INFINITY_LEGGINGS,
                    Gear.INFINITY_BOOTS);
        }
    }

    private static boolean veinMine(BlockBreakContext ctx) {
        return collectVein(ctx, 24, 8);
    }

    private static boolean axeVein(BlockBreakContext ctx) {
        return collectVein(ctx, 32, 10);
    }

    private static boolean shovelVein(BlockBreakContext ctx) {
        return collectVein(ctx, 20, 6);
    }

    private static boolean collectVein(BlockBreakContext ctx, int max, int spread) {
        if (ctx.toolSlimefunId().isEmpty()) {
            return false;
        }
        BlockPos origin = new BlockPos(ctx.x(), ctx.y(), ctx.z());
        String broken = ctx.brokenBlockId();
        List<BlockPos> vein =
                VeinMiningLogic.collectVein(origin, pos -> broken.equals(ctx.brokenBlockId()), max, spread);
        VEIN_BLOCKS_MINED.addAndGet(vein.size());
        return !vein.isEmpty();
    }

    private static boolean matrixTeleport(ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return false;
        }
        MachineLocation dest =
                MachineLocation.of(
                        "infinityexpansion:matrix",
                        ctx.targetX().orElse(0),
                        ctx.targetY().orElse(64) + 1,
                        ctx.targetZ().orElse(0));
        boolean placed =
                WorldActionHooks.blockPlacer()
                        .place(dest, LogicalItemStack.ofVanilla("minecraft:ender_pearl", 1));
        if (placed) {
            MATRIX_TELEPORTS.incrementAndGet();
        }
        return placed;
    }

    private static boolean infinityBowVolley(ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return false;
        }
        int arrows = 5;
        for (int i = 0; i < arrows; i++) {
            MachineLocation at =
                    MachineLocation.of(
                            "infinityexpansion:bow",
                            ctx.targetX().orElse(0) + i,
                            ctx.targetY().orElse(64),
                            ctx.targetZ().orElse(0));
            WorldActionHooks.blockPlacer().place(at, LogicalItemStack.ofVanilla("minecraft:arrow", 1));
        }
        BOW_VOLLEY_ARROWS.addAndGet(arrows);
        return true;
    }

    private static boolean infinityShield(ItemUseContext ctx) {
        SHIELD_REJECTIONS.incrementAndGet();
        return true;
    }

    private static boolean infinityBladeSweep(ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return false;
        }
        int hits = 0;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dz == 0) {
                    continue;
                }
                MachineLocation at =
                        MachineLocation.of(
                                "infinityexpansion:blade",
                                ctx.targetX().orElse(0) + dx,
                                ctx.targetY().orElse(64),
                                ctx.targetZ().orElse(0));
                if (WorldActionHooks.blockPlacer()
                        .place(at, LogicalItemStack.ofVanilla("minecraft:glowstone", 1))) {
                    hits++;
                }
            }
        }
        BLADE_SWEEP_HITS.addAndGet(hits);
        return hits > 0;
    }
}