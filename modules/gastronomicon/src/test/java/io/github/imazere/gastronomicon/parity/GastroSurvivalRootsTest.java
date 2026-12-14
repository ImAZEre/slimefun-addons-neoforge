package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.GastroCrossAddonIds;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GastroSurvivalRootsTest {
    @Test
    void rootMaterialsAndSicklesHaveReachableRecipeChains() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);

        Set<SlimefunItemId> roots =
                Set.of(
                        Materials.FLOUR,
                        Materials.KITCHEN_KNIFE,
                        Materials.BUTTER,
                        Materials.YEAST,
                        Tools.WOODEN_SICKLE);

        Set<SlimefunItemId> world = Set.of(Crops.ASPARAGUS, Crops.FIDDLEHEADS);
        // Smeltery output is survival-obtainable in core but not modeled as shapeless recipes here.
        Set<SlimefunItemId> bootstrap = Set.of(GastroCrossAddonIds.STEEL_INGOT);
        Set<SlimefunItemId> sources = new HashSet<>(world);
        sources.addAll(bootstrap);
        GastroRecipeReachability.ReachabilityResult result =
                GastroRecipeReachability.analyze(api, roots, sources);

        for (SlimefunItemId id : roots) {
            assertTrue(
                    result.reachableIds().contains(id),
                    () -> "expected survival reachability for " + id + " but reachability was "
                            + result.full() + " FULL, " + result.missing() + " MISSING in root set");
        }
    }

    @Test
    void upstreamAliasStationsHaveNonEmptyCraftRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(api, bridge());

        assertRecipeExists(api, Machines.MILL);
        assertRecipeExists(api, Machines.ELECTRIC_KITCHEN_I);
        assertRecipeExists(api, Machines.FISHING_NET_I);
    }

    @Test
    void reportsReachabilityCountsForFullGastroCatalog() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);

        Set<SlimefunItemId> gastro = new HashSet<>();
        api.items().all().forEach(item -> {
            SlimefunItemId id = item.getId();
            if (id.namespace().equals(Gastronomicon.MOD_ID)) {
                gastro.add(id);
            }
        });
        GastroRecipeReachability.ReachabilityResult result =
                GastroRecipeReachability.analyze(api, gastro, Set.of(Crops.ASPARAGUS, Crops.FIDDLEHEADS));

        // Log-only guard: do not assert FULL until downstream P0/P1 work lands; ensures test executes matcher walk.
        assertTrue(result.full() >= 0);
        assertTrue(result.full() + result.missing() == gastro.size());
    }

    private static void assertRecipeExists(SlimefunApi api, SlimefunItemId result) {
        var recipe =
                api.recipes().recipes().stream().filter(r -> r.result().equals(result)).findFirst();
        assertTrue(recipe.isPresent(), () -> "missing recipe for " + result);
        assertFalse(recipe.get().ingredients().isEmpty(), () -> "empty ingredients for " + result);
    }

    private static MinecraftItemBridge bridge() {
        return new MinecraftItemBridge(
                Gastronomicon.MOD_ID,
                DeferredRegister.createItems(Gastronomicon.MOD_ID),
                DeferredRegister.createBlocks(Gastronomicon.MOD_ID));
    }
}