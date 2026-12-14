package io.github.imazere.foxymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Authoritative FULL/PARTIAL/MISSING snapshot for the 76-id upstream roster. */
class FoxyFillableParityTest {
    private static final int BASELINE_FILLABLE_GAPS = 73;

    @Test
    void fillableGapsBeatBaseline() {
        FoxyRecipeAudit.Result result = snapshot();
        assertTrue(
                result.partial() + result.missing() < BASELINE_FILLABLE_GAPS,
                () -> "FULL="
                        + result.full()
                        + " PARTIAL="
                        + result.partial()
                        + " MISSING="
                        + result.missing()
                        + " shadowed="
                        + result.shadowedRosterResults());
        assertEquals(0, result.shadowedRosterRecipes());
    }

    @Test
    void logsAuthoritativeSnapshotForCi() {
        FoxyRecipeAudit.Result result = snapshot();
        System.out.println(
                "FOXY_PARITY FULL="
                        + result.full()
                        + " PARTIAL="
                        + result.partial()
                        + " MISSING="
                        + result.missing()
                        + " shadowed="
                        + result.shadowedRosterRecipes()
                        + " obtainable="
                        + result.upstreamObtainable()
                        + "/"
                        + result.upstreamRoster());
    }

    @Test
    void reportsAuthoritativeCounts() {
        FoxyRecipeAudit.Result result = snapshot();
        assertEquals(
                result.upstreamRoster(),
                result.full() + result.partial() + result.missing());
    }

    private static FoxyRecipeAudit.Result snapshot() {
        SlimefunApi api = SlimefunApi.createDefault();
        int core = api.recipes().size();
        FoxyContent.register(
                api,
                new MinecraftItemBridge(
                        FoxyMachines.MOD_ID,
                        DeferredRegister.createItems(FoxyMachines.MOD_ID),
                        DeferredRegister.createBlocks(FoxyMachines.MOD_ID)));
        return FoxyRecipeAudit.analyze(api, core);
    }
}