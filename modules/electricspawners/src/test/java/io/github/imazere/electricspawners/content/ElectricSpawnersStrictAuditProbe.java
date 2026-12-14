package io.github.imazere.electricspawners.content;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Regression probe: each upstream powered spawner must win {@link io.github.imazere.slimefun.api.recipe.RecipeRegistry#findCrafting}
 * on its 9-cell ECT grid and be survival-obtainable when catalog + vanilla inputs are assumed.
 */
class ElectricSpawnersStrictAuditProbe {
    @Test
    void upstreamSpawnerRecipesWinMatcherAndObtainability() {
        SlimefunApi api = SlimefunApi.createDefault();
        int coreRecipes = api.recipes().size();
        ElectricSpawnersContent.register(
                api,
                new MinecraftItemBridge(
                        ElectricSpawners.MOD_ID,
                        DeferredRegister.createItems(ElectricSpawners.MOD_ID),
                        DeferredRegister.createBlocks(ElectricSpawners.MOD_ID)));

        ElectricSpawnersRecipeAudit.Result result = ElectricSpawnersRecipeAudit.analyze(api, coreRecipes);
        System.out.println(
                "AUDIT shadowed="
                        + result.shadowedSpawnerRecipes()
                        + " winning="
                        + result.winningSpawnerRecipes()
                        + " obtainable="
                        + result.obtainableSpawners()
                        + "/"
                        + result.spawnerRoster());
        if (!result.shadowedResults().isEmpty()) {
            System.out.println("AUDIT SHADOWED=" + result.shadowedResults());
        }
        if (!result.unobtainableSpawners().isEmpty()) {
            System.out.println("AUDIT UNOBTAINABLE=" + result.unobtainableSpawners());
        }

        assertEquals(
                0,
                result.shadowedSpawnerRecipes(),
                () -> "shadowed upstream spawner recipes: " + result.shadowedResults());
        assertEquals(
                UpstreamSpawners.ITEM_COUNT,
                result.obtainableSpawners(),
                () -> "unobtainable spawners: " + result.unobtainableSpawners());
        assertEquals(UpstreamSpawners.ITEM_COUNT, result.winningSpawnerRecipes());
    }
}