package io.github.imazere.galactifun.listeners;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/**
 * Block-interact listeners for Galactifun machines (research gates + multiblock triggers).
 */
public final class GalListeners {
    private GalListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(
                Machines.CIRCUIT_PRESS,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.CIRCUIT_PRESS));
        listeners.onBlockInteract(
                Machines.OXYGEN_COLLECTOR,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.OXYGEN_COLLECTOR));
        listeners.onBlockInteract(Machines.FUSION_REACTOR,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.FUSION_REACTOR));
        listeners.onBlockInteract(
                Machines.SPACE_SUIT_UPGRADER,
                ctx ->
                        !guide.progress()
                                .of(ctx.playerId())
                                .canAccessItem(guide.researches(), Machines.SPACE_SUIT_UPGRADER));
        listeners.onBlockInteract(Machines.LAUNCH_PAD_CORE, ctx -> true);
        listeners.onBlockInteract(Machines.STARGATE_CONTROLLER, ctx -> true);
    }
}