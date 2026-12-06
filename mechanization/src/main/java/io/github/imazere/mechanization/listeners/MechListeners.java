package io.github.imazere.mechanization.listeners;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

import io.github.imazere.mechanization.energy.MechCableAutoLink;
import io.github.imazere.mechanization.energy.MechEnergyWiring;
import io.github.imazere.mechanization.fluid.MechPipeAutoLink;
import io.github.imazere.mechanization.items.Assembly;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.mechanization.items.Machines;
import io.github.imazere.mechanization.items.Materials;
import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.mechanization.persistence.MechNamedStorageWiring;
import io.github.imazere.mechanization.storage.MechItemPipeAutoLink;
import io.github.imazere.mechanization.storage.MechStorageWiring;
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
 * {@link MechNamedStorageWiring}. Fluid tanks/pipes, energy cables, and MSS item pipes auto-link
 * adjacent typed edges on interact / wrench use.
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
        register(listeners, guide, named, api, null, null);
    }

    public static void register(
            AddonListenerRegistry listeners,
            GuideIndex guide,
            MechNamedStorageWiring named,
            SlimefunApi api,
            MechEnergyWiring energy,
            MechStorageWiring storage) {
        Objects.requireNonNull(named, "named");
        Objects.requireNonNull(api, "api");
        // Gadgets claim use; runtime charge drain lives in MechJetpackLogic / MechDrillLogic /
        // MechEpacLogic (core ItemCharge) — listeners stay true so NeoForge events fire.
        listeners.onItemUse(Gadgets.DRILL, ctx -> true);
        listeners.onItemUse(Gadgets.EPAC, ctx -> true);
        listeners.onItemUse(Gadgets.JETPACK, ctx -> true);
        listeners.onItemUse(Gadgets.NIGHT_VISION_GOGGLES, ctx -> true);
        listeners.onItemUse(Gadgets.PORTABLE_BATTERY, ctx -> true);
        listeners.onItemUse(Materials.WRENCH, ctx -> true);
        listeners.onItemUse(Materials.MULTIMETER, ctx -> true);
        listeners.onItemUse(Materials.PIPE_WRENCH, ctx -> linkWithPipeWrench(api, energy, storage, ctx));
        // Molten / utility vials: claim use so Fluid.ITEM drain/fill bridges can attach.
        listeners.onItemUse(Materials.VIAL, ctx -> true);
        listeners.onItemUse(Materials.VIAL_OF_WATER, ctx -> true);
        listeners.onItemUse(Materials.VIAL_OF_LAVA, ctx -> true);
        listeners.onItemUse(Materials.VIAL_OF_MOLTEN_IRON, ctx -> true);
        listeners.onItemUse(Materials.VIAL_OF_MOLTEN_STEEL, ctx -> true);
        listeners.onItemUse(Materials.VIAL_OF_STEAM, ctx -> true);

        listeners.onToolBreak(Gadgets.DRILL, ctx -> true);

        listeners.onBlockInteract(Machines.TELEPORTER, ctx -> useTeleporter(named, ctx));
        listeners.onBlockInteract(Machines.QUARRY, ctx -> false);
        listeners.onBlockInteract(Machines.ALLOY_FURNACE, ctx -> false);
        listeners.onBlockInteract(Machines.ARC_FURNACE, ctx -> false);
        listeners.onBlockInteract(Machines.GRINDER, ctx -> false);
        listeners.onBlockInteract(Machines.CASTING_BASIN, ctx -> false);
        listeners.onBlockInteract(Nuclear.CENTRIFUGE, ctx -> false);
        listeners.onBlockInteract(Gadgets.TINKER_TABLE, ctx -> false);
        listeners.onBlockInteract(Gadgets.CHARGING_STATION, ctx -> false);
        listeners.onBlockInteract(
                Machines.SOLAR_PANEL, ctx -> canUse(guide, ctx.playerId(), Machines.SOLAR_PANEL));
        listeners.onBlockInteract(Machines.TIER1_BATTERY, ctx -> {
            linkNeighborsAt(api, energy, storage, ctx.x(), ctx.y(), ctx.z());
            return canUse(guide, ctx.playerId(), Machines.TIER1_BATTERY);
        });
        listeners.onBlockInteract(
                Nuclear.REACTOR_CORE, ctx -> !canUse(guide, ctx.playerId(), Nuclear.REACTOR_CORE));

        registerFluidAutoLink(listeners, api, energy, storage, Machines.WOODEN_FLUID_TANK);
        registerFluidAutoLink(listeners, api, energy, storage, Machines.HARDENED_FLUID_TANK);
        registerFluidAutoLink(listeners, api, energy, storage, Machines.PRESSURIZED_FLUID_TANK);
        registerFluidAutoLink(listeners, api, energy, storage, Machines.FLUID_PIPE);
        registerFluidAutoLink(listeners, api, energy, storage, Machines.FLUID_PIPE_X2);

        registerEnergyAutoLink(listeners, api, energy, storage, Machines.COPPER_CABLE);
        registerEnergyAutoLink(listeners, api, energy, storage, Machines.CONDUCTIVE_CABLE);
        registerEnergyAutoLink(listeners, api, energy, storage, Machines.SUPER_CONDUCTIVE_CABLE);
        registerEnergyAutoLink(listeners, api, energy, storage, Machines.ENERGY_RELAY);

        registerMssAutoLink(listeners, api, energy, storage, Assembly.ITEM_PIPE);
        registerMssAutoLink(listeners, api, energy, storage, Assembly.ITEM_PIPE_X2);
        registerMssAutoLink(listeners, api, energy, storage, Assembly.ITEM_INJECTOR);
        registerMssAutoLink(listeners, api, energy, storage, Assembly.ITEM_EXTRACTOR);
        registerMssAutoLink(listeners, api, energy, storage, Assembly.MSS_DRIVE_BAY);
        registerMssAutoLink(listeners, api, energy, storage, Assembly.MSS_TERMINAL);

        listeners.onSlimefunBlockBreak(
                Machines.TIER1_BATTERY, ctx -> canUse(guide, ctx.playerId(), Machines.TIER1_BATTERY));
        listeners.onSlimefunBlockBreak(Machines.TIER2_BATTERY, ctx -> true);
        listeners.onSlimefunBlockBreak(Machines.TIER3_BATTERY, ctx -> true);
    }

    private static void registerFluidAutoLink(
            AddonListenerRegistry listeners,
            SlimefunApi api,
            MechEnergyWiring energy,
            MechStorageWiring storage,
            SlimefunItemId id) {
        listeners.onBlockInteract(id, ctx -> {
            linkNeighborsAt(api, energy, storage, ctx.x(), ctx.y(), ctx.z());
            return false;
        });
    }

    private static void registerEnergyAutoLink(
            AddonListenerRegistry listeners,
            SlimefunApi api,
            MechEnergyWiring energy,
            MechStorageWiring storage,
            SlimefunItemId id) {
        listeners.onBlockInteract(id, ctx -> {
            linkNeighborsAt(api, energy, storage, ctx.x(), ctx.y(), ctx.z());
            return false;
        });
    }

    private static void registerMssAutoLink(
            AddonListenerRegistry listeners,
            SlimefunApi api,
            MechEnergyWiring energy,
            MechStorageWiring storage,
            SlimefunItemId id) {
        listeners.onBlockInteract(id, ctx -> {
            linkNeighborsAt(api, energy, storage, ctx.x(), ctx.y(), ctx.z());
            return false;
        });
    }

    private static boolean linkWithPipeWrench(
            SlimefunApi api,
            MechEnergyWiring energy,
            MechStorageWiring storage,
            io.github.imazere.slimefun.api.event.ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return true;
        }
        linkNeighborsAt(
                api,
                energy,
                storage,
                ctx.targetX().orElseThrow(),
                ctx.targetY().orElseThrow(),
                ctx.targetZ().orElseThrow());
        return true;
    }

    /** Resolve live BE dimension keys ({@code minecraft:overworld}) or unit-test bare keys. */
    static void linkNeighborsAt(SlimefunApi api, int x, int y, int z) {
        linkNeighborsAt(api, null, null, x, y, z);
    }

    static void linkNeighborsAt(
            SlimefunApi api, MechEnergyWiring energy, MechStorageWiring storage, int x, int y, int z) {
        Objects.requireNonNull(api, "api");
        for (String dimension : DIMENSION_CANDIDATES) {
            MachineLocation loc = MachineLocation.of(dimension, x, y, z);
            if (api.worldMachines().get(loc).isPresent()) {
                MechPipeAutoLink.linkNeighbors(api.worldMachines(), loc);
                if (energy != null) {
                    MechCableAutoLink.linkNeighbors(api.worldMachines(), energy, loc);
                }
                if (storage != null) {
                    storage.pipes().linkNeighbors(api.worldMachines(), loc);
                }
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
