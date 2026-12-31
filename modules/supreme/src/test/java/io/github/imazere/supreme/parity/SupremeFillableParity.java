package io.github.imazere.supreme.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.supreme.gameplay.SupremeStrictGameplay;
import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class SupremeFillableParity {
    public record Snapshot(
            int full,
            int partial,
            int missing,
            List<SlimefunItemId> partialIds,
            List<SlimefunItemId> missingIds) {
        public String summary() {
            return "FULL=" + full + " PARTIAL=" + partial + " MISSING=" + missing;
        }
    }

    private SupremeFillableParity() {}

    public static Snapshot analyze(SlimefunApi api, MachineBehaviors behaviors, int coreRecipeCount) {
        SupremeRecipeAudit.Result recipes = SupremeRecipeAudit.analyze(api, coreRecipeCount);
        Set<SlimefunItemId> obtainable = new HashSet<>();
        for (SlimefunItemId id : UpstreamSupreme.ALL) {
            if (!recipes.unobtainableFillable().contains(id)) {
                obtainable.add(id);
            }
        }

        List<SlimefunItemId> missing = new ArrayList<>(recipes.unobtainableFillable());
        List<SlimefunItemId> partial = new ArrayList<>();
        int full = 0;

        for (SlimefunItemId id : UpstreamSupreme.ALL) {
            if (!obtainable.contains(id)) {
                continue;
            }
            if (!api.items().contains(id)) {
                partial.add(id);
                continue;
            }
            if (recipes.shadowedResults().contains(id)) {
                partial.add(id);
                continue;
            }
            io.github.imazere.supreme.bridge.SupremeMachineProduction.resetProbeWorld(api);
            if (SupremeStrictGameplay.satisfies(id, api, behaviors)) {
                full++;
            } else {
                partial.add(id);
            }
        }

        return new Snapshot(full, partial.size(), missing.size(), partial, missing);
    }
}