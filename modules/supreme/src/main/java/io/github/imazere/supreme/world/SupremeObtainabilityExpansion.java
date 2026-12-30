package io.github.imazere.supreme.world;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.supreme.items.UpstreamSupremeResidual;
import io.github.imazere.supreme.machines.SupremeMobTechProgression;
import io.github.imazere.supreme.machines.SupremeQuarryOutputs;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Extends honest recipe BFS with quarry, collector, and mobtech machine production reach. */
public final class SupremeObtainabilityExpansion {
    private SupremeObtainabilityExpansion() {}

    public static boolean expand(Set<SlimefunItemId> have) {
        boolean changed = false;
        changed |= expandQuarryOutputs(have);
        changed |= expandCollection(have);
        changed |= expandMobTechMachines(have);
        return changed;
    }

    private static boolean expandQuarryOutputs(Set<SlimefunItemId> have) {
        boolean changed = false;
        for (var entry : List.of(
                Machines.STONE_QUARRY,
                Machines.COAL_QUARRY,
                Machines.IRON_QUARRY,
                Machines.GOLD_QUARRY,
                Machines.DIAMOND_QUARRY,
                Machines.THORNIUM_QUARRY,
                Machines.SUPREME_NUGGETS_QUARRY)) {
            if (!have.contains(entry)) {
                continue;
            }
            var drops = SupremeQuarryOutputs.dropsFor(entry);
            if (drops.isEmpty()) {
                continue;
            }
            for (SupremeQuarryOutputs.Drop drop : drops.get()) {
                if (drop.vanillaId().startsWith("supreme:")) {
                    changed |= have.add(SlimefunItemId.parse(drop.vanillaId()));
                }
            }
        }
        return changed;
    }

    private static boolean expandCollection(Set<SlimefunItemId> have) {
        if (!have.contains(Machines.MOB_TECH_COLLECTOR_MACHINE)) {
            return false;
        }
        boolean hasTool =
                have.contains(Materials.MOB_COLLECTOR_TOOL_I)
                        || have.contains(Materials.MOB_COLLECTOR_TOOL_II)
                        || have.contains(Materials.MOB_COLLECTOR_TOOL_III);
        if (!hasTool) {
            return false;
        }
        return have.addAll(SupremeSurvivalSources.simpleMobTechFromCollection());
    }

    private static boolean expandMobTechMachines(Set<SlimefunItemId> have) {
        boolean changed = false;
        boolean robotic =
                have.contains(Machines.TECH_ROBOTIC)
                        || have.contains(Machines.TECH_ROBOTIC_II)
                        || have.contains(Machines.TECH_ROBOTIC_III);
        boolean mutation =
                have.contains(Machines.TECH_MUTATION_I)
                        || have.contains(Machines.TECH_MUTATION_II)
                        || have.contains(Machines.TECH_MUTATION_III);
        if (!robotic && !mutation) {
            return false;
        }
        for (SlimefunItemId id : UpstreamSupreme.ALL) {
            if (!have.contains(id)) {
                continue;
            }
            if (robotic) {
                Optional<SlimefunItemId> next = SupremeMobTechProgression.nextRoboticTier(id);
                if (next.isPresent()) {
                    changed |= have.add(next.get());
                }
            }
            if (mutation) {
                Optional<SlimefunItemId> next = SupremeMobTechProgression.nextMutationTier(id);
                if (next.isPresent()) {
                    changed |= have.add(next.get());
                }
            }
        }
        return changed;
    }
}