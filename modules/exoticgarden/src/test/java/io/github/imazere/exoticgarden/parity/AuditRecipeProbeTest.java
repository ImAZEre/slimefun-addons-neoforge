package io.github.imazere.exoticgarden.parity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.content.ExoticContent;
import io.github.imazere.exoticgarden.items.UpstreamExoticGarden;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Committed strict probe. Pre-P0 reaudit: PARTIAL=123 shadowed=89 obtainable=144/215. Post-P0
 * (#131): PARTIAL=33 MISSING=2 shadowed=35 obtainable=262/264. MT-222 closes fillable gaps to 0.
 */
class AuditRecipeProbeTest {
    private static final int P0_SHADOWED = 35;
    private static final int P0_OBTAINABLE = 262;
    private static final int P0_PARTIAL = 33;

    @Test
    void upstreamRecipesImproveMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        ExoticContent.register(
                api,
                new MinecraftItemBridge(
                        ExoticGarden.MOD_ID,
                        DeferredRegister.createItems(ExoticGarden.MOD_ID),
                        DeferredRegister.createBlocks(ExoticGarden.MOD_ID)));

        ExoticRecipeAudit.Snapshot snapshot = ExoticRecipeAudit.analyze(api, coreRecipes);
        assertTrue(
                snapshot.shadowedRecipes() <= P0_SHADOWED,
                () -> snapshot.summary() + " shadowed=" + snapshot.shadowedResults());
        assertTrue(
                snapshot.obtainableStacks() >= P0_OBTAINABLE,
                () -> snapshot.summary() + " missing stacks sample=" + snapshot.missingIds().stream().limit(12).toList());
        assertTrue(
                snapshot.partial() <= P0_PARTIAL,
                () -> snapshot.summary() + " partial sample=" + snapshot.partialIds().stream().limit(12).toList());
        assertTrue(snapshot.partial() == 0, () -> snapshot.summary() + " partial=" + snapshot.partialIds());
        assertTrue(snapshot.missing() == 0, () -> snapshot.summary() + " missing=" + snapshot.missingIds());
        assertTrue(snapshot.shadowedRecipes() == 0, () -> snapshot.summary() + " shadowed=" + snapshot.shadowedResults());
        System.out.println(
                "EG_STRICT_PROBE "
                        + snapshot.summary()
                        + " winning="
                        + snapshot.winningRecipes()
                        + " fillableUnits="
                        + (snapshot.full() + snapshot.partial() + snapshot.missing()));
    }
}