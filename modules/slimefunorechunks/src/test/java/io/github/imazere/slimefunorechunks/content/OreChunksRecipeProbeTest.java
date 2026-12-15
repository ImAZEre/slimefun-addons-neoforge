package io.github.imazere.slimefunorechunks.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefunorechunks.items.UpstreamOreChunks;
import io.github.imazere.slimefunorechunks.parity.OreChunksFillableParity;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class OreChunksRecipeProbeTest {
    @Test
    void upstreamRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        SlimefunOreChunksContent.register(
                api,
                new MinecraftItemBridge(
                        SlimefunOreChunks.MOD_ID,
                        DeferredRegister.createItems(SlimefunOreChunks.MOD_ID),
                        DeferredRegister.createBlocks(SlimefunOreChunks.MOD_ID)));

        OreChunksRecipeAudit.Result result = OreChunksRecipeAudit.analyze(api, coreRecipes);
        assertEquals(
                0,
                result.shadowedRecipes(),
                () -> "shadowed=" + result.shadowedResults() + " unobtainable=" + result.unobtainableUpstream());
        assertEquals(
                result.upstreamRoster(),
                result.upstreamObtainable(),
                () -> "unobtainable upstream ids: " + result.unobtainableUpstream());

        OreChunksFillableParity.Snapshot parity = OreChunksFillableParity.analyze(api, coreRecipes);
        System.out.println("ORECHUNKS_PARITY " + parity.summary());
        assertEquals(0, parity.partial(), () -> "partial: " + parity.partialIds());
        assertEquals(0, parity.missing(), () -> "missing: " + parity.missingIds());
        assertEquals(UpstreamOreChunks.ITEM_COUNT, parity.full());
        assertTrue(result.winningRecipes() >= 9);
    }
}