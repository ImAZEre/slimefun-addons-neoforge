package io.github.imazere.electricspawners.listeners;

import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for ElectricSpawners machines. */
public final class ElectricSpawnersListeners {
    private ElectricSpawnersListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.ELECTRIC_SPAWNER_ZOMBIE, ctx -> true);
        listeners.onBlockInteract(Machines.ELECTRIC_SPAWNER_SKELETON, ctx -> true);
        listeners.onBlockInteract(Machines.ELECTRIC_SPAWNER_COW, ctx -> true);
        listeners.onBlockInteract(Machines.ESSENCE_EXTRACTOR, ctx -> true);
    }
}
