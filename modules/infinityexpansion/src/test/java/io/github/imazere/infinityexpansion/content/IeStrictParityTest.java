package io.github.imazere.infinityexpansion.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.items.UpstreamIe;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

class IeStrictParityTest {
    @Test
    void upstreamRosterIs146() {
        assertEquals(146, UpstreamIe.ITEM_COUNT);
        assertEquals(146, UpstreamIe.ALL.size());
    }

    @Test
    void recipesWinFindCraftingAndExpandObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        InfinityContent.register(api, bridge());

        IeRecipeAudit.Result audit = IeRecipeAudit.analyze(api, coreRecipes);
        assertTrue(audit.shadowedRecipes() == 0, () -> "shadowed: " + audit.shadowedResults());
        assertTrue(
                audit.upstreamObtainable() >= 80,
                () -> "obtainable " + audit.upstreamObtainable() + " unobtainable " + audit.unobtainableUpstream());

        IeParityAnalyzer.Snapshot snap = IeParityAnalyzer.analyze(api, coreRecipes);
        assertTrue(snap.full() >= 60, () -> "FULL=" + snap.full() + " PARTIAL=" + snap.partial());
        assertEquals(146, snap.full() + snap.partial());
    }

    private static MinecraftItemBridge bridge() {
        DeferredRegister.Items items = DeferredRegister.createItems(InfinityExpansion.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(InfinityExpansion.MOD_ID);
        return new MinecraftItemBridge(InfinityExpansion.MOD_ID, items, blocks);
    }
}