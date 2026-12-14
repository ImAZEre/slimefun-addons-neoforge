package io.github.imazere.fastmachines.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: every FastMachines addon recipe must win {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry}
 * identity matching for its ingredients, and every upstream roster id must be survival-obtainable.
 */
class AuditRecipeProbeTest {
    @Test
    void upstreamRecipesWinMatcherAndObtainability() {
        Registered pack = registerPack();
        FastMachinesRecipeAudit.Result result = FastMachinesRecipeAudit.analyze(pack.api(), pack.coreRecipeCount());

        assertEquals(
                0,
                result.shadowedRecipes(),
                () -> "shadowed=" + result.shadowedResults() + " unobtainable=" + result.unobtainableUpstream());
        assertEquals(
                result.upstreamRoster(),
                result.upstreamObtainable(),
                () -> "unobtainable upstream ids: " + result.unobtainableUpstream());
        assertTrue(result.winningRecipes() >= result.upstreamRoster());
    }

    @Test
    void mobDataInfusersWinFindCraftingUniquely() {
        SlimefunApi api = registerPack().api();

        SlimefunRecipe infuser =
                FastMachinesRecipeAudit.recipeFor(api, UpstreamFastMachines.FAST_MOB_DATA_INFUSER)
                        .orElseThrow();
        SlimefunRecipe infuser2 =
                FastMachinesRecipeAudit.recipeFor(api, UpstreamFastMachines.FAST_MOB_DATA_INFUSER_2)
                        .orElseThrow();

        assertEquals(9, infuser.ingredients().size());
        assertEquals(9, infuser2.ingredients().size());
        assertTrue(
                FastMachinesRecipeAudit.winsCraftingIdentity(api.recipes(), infuser),
                "fast_mob_data_infuser must be identity winner of findCrafting");
        assertTrue(
                FastMachinesRecipeAudit.winsCraftingIdentity(api.recipes(), infuser2),
                "fast_mob_data_infuser_2 must be identity winner of findCrafting");
    }

    @Test
    void reportsAuthoritativeUpstreamCounts() {
        Registered pack = registerPack();
        FastMachinesRecipeAudit.Result result = FastMachinesRecipeAudit.analyze(pack.api(), pack.coreRecipeCount());
        assertEquals(24, result.upstreamRoster());
        assertEquals(24, result.upstreamObtainable());
        assertEquals(0, result.shadowedRecipes());
    }

    private record Registered(SlimefunApi api, int coreRecipeCount) {}

    private static Registered registerPack() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipeCount = api.recipes().size();
        FastMachinesContent.register(
                api,
                new MinecraftItemBridge(
                        FastMachines.MOD_ID,
                        DeferredRegister.createItems(FastMachines.MOD_ID),
                        DeferredRegister.createBlocks(FastMachines.MOD_ID)));
        return new Registered(api, coreRecipeCount);
    }
}