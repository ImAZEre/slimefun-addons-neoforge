package io.github.imazere.slimefunorechunks.parity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefunorechunks.content.OreChunksRecipeAudit;
import io.github.imazere.slimefunorechunks.items.UpstreamOreChunks;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** FULL / PARTIAL / MISSING for the frozen 11-id upstream bar. */
public final class OreChunksFillableParity {
    public record Snapshot(int full, int partial, int missing, List<SlimefunItemId> partialIds, List<SlimefunItemId> missingIds) {
        public String summary() {
            return "FULL=" + full + " PARTIAL=" + partial + " MISSING=" + missing;
        }
    }

    private OreChunksFillableParity() {}

    public static Snapshot analyze(SlimefunApi api, int coreRecipeCount) {
        OreChunksRecipeAudit.Result recipes = OreChunksRecipeAudit.analyze(api, coreRecipeCount);
        List<SlimefunItemId> missing = new ArrayList<>(recipes.unobtainableUpstream());
        List<SlimefunItemId> partial = new ArrayList<>();
        int full = 0;

        for (SlimefunItemId id : UpstreamOreChunks.ALL) {
            if (missing.contains(id)) {
                continue;
            }
            if (!api.items().contains(id)) {
                partial.add(id);
                continue;
            }
            Optional<GeoResource> geo = findGeoForItem(api, id);
            if (geo.isEmpty()
                    || geo.get().maxDeviation() != 6
                    || !geo.get().obtainableFromGeoMiner()
                    || geo.get().defaultSupply(GeoResource.Dimension.NETHER) != 0
                    || geo.get().defaultSupply(GeoResource.Dimension.END) != 0) {
                partial.add(id);
                continue;
            }
            if (!geoMinerRecipePresent(api.recipes(), id)) {
                partial.add(id);
                continue;
            }
            if (!processingRecipeWins(api.recipes(), id)) {
                partial.add(id);
                continue;
            }
            if (recipes.shadowedResults().contains(id)) {
                partial.add(id);
                continue;
            }
            full++;
        }

        return new Snapshot(full, partial.size(), missing.size(), partial, missing);
    }

    private static Optional<GeoResource> findGeoForItem(SlimefunApi api, SlimefunItemId itemId) {
        for (GeoResource resource : api.geo().all()) {
            if (resource.itemId().equals(itemId)) {
                return Optional.of(resource);
            }
        }
        return Optional.empty();
    }

    private static boolean geoMinerRecipePresent(RecipeRegistry recipes, SlimefunItemId result) {
        for (SlimefunRecipe recipe : recipes.recipes()) {
            if (result.equals(recipe.result())
                    && UpstreamOreChunks.GEO_MINER.equals(recipe.type())
                    && recipe.ingredients().size() == 9
                    && recipe.ingredients().stream().allMatch(RecipeIngredient::isEmptySlot)) {
                return true;
            }
        }
        return false;
    }

    private static boolean processingRecipeWins(RecipeRegistry recipes, SlimefunItemId chunk) {
        RecipeType type =
                switch (chunk.path()) {
                    case "nickel_ore_chunk", "cobalt_ore_chunk" -> RecipeType.SMELTERY;
                    default -> RecipeType.ORE_CRUSHER;
                };
        List<LogicalItemStack> offered = List.of(LogicalItemStack.ofSlimefun(chunk, 1));
        Optional<SlimefunRecipe> hit = recipes.findShapeless(type, offered);
        return hit.isPresent() && hit.get().ingredients().size() == 1 && chunk.equals(hit.get()
                .ingredients()
                .getFirst()
                .slimefunId()
                .orElse(null));
    }
}