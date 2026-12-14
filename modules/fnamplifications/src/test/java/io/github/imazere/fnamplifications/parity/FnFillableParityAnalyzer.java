package io.github.imazere.fnamplifications.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.content.FnRecipeAudit;
import io.github.imazere.fnamplifications.items.UpstreamFnCatalog;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Strict fillable parity: recipe probe (shadowed + obtainability) plus gameplay tier checks from
 * {@link FnParityGameplay}.
 */
public final class FnFillableParityAnalyzer {
    private FnFillableParityAnalyzer() {}

    public record Snapshot(
            int full,
            int partial,
            int missing,
            List<SlimefunItemId> partialIds,
            List<SlimefunItemId> missingIds) {
        public int fillableGaps() {
            return partial + missing;
        }

        public String summary() {
            return "FULL=" + full + " PARTIAL=" + partial + " MISSING=" + missing + " fillableGaps=" + fillableGaps();
        }

        public String sampleFailures(int limit) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (SlimefunItemId id : missingIds) {
                if (i++ >= limit) break;
                sb.append("MISSING ").append(id).append('\n');
            }
            for (SlimefunItemId id : partialIds) {
                if (i++ >= limit) break;
                sb.append("PARTIAL ").append(id).append('\n');
            }
            return sb.toString();
        }
    }

    public static Snapshot analyze(SlimefunApi api, MachineBehaviors behaviors, int coreRecipeCount) {
        FnRecipeAudit.Result recipes = FnRecipeAudit.analyze(api, coreRecipeCount);
        Set<SlimefunItemId> obtainable = new HashSet<>();
        for (var item : api.items().all()) {
            SlimefunItemId id = item.getId();
            if (!id.namespace().equals(FNAmplifications.MOD_ID)) {
                continue;
            }
            if (FnParityGameplay.isPortOnly(id)) {
                continue;
            }
            if (!recipes.unobtainableUpstream().contains(id)) {
                obtainable.add(id);
            }
        }

        List<SlimefunItemId> partial = new ArrayList<>();
        List<SlimefunItemId> missing = new ArrayList<>(recipes.unobtainableUpstream());
        int full = 0;

        for (var item : api.items().all()) {
            SlimefunItemId id = item.getId();
            if (!id.namespace().equals(FNAmplifications.MOD_ID) || FnParityGameplay.isPortOnly(id)) {
                continue;
            }
            if (!obtainable.contains(id)) {
                continue;
            }
            if (recipes.shadowedResults().contains(id)) {
                partial.add(id);
                continue;
            }
            FnParityGameplay.Tier tier = FnParityGameplay.tier(id);
            if (tier == FnParityGameplay.Tier.ASSET) {
                full++;
                continue;
            }
            if (FnParityGameplay.satisfiesGameplay(id, tier, api, behaviors)) {
                full++;
            } else {
                partial.add(id);
            }
        }

        return new Snapshot(full, partial.size(), missing.size(), partial, missing);
    }

    public static int upstreamFillableCount() {
        return UpstreamFnCatalog.ITEM_COUNT;
    }
}