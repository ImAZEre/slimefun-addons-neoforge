package io.github.imazere.geneticchickengineering.listeners;

import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;

/** Block-interact listener stubs for GeneticChickengineering machines. */
public final class GeneticChickengineeringListeners {
    private GeneticChickengineeringListeners() {}

    public static void register(AddonListenerRegistry listeners) {
        listeners.onBlockInteract(Machines.GENE_SEQUENCER, ctx -> true);
        listeners.onBlockInteract(Machines.CHICK_INCUBATOR, ctx -> true);
        listeners.onBlockInteract(Machines.MUTATION_CHAMBER, ctx -> true);
    }
}
