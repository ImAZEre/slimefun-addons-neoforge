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

        // Staff casts are handled in {@link io.github.imazere.fnamplifications.bridge.FnStaffGameEvents}.
        // Quivers: {@link io.github.imazere.fnamplifications.bridge.FnQuiverGameEvents}.
        // FN gear leveling: {@link io.github.imazere.fnamplifications.bridge.FnGearGameEvents}.
        // Gems/runes: socket + combat via {@link io.github.imazere.fnamplifications.bridge.FnGemGameEvents}.
        // Mystery sticks, orient pearl/torch, hoes, mat-gen upgrades: NeoForge bridges in
        // {@code io.github.imazere.fnamplifications.bridge.*GameEvents}.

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





    private static boolean gateMachine(GuideIndex guide, BlockInteractContext ctx, SlimefunItemId machine) {
        return !canUse(guide, ctx.playerId(), machine);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}