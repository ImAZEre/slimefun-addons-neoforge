package io.github.imazere.betternucleargenerator.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: upstream roster recipes win {@code findCrafting}/{@code findShapeless} and
 * 13/13 ids are survival-obtainable (GEO + crafting + heated coolant machine edge).
 */
class BngRecipeProbeTest {
    @Test
    void upstreamRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        BetterNuclearGeneratorContent.register(
                api,
                new MinecraftItemBridge(
                        BetterNuclearGenerator.MOD_ID,
                        DeferredRegister.createItems(BetterNuclearGenerator.MOD_ID),
                        DeferredRegister.createBlocks(BetterNuclearGenerator.MOD_ID)));

        BngRecipeAudit.Result result = BngRecipeAudit.analyze(api, coreRecipes);
        assertEquals(
                0,
                result.shadowedRecipes(),
                () ->
                        "shadowed="
                                + result.shadowedResults()
                                + " unobtainable="
                                + result.unobtainableUpstream());
        assertEquals(
                result.upstreamRoster(),
                result.upstreamObtainable(),
                () -> "unobtainable upstream ids: " + result.unobtainableUpstream());
        assertTrue(result.winningRecipes() >= result.upstreamRoster());
    }
}