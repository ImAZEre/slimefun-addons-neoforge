package io.github.imazere.galactifun.listeners;

import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/**
 * Registers block-interact / item-use listeners for Galactifun machines and gear stubs.
 *
 * <p>World effects (oxygen, rockets, stargates) remain TODO; listeners claim events for wiring.
 */
public final class GalListeners {
    private GalListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.CIRCUIT_PRESS, ctx -> true);
        listeners.onBlockInteract(Machines.OXYGEN_COLLECTOR, ctx -> true);
        listeners.onBlockInteract(Machines.DIAMOND_ANVIL, ctx -> true);
        listeners.onBlockInteract(Machines.ATMOSPHERIC_HARVESTER, ctx -> true);
        listeners.onBlockInteract(Machines.CHEMICAL_REACTOR, ctx -> true);
        listeners.onBlockInteract(Machines.ELECTROLYZER, ctx -> true);
        listeners.onBlockInteract(Machines.FUSION_REACTOR, ctx -> true);
        listeners.onBlockInteract(Machines.ASSEMBLY_TABLE, ctx -> true);
        listeners.onBlockInteract(Machines.OXYGEN_FILLER, ctx -> true);
        listeners.onBlockInteract(Machines.STARGATE_CONTROLLER, ctx -> true);
        listeners.onBlockInteract(Machines.LAUNCH_PAD_CORE, ctx -> true);

        listeners.onItemUse(Materials.OXYGEN_CANISTER, ctx -> true);
        listeners.onItemUse(Materials.ION_ENGINE, ctx -> true);
        listeners.onItemUse(Materials.ROCKET_ENGINE, ctx -> true);
        listeners.onItemUse(Materials.LIFE_SUPPORT_MODULE, ctx -> true);
    }
}
