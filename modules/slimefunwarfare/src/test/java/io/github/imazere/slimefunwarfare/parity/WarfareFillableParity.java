package io.github.imazere.slimefunwarfare.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.slimefunwarfare.content.WarfareFillableBar;
import io.github.imazere.slimefunwarfare.content.WarfareRecipeAudit;
import io.github.imazere.slimefunwarfare.gameplay.WarfareStrictGameplay;
import io.github.imazere.slimefunwarfare.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class WarfareFillableParity {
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

    private WarfareFillableParity() {}

    public static Snapshot analyze(SlimefunApi api, MachineBehaviors behaviors, int coreRecipeCount) {
        WarfareRecipeAudit.Result recipes = WarfareRecipeAudit.analyze(api, coreRecipeCount);
        Set<SlimefunItemId> obtainable = new HashSet<>();
        for (SlimefunItemId id : WarfareFillableBar.ALL) {
            if (!recipes.unobtainableFillable().contains(id)) {
                obtainable.add(id);
            }
        }

        List<SlimefunItemId> missing = new ArrayList<>(recipes.unobtainableFillable());
        List<SlimefunItemId> partial = new ArrayList<>();
        int full = 0;

        for (SlimefunItemId id : WarfareFillableBar.ALL) {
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
            if (WarfareStrictGameplay.satisfies(id, api, behaviors)) {
                full++;
            } else {
                partial.add(id);
            }
        }

        return new Snapshot(full, partial.size(), missing.size(), partial, missing);
    }
}