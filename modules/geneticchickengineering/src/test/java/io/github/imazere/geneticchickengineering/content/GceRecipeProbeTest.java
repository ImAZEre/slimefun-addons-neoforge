package io.github.imazere.geneticchickengineering.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.geneticchickengineering.GeneticChickengineering;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class GceRecipeProbeTest {
    @Test
    void upstreamRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        GeneticChickengineeringContent.register(
                api,
                new MinecraftItemBridge(
                        GeneticChickengineering.MOD_ID,
                        DeferredRegister.createItems(GeneticChickengineering.MOD_ID),
                        DeferredRegister.createBlocks(GeneticChickengineering.MOD_ID)));

        GceRecipeAudit.Result result = GceRecipeAudit.analyze(api, coreRecipes);
        assertEquals(
                0,
                result.shadowedRecipes(),
                () -> "shadowed=" + result.shadowedResults() + " unobtainable=" + result.unobtainableUpstream());
        assertEquals(
                result.upstreamRoster(),
                result.upstreamObtainable(),
                () -> "unobtainable upstream ids: " + result.unobtainableUpstream());
        assertTrue(result.winningRecipes() >= 8);
    }
}