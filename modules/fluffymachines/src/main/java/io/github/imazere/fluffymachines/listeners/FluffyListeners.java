package io.github.imazere.fluffymachines.listeners;

import java.util.Objects;
import java.util.UUID;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.fluffymachines.persistence.FluffyNamedStorageWiring;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Registers item-use / tool-break / block-interact listeners for FluffyMachines tools and key
 * machines. Researched items are gated through {@code guide().progress()}. Barrel / warp
 * interacts persist through {@link FluffyNamedStorageWiring}.
 */
public final class FluffyListeners {
    private FluffyListeners() {}

    public static void register(
            AddonListenerRegistry listeners, GuideIndex guide, FluffyNamedStorageWiring named) {
        Objects.requireNonNull(named, "named");
        listeners.onItemUse(
                ToolsAndMisc.WATERING_CAN,
                ctx -> canUse(guide, ctx.playerId(), ToolsAndMisc.WATERING_CAN));
        listeners.onItemUse(ToolsAndMisc.SCYTHE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.FLUFFY_WRENCH, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.PAXEL, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.UPGRADED_LUMBER_AXE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.WARP_PAD_CONFIGURATOR, ctx -> configureWarp(named, ctx));
        listeners.onItemUse(ToolsAndMisc.CARGO_MANIPULATOR, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.HELICOPTER_HAT, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.FIREPROOF_RUNE, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.DOLLY, ctx -> true);
        listeners.onItemUse(ToolsAndMisc.SMALL_PORTABLE_CHARGER, ctx -> true);

        listeners.onToolBreak(ToolsAndMisc.SCYTHE, ctx -> true);
        listeners.onToolBreak(ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE, ctx -> true);
        listeners.onToolBreak(ToolsAndMisc.UPGRADED_LUMBER_AXE, ctx -> true);

        listeners.onBlockInteract(Machines.WARP_PAD, ctx -> useWarpPad(named, ctx));
        listeners.onBlockInteract(Machines.ALTERNATE_ELEVATOR_PLATE, ctx -> true);
        for (SlimefunItemId barrelId : named.barrelCapacities().keySet()) {
            listeners.onBlockInteract(barrelId, ctx -> openBarrel(named, barrelId, ctx));
        }
        listeners.onBlockInteract(Machines.DUST_FABRICATOR, ctx -> false);
        listeners.onBlockInteract(Machines.CHARGING_BENCH, ctx -> false);
        listeners.onBlockInteract(
                Machines.GENERATOR_CORE, ctx -> canUse(guide, ctx.playerId(), Machines.GENERATOR_CORE));
        listeners.onBlockInteract(
                Machines.AUTO_CRAFTING_TABLE,
                ctx -> !canUse(guide, ctx.playerId(), Machines.AUTO_CRAFTING_TABLE));
        listeners.onBlockInteract(
                Machines.SMART_FACTORY, ctx -> !canUse(guide, ctx.playerId(), Machines.SMART_FACTORY));
    }

    private static boolean openBarrel(
            FluffyNamedStorageWiring named, SlimefunItemId barrelId, BlockInteractContext ctx) {
        String key = locationKey(ctx);
        long capacity = named.capacityOf(barrelId).orElse(0L);
        String contents =
                named.loadBarrel(key).orElse("{\"slots\":[],\"capacity\":" + capacity + "}");
        named.saveBarrel(key, contents);
        return true;
    }

    private static boolean configureWarp(FluffyNamedStorageWiring named, ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return true;
        }
        String dest =
                locationKey(
                        ctx.targetX().orElse(0),
                        ctx.targetY().orElse(64),
                        ctx.targetZ().orElse(0));
        named.saveWarp(playerWarpName(ctx.playerId()), dest);
        return true;
    }

    private static boolean useWarpPad(FluffyNamedStorageWiring named, BlockInteractContext ctx) {
        String padKey = "pad:" + locationKey(ctx);
        named.saveWarp(padKey, locationKey(ctx));
        named.loadWarp(playerWarpName(ctx.playerId()));
        return true;
    }

    static String playerWarpName(UUID playerId) {
        return "fluffy:" + Objects.requireNonNull(playerId, "playerId");
    }

    static String locationKey(BlockInteractContext ctx) {
        return locationKey(ctx.x(), ctx.y(), ctx.z());
    }

    static String locationKey(int x, int y, int z) {
        return "overworld@" + x + "," + y + "," + z;
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
