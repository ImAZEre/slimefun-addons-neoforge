package io.github.imazere.infinityexpansion.content;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import io.github.imazere.infinityexpansion.items.UpstreamIe;
import io.github.imazere.infinityexpansion.mechanics.IeMechanicsCatalog;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Classifies fillable ids: FULL only when mechanics catalog + strict obtainability agree. */
final class IeParityAnalyzer {
    enum Status {
        FULL,
        PARTIAL,
        MISSING
    }

    record Snapshot(Map<SlimefunItemId, Status> byId, int full, int partial, int missing) {}

    private IeParityAnalyzer() {}

    static Snapshot analyze(SlimefunApi api, int coreRecipeCount) {
        IeRecipeAudit.Result recipes = IeRecipeAudit.analyze(api, coreRecipeCount);
        Set<SlimefunItemId> reachable = IeStrictObtainability.expand(api, coreRecipeCount);

        Map<SlimefunItemId, Status> map = new LinkedHashMap<>();
        int full = 0;
        int partial = 0;
        for (SlimefunItemId id : UpstreamIe.ALL) {
            Status status = classify(id, reachable, recipes);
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
            SlimefunItemId id, Set<SlimefunItemId> reachable, IeRecipeAudit.Result recipes) {
        if (!reachable.contains(id) || recipes.unobtainableUpstream().contains(id)) {
            return Status.PARTIAL;
        }
        if (IeMechanicsCatalog.hasFullMechanics(id)) {
            return Status.FULL;
        }
        return Status.PARTIAL;
    }
}