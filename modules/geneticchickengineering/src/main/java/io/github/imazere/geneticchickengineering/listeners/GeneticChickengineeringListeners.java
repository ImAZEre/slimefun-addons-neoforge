package io.github.imazere.geneticchickengineering.listeners;

import java.util.UUID;

import io.github.imazere.geneticchickengineering.items.Machines;
import io.github.imazere.slimefun.api.event.AddonListenerRegistry;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Block-interact listeners for geneticchickengineering; researched unlocks gated via guide progress. */
public final class GeneticChickengineeringListeners {
    private GeneticChickengineeringListeners() {}

    public static void register(AddonListenerRegistry listeners, GuideIndex guide) {
        listeners.onBlockInteract(
                Machines.GENE_SEQUENCER, ctx -> !canUse(guide, ctx.playerId(), Machines.GENE_SEQUENCER));
        listeners.onBlockInteract(
                Machines.CHICK_INCUBATOR, ctx -> !canUse(guide, ctx.playerId(), Machines.CHICK_INCUBATOR));
        listeners.onBlockInteract(Machines.MUTATION_CHAMBER, ctx -> false);
    }

    private static boolean canUse(GuideIndex guide, UUID playerId, SlimefunItemId itemId) {
        return guide.progress().of(playerId).canAccessItem(guide.researches(), itemId);
    }
}
