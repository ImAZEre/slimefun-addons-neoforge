package io.github.imazere.fluffymachines.listeners;

import java.util.Objects;
import java.util.UUID;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.persistence.FluffyNamedStorageWiring;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.BlockInteractContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Block-interact listeners for barrels, warp pads, and research-gated machines. Handheld tools
 * are wired in {@link io.github.imazere.fluffymachines.tools.FluffyToolBehaviors}.
 */
public final class FluffyListeners {
    private FluffyListeners() {}

    public static void register(
            AddonListenerRegistry listeners, GuideIndex guide, FluffyNamedStorageWiring named) {
        Objects.requireNonNull(named, "named");
        listeners.onBlockInteract(Machines.WARP_PAD, ctx -> useWarpPad(named, ctx));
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

    private static boolean useWarpPad(FluffyNamedStorageWiring named, BlockInteractContext ctx) {
        String padKey = "pad:" + locationKey(ctx);
        named.saveWarp(padKey, locationKey(ctx));
        named.loadWarp(playerWarpName(ctx.playerId()));
        return true;
    }

    public static String playerWarpName(UUID playerId) {
        return "fluffy:" + Objects.requireNonNull(playerId, "playerId");
    }

    static String locationKey(BlockInteractContext ctx) {
        return locationKey(ctx.x(), ctx.y(), ctx.z());
    }

    public static String locationKey(int x, int y, int z) {
        return "overworld@" + x + "," + y + "," + z;
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}