package io.github.imazere.electricspawners.listeners;

import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for ElectricSpawners machines. */
public final class ElectricSpawnersListeners {
    private ElectricSpawnersListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.ELECTRIC_SPAWNER_ZOMBIE, ctx -> true);
        listeners.onBlockInteract(Machines.ELECTRIC_SPAWNER_SKELETON, ctx -> true);
        listeners.onBlockInteract(Machines.ELECTRIC_SPAWNER_COW, ctx -> true);
        listeners.onBlockInteract(Machines.ESSENCE_EXTRACTOR, ctx -> true);
    }
}
