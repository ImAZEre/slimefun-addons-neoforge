package io.github.imazere.mechanization.listeners;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

import io.github.imazere.mechanization.fluid.MechPipeAutoLink;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.mechanization.persistence.MechNamedStorageWiring;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Registers useful item-use / block-interact / tool-break listeners for Mechanization gadgets.
 *
 * <p>Researched items are gated through {@code guide().progress()}. Teleporter warps persist via
 * {@link MechNamedStorageWiring}. Fluid tanks/pipes auto-link adjacent typed pipe edges on
 * interact / pipe wrench use.
 */
public final class MechListeners {
    /**
     * Live BEs key as {@code minecraft:overworld}; unit tests often use bare {@code overworld}.
     * Mirror Foxy sacrificial altar dimension fan-out.
     */
    private static final List<String> DIMENSION_CANDIDATES = List.of(
            "overworld",
            "minecraft:overworld",
            "the_nether",
            "minecraft:the_nether",
            "the_end",
            "minecraft:the_end");

    private MechListeners() {}

    public static void register(
            AddonListenerRegistry listeners,
            GuideIndex guide,
            MechNamedStorageWiring named,
            SlimefunApi api) {
        Objects.requireNonNull(named, "named");
        Objects.requireNonNull(api, "api");
        listeners.onItemUse(Gadgets.DRILL, ctx -> true);
        listeners.onItemUse(Gadgets.EPAC, ctx -> true);
        listeners.onItemUse(Gadgets.JETPACK, ctx -> true);
        listeners.onItemUse(Gadgets.NIGHT_VISION_GOGGLES, ctx -> true);
        listeners.onItemUse(Gadgets.PORTABLE_BATTERY, ctx -> true);
        listeners.onItemUse(Materials.WRENCH, ctx -> true);
        listeners.onItemUse(Materials.MULTIMETER, ctx -> true);
        listeners.onItemUse(Materials.PIPE_WRENCH, ctx -> linkWithPipeWrench(api, ctx));

        listeners.onToolBreak(Gadgets.DRILL, ctx -> true);

        listeners.onBlockInteract(Machines.TELEPORTER, ctx -> useTeleporter(named, ctx));
        listeners.onBlockInteract(Machines.QUARRY, ctx -> false);
        listeners.onBlockInteract(Gadgets.TINKER_TABLE, ctx -> false);
        listeners.onBlockInteract(Gadgets.CHARGING_STATION, ctx -> false);
        listeners.onBlockInteract(
                Machines.SOLAR_PANEL, ctx -> canUse(guide, ctx.playerId(), Machines.SOLAR_PANEL));
        listeners.onBlockInteract(
                Machines.TIER1_BATTERY, ctx -> canUse(guide, ctx.playerId(), Machines.TIER1_BATTERY));
        listeners.onBlockInteract(
                Nuclear.REACTOR_CORE, ctx -> !canUse(guide, ctx.playerId(), Nuclear.REACTOR_CORE));

        registerFluidAutoLink(listeners, api, Machines.WOODEN_FLUID_TANK);
        registerFluidAutoLink(listeners, api, Machines.HARDENED_FLUID_TANK);
        registerFluidAutoLink(listeners, api, Machines.PRESSURIZED_FLUID_TANK);
        registerFluidAutoLink(listeners, api, Machines.FLUID_PIPE);
        registerFluidAutoLink(listeners, api, Machines.FLUID_PIPE_X2);

        listeners.onSlimefunBlockBreak(
                Machines.TIER1_BATTERY, ctx -> canUse(guide, ctx.playerId(), Machines.TIER1_BATTERY));
        listeners.onSlimefunBlockBreak(Machines.TIER2_BATTERY, ctx -> true);
        listeners.onSlimefunBlockBreak(Machines.TIER3_BATTERY, ctx -> true);
    }

    private static void registerFluidAutoLink(
            AddonListenerRegistry listeners, SlimefunApi api, SlimefunItemId id) {
        listeners.onBlockInteract(id, ctx -> {
            linkNeighborsAt(api, ctx.x(), ctx.y(), ctx.z());
            return false;
        });
    }

    private static boolean linkWithPipeWrench(
            SlimefunApi api, io.github.imazere.slimefun.api.event.ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return true;
        }
        linkNeighborsAt(
                api,
                ctx.targetX().orElseThrow(),
                ctx.targetY().orElseThrow(),
                ctx.targetZ().orElseThrow());
        return true;
    }

    /** Resolve live BE dimension keys ({@code minecraft:overworld}) or unit-test bare keys. */
    static void linkNeighborsAt(SlimefunApi api, int x, int y, int z) {
        Objects.requireNonNull(api, "api");
        for (String dimension : DIMENSION_CANDIDATES) {
            MachineLocation loc = MachineLocation.of(dimension, x, y, z);
            if (api.worldMachines().get(loc).isPresent()) {
                MechPipeAutoLink.linkNeighbors(api.worldMachines(), loc);
                return;
            }
        }
    }

    private static boolean useTeleporter(MechNamedStorageWiring named, BlockInteractContext ctx) {
        String here = locationKey(ctx);
        String playerKey = playerWarpName(ctx.playerId());
        if (named.loadWarp(playerKey).isEmpty()) {
            named.saveWarp(playerKey, here);
        }
        named.saveWarp("mechanization:pad:" + here, here);
        named.loadWarp(playerKey);
        return true;
    }

    static String playerWarpName(UUID playerId) {
        return "mechanization:" + Objects.requireNonNull(playerId, "playerId");
    }

    static String locationKey(BlockInteractContext ctx) {
        return "overworld@" + ctx.x() + "," + ctx.y() + "," + ctx.z();
    }

    private static boolean canUse(GuideIndex guide, java.util.UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
