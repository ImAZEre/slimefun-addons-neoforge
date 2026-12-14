package io.github.imazere.foxymachines.listeners;

import io.github.imazere.foxymachines.ghost.GhostBlockStore;
import io.github.imazere.foxymachines.network.FoxyWirelessWiring;
import io.github.imazere.foxymachines.tools.FoxyToolBehaviors;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.event.ItemUseContext;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.machine.MachineLocation;

/**
 * Registers FoxyMachines listeners; handheld and machine interact parity lives in
 * {@link FoxyToolBehaviors}.
 */
public final class FoxyListeners {
    /** Shared gameplay ghost registry (forcefield shells, etc.). */
    public static final GhostBlockStore GHOSTS = new GhostBlockStore();

    private FoxyListeners() {}

    public static void register(
            AddonListenerRegistry listeners,
            GuideIndex guide,
            BlockMenuRegistry menus,
            FoxyWirelessWiring wireless) {
        FoxyToolBehaviors.register(listeners, guide, menus, wireless);
    }

    public static boolean removeGhost(ItemUseContext ctx) {
        if (!ctx.hasTargetBlock()) {
            return true;
        }
        MachineLocation target =
                MachineLocation.of(
                        "overworld",
                        ctx.targetX().orElseThrow(),
                        ctx.targetY().orElseThrow(),
                        ctx.targetZ().orElseThrow());
        GHOSTS.remove(target);
        return true;
    }
}