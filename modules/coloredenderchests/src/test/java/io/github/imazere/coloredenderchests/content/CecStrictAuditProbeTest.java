package io.github.imazere.coloredenderchests.content;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.coloredenderchests.ColoredEnderChests;
import io.github.imazere.coloredenderchests.items.UpstreamColoredChests;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: all 16³ SMALL/BIG altar recipes must win {@link
 * io.github.imazere.slimefun.api.recipe.RecipeRegistry#findCrafting} for their shaped RGB grids,
 * and every upstream chest id must be survival-obtainable.
 */
class CecStrictAuditProbeTest {
    @Test
    void upstreamAltarRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        ColoredEnderChestsContent.register(
                api,
                new MinecraftItemBridge(
                        ColoredEnderChests.MOD_ID,
                        DeferredRegister.createItems(ColoredEnderChests.MOD_ID),
                        DeferredRegister.createBlocks(ColoredEnderChests.MOD_ID)));

        CecRecipeAudit.Result result = CecRecipeAudit.analyze(api, coreRecipes);
        assertEquals(
                UpstreamColoredChests.COMBOS,
                result.smallWinning(),
                () -> "small shadowed=" + result.smallShadowed() + " sample=" + result.shadowedSmall().stream()
                        .limit(5)
                        .toList());
        assertEquals(0, result.smallShadowed());
        assertEquals(UpstreamColoredChests.COMBOS, result.bigWinning());
        assertEquals(0, result.bigShadowed());
        assertEquals(
                UpstreamColoredChests.COMBOS,
                result.smallObtainable(),
                () -> "unobtainable small sample="
                        + result.unobtainableSmall().stream().limit(5).toList());
        assertEquals(
                UpstreamColoredChests.COMBOS,
                result.bigObtainable(),
                () -> "unobtainable big sample="
                        + result.unobtainableBig().stream().limit(5).toList());
    }
}