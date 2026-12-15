package io.github.imazere.infinityexpansion.content;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import io.github.imazere.infinityexpansion.items.Blocks;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.UpstreamIe;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineDefinitionRegistry;

/** Classifies fillable ids against strict recipe + mechanics heuristics. */
final class IeParityAnalyzer {
    enum Status {
        FULL,
        PARTIAL,
        MISSING
    }

    record Snapshot(Map<SlimefunItemId, Status> byId, int full, int partial, int missing) {}

    private static final Set<SlimefunItemId> NAMED_RESIDUAL =
            Set.of(
                    Blocks.INFINITY_FORGE,
                    Blocks.STRAINER_BASE,
                    Machines.INFINITY_CONSTRUCTOR,
                    Machines.GEAR_TRANSFORMER,
                    Machines.POWERED_BEDROCK,
                    Machines.BASIC_TREE_GROWER,
                    Machines.ADVANCED_TREE_GROWER,
                    Machines.INFINITY_TREE_GROWER,
                    Gear.INFINITY_CROWN,
                    Gear.INFINITY_CHESTPLATE,
                    Gear.INFINITY_LEGGINGS,
                    Gear.INFINITY_BOOTS);

    private IeParityAnalyzer() {}

    static Snapshot analyze(SlimefunApi api, int coreRecipeCount) {
        IeRecipeAudit.Result recipes = IeRecipeAudit.analyze(api, coreRecipeCount);
        Set<SlimefunItemId> reachable = IeStrictObtainability.expand(api, coreRecipeCount);
        MachineDefinitionRegistry defs = api.machineDefinitions();

        Map<SlimefunItemId, Status> map = new LinkedHashMap<>();
        int full = 0;
        int partial = 0;
        for (SlimefunItemId id : UpstreamIe.ALL) {
            Status status = classify(id, reachable, recipes, defs);
            map.put(id, status);
            if (status == Status.FULL) {
                full++;
            } else if (status == Status.PARTIAL) {
                partial++;
            }
        }
        return new Snapshot(map, full, partial, 0);
    }

    private static Status classify(
            SlimefunItemId id,
            Set<SlimefunItemId> reachable,
            IeRecipeAudit.Result recipes,
            MachineDefinitionRegistry defs) {
        if (NAMED_RESIDUAL.contains(id)) {
            return Status.PARTIAL;
        }
        if (defs.isRegistered(id)) {
            if (defs.get(id).orElseThrow().hasLogic()) {
                return Status.FULL;
            }
            if (defs.get(id).orElseThrow().hasStorage()) {
                return Status.FULL;
            }
            if (Generators.ALL.contains(id)) {
                return defs.get(id).orElseThrow().hasEnergy() ? Status.FULL : Status.PARTIAL;
            }
        }
        if (Gear.GEAR_WITH_BEHAVIORS.contains(id) && reachable.contains(id)) {
            return Status.FULL;
        }
        if (reachable.contains(id) && !recipes.unobtainableUpstream().contains(id)) {
            return Status.FULL;
        }
        return Status.PARTIAL;
    }
}