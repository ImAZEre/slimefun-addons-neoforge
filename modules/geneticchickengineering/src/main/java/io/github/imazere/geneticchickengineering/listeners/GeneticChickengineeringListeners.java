package io.github.imazere.geneticchickengineering.listeners;

import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;

/** Block-interact listener stubs for GeneticChickengineering machines. */
public final class GeneticChickengineeringListeners {
    private GeneticChickengineeringListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        java.util.Objects.requireNonNull(guide, "guide");
        listeners.onBlockInteract(Machines.GENE_SEQUENCER, ctx -> true);
        listeners.onBlockInteract(Machines.CHICK_INCUBATOR, ctx -> true);
        listeners.onBlockInteract(Machines.MUTATION_CHAMBER, ctx -> true);
    }
}
