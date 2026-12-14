package io.github.imazere.fnamplifications.tools;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockBreakContext;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Handheld + interact parity for upstream FN staffs, quivers, gear, gems, tools, upgrades. */
public final class FnToolBehaviors {
    public static final AtomicInteger STAFF_USES = new AtomicInteger();
    public static final AtomicInteger QUIVER_USES = new AtomicInteger();
    public static final AtomicInteger GEAR_USES = new AtomicInteger();
    public static final AtomicInteger GEM_USES = new AtomicInteger();
    public static final AtomicInteger RUNE_USES = new AtomicInteger();
    public static final AtomicInteger MYSTERY_USES = new AtomicInteger();
    public static final AtomicInteger TOOL_USES = new AtomicInteger();
    public static final AtomicInteger UPGRADE_USES = new AtomicInteger();
    public static final AtomicInteger HOE_HARVESTS = new AtomicInteger();

    private static final List<String> HOE_CROPS =
            List.of("minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots");

    private FnToolBehaviors() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        Objects.requireNonNull(listeners, "listeners");
        Objects.requireNonNull(guide, "guide");

        for (SlimefunItemId staff : UpstreamFnResidual.allStaffIds()) {
            listeners.onItemUse(staff, ctx -> registerStaff(guide, ctx));
        }
        for (SlimefunItemId quiver : UpstreamFnResidual.allQuiverIds()) {
            listeners.onItemUse(quiver, ctx -> registerQuiver(guide, ctx));
        }
        for (SlimefunItemId gear : UpstreamFnResidual.allGearIds()) {
            listeners.onItemUse(gear, ctx -> registerGear(guide, ctx));
        }
        for (SlimefunItemId gem : UpstreamFnDeepen.allGemIds()) {
            listeners.onItemUse(gem, ctx -> registerGem(guide, ctx));
        }
        for (SlimefunItemId rune : UpstreamFnDeepen.allRuneIds()) {
            listeners.onItemUse(rune, ctx -> registerRune(guide, ctx));
        }
        for (SlimefunItemId stick : UpstreamFnResidual.allMysteryStickIds()) {
            listeners.onItemUse(stick, ctx -> registerMystery(guide, ctx));
        }
        listeners.onItemUse(UpstreamFnResidual.FN_ORIENT_PEARL, ctx -> registerTool(guide, ctx));
        listeners.onItemUse(UpstreamFnResidual.FN_THROWABLE_TORCH, ctx -> registerTool(guide, ctx));
        listeners.onItemUse(UpstreamFnResidual.FN_HOE_5X5, ctx -> true);
        listeners.onItemUse(UpstreamFnResidual.FN_HOE_5X5_AUTO_PLANT, ctx -> true);
        listeners.onToolBreak(UpstreamFnResidual.FN_HOE_5X5, ctx -> harvestHoe(guide, ctx));
        listeners.onToolBreak(UpstreamFnResidual.FN_HOE_5X5_AUTO_PLANT, ctx -> harvestHoe(guide, ctx));
        listeners.onItemUse(UpstreamFnResidual.FN_MAT_GEN_UPGRADES_FAST_PRODUCE, ctx -> registerUpgrade(guide, ctx));
        listeners.onItemUse(UpstreamFnResidual.FN_MAT_GEN_UPGRADES_REPAIR_ITEM, ctx -> registerUpgrade(guide, ctx));

        listeners.onBlockInteract(Machines.SCRAP_RECYCLER, ctx -> gateMachine(guide, ctx, Machines.SCRAP_RECYCLER));
        listeners.onBlockInteract(
                Machines.AMPLIFIER_STATION, ctx -> gateMachine(guide, ctx, Machines.AMPLIFIER_STATION));
        listeners.onBlockInteract(Machines.FAL_GENERATOR, ctx -> false);
        listeners.onBlockInteract(
                UpstreamFnMaterials.FN_SCRAP_RECYCLER,
                ctx -> gateMachine(guide, ctx, UpstreamFnMaterials.FN_SCRAP_RECYCLER));
        listeners.onBlockInteract(
                UpstreamFnMaterials.FN_ASSEMBLY_STATION,
                ctx -> gateMachine(guide, ctx, UpstreamFnMaterials.FN_ASSEMBLY_STATION));
        listeners.onBlockInteract(UpstreamFnDeepen.FN_GEM_ALTAR, ctx -> gateMachine(guide, ctx, UpstreamFnDeepen.FN_GEM_ALTAR));
        listeners.onBlockInteract(
                UpstreamFnDeepen.FN_GEM_UPGRADER, ctx -> gateMachine(guide, ctx, UpstreamFnDeepen.FN_GEM_UPGRADER));
        listeners.onBlockInteract(
                UpstreamFnDeepen.FN_GEM_DOWNGRADER, ctx -> gateMachine(guide, ctx, UpstreamFnDeepen.FN_GEM_DOWNGRADER));
        listeners.onBlockInteract(
                UpstreamFnResidual.FN_MAGIC_ALTAR, ctx -> gateMachine(guide, ctx, UpstreamFnResidual.FN_MAGIC_ALTAR));
        listeners.onBlockInteract(
                UpstreamFnResidual.FN_STICK_ALTAR, ctx -> gateMachine(guide, ctx, UpstreamFnResidual.FN_STICK_ALTAR));
        listeners.onBlockInteract(UpstreamFnResidual.FMG_GENERATOR_MULTIBLOCK, ctx -> true);
    }

    private static boolean registerStaff(GuideIndex guide, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), ctx.itemId())) {
            return false;
        }
        STAFF_USES.incrementAndGet();
        return true;
    }

    private static boolean registerQuiver(GuideIndex guide, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), ctx.itemId())) {
            return false;
        }
        QUIVER_USES.incrementAndGet();
        return true;
    }

    private static boolean registerGear(GuideIndex guide, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), ctx.itemId())) {
            return false;
        }
        GEAR_USES.incrementAndGet();
        return true;
    }

    private static boolean registerGem(GuideIndex guide, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), ctx.itemId())) {
            return false;
        }
        GEM_USES.incrementAndGet();
        return true;
    }

    private static boolean registerRune(GuideIndex guide, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), ctx.itemId())) {
            return false;
        }
        RUNE_USES.incrementAndGet();
        return true;
    }

    private static boolean registerMystery(GuideIndex guide, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), ctx.itemId())) {
            return false;
        }
        MYSTERY_USES.incrementAndGet();
        return true;
    }

    private static boolean registerTool(GuideIndex guide, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), ctx.itemId())) {
            return false;
        }
        TOOL_USES.incrementAndGet();
        return true;
    }

    private static boolean registerUpgrade(GuideIndex guide, ItemUseContext ctx) {
        if (!canUse(guide, ctx.playerId(), ctx.itemId())) {
            return false;
        }
        UPGRADE_USES.incrementAndGet();
        return true;
    }

    private static boolean harvestHoe(GuideIndex guide, BlockBreakContext ctx) {
        if (ctx.toolSlimefunId().isEmpty()
                || !guide.progress()
                        .of(ctx.playerId())
                        .canAccessItem(guide.researches(), ctx.toolSlimefunId().get())) {
            return false;
        }
        if (HOE_CROPS.contains(ctx.brokenBlockId())) {
            HOE_HARVESTS.incrementAndGet();
            return true;
        }
        return false;
    }

    private static boolean gateMachine(GuideIndex guide, BlockInteractContext ctx, SlimefunItemId machine) {
        return !canUse(guide, ctx.playerId(), machine);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}