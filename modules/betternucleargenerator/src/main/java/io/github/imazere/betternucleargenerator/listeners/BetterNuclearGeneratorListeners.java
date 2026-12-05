package io.github.imazere.betternucleargenerator.listeners;

import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for BetterNuclearGenerator machines. */
public final class BetterNuclearGeneratorListeners {
    private BetterNuclearGeneratorListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.NUCLEAR_REACTOR, ctx -> true);
        listeners.onBlockInteract(Machines.FUEL_ENRICHER, ctx -> true);
        listeners.onBlockInteract(Machines.COOLANT_INJECTOR, ctx -> true);
    }
}
