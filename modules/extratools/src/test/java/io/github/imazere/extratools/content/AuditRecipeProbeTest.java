package io.github.imazere.extratools.content;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.extratools.ExtraTools;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: upstream mechanics recipes must win {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry}
 * matching for their ingredients, and all eight mechanics ids must be survival-obtainable.
 */
class AuditRecipeProbeTest {
    @Test
    void upstreamMechanicsWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        ExtraToolsContent.register(
                api,
                new MinecraftItemBridge(
                        ExtraTools.MOD_ID,
                        DeferredRegister.createItems(ExtraTools.MOD_ID),
                        DeferredRegister.createBlocks(ExtraTools.MOD_ID)));

        ExtraToolsRecipeAudit.Result result = ExtraToolsRecipeAudit.analyze(api, coreRecipes);
        assertEquals(
                0,
                result.shadowedMechanicsRecipes(),
                () -> "shadowed mechanics=" + result.shadowedMechanics());
        assertEquals(
                ExtraToolsRecipeAudit.MECHANICS_ROSTER,
                result.mechanicsObtainable(),
                () -> "unobtainable mechanics=" + result.unobtainableMechanics());
    }
}