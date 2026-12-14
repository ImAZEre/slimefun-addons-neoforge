package io.github.imazere.fluffymachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: fluffymachines recipes must win {@code findCrafting}/{@code findShapeless} and
 * {@link io.github.imazere.fluffymachines.items.UpstreamFluffyMachines upstream 45-id roster} must be
 * survival-obtainable.
 */
class AuditRecipeProbeTest {
    @Test
    void upstreamRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        FluffyContent.register(
                api,
                new MinecraftItemBridge(
                        FluffyMachines.MOD_ID,
                        DeferredRegister.createItems(FluffyMachines.MOD_ID),
                        DeferredRegister.createBlocks(FluffyMachines.MOD_ID)));

        FluffyRecipeAudit.Result result = FluffyRecipeAudit.analyze(api, coreRecipes);
        System.out.println(
                "AUDIT obtainable=" + result.upstreamObtainable() + "/" + result.upstreamRoster()
                        + " shadowed=" + result.shadowedRecipes()
                        + " winning=" + result.winningRecipes());
        assertEquals(
                0,
                result.shadowedRecipes(),
                () -> "shadowed=" + result.shadowedResults() + " unobtainable=" + result.unobtainableUpstream());
        assertEquals(
                result.upstreamRoster(),
                result.upstreamObtainable(),
                () -> "obtainable " + result.upstreamObtainable() + "/" + result.upstreamRoster()
                        + " missing=" + result.unobtainableUpstream());
        assertTrue(result.winningRecipes() >= result.upstreamRoster());
    }
}