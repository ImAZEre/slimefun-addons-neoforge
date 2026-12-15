package io.github.imazere.gastronomicon.parity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Documents honest (wild-only) vs harness reachability; harness keeps seeded roots. */
class GastroHonestSurvivalReachabilityTest {
    @Test
    void honestRootsAreStrictSubsetOfHarnessSeeds() {
        assertTrue(GastroSurvivalSources.forHonestReachability().size() > 0);
        assertTrue(GastroSurvivalSources.forReachability().containsAll(GastroSurvivalSources.forHonestReachability()));
    }

    @Test
    void harnessReachabilityCoversMoreIdsThanHonestWildBfs() {
        SlimefunApi api = api();
        Set<SlimefunItemId> gastro = gastroIds(api);
        GastroRecipeReachability.ReachabilityResult harness =
                GastroRecipeReachability.analyze(api, gastro, GastroSurvivalSources.forReachability());
        GastroRecipeReachability.ReachabilityResult honest =
                GastroRecipeReachability.analyzeHonest(api, gastro, GastroSurvivalSources.forHonestReachability());

        assertTrue(
                harness.full() >= honest.full(),
                () -> "harness reachable=" + harness.full() + " honest=" + honest.full());
        assertTrue(honest.full() < gastro.size(), "honest BFS must not claim full catalog yet");
    }

    private static SlimefunApi api() {
        SlimefunApi api = SlimefunApi.createDefault();
        GastroContent.register(
                api,
                new MinecraftItemBridge(
                        Gastronomicon.MOD_ID,
                        DeferredRegister.createItems(Gastronomicon.MOD_ID),
                        DeferredRegister.createBlocks(Gastronomicon.MOD_ID)));
        return api;
    }

    private static Set<SlimefunItemId> gastroIds(SlimefunApi api) {
        Set<SlimefunItemId> gastro = new HashSet<>();
        api.items().all().forEach(item -> {
            SlimefunItemId id = item.getId();
            if (Gastronomicon.MOD_ID.equals(id.namespace())) {
                gastro.add(id);
            }
        });
        return gastro;
    }
}