package io.github.imazere.exoticgarden.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.machines.BushGrowthLogic;
import io.github.imazere.exoticgarden.machines.PlantBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers deepen-slice content against an in-memory {@link SlimefunApi} and exercises bush growth
 * ticks.
 */
class ExoticContentTest {
    @Test
    void registersPlantsFoodsAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExoticGarden.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExoticGarden.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExoticGarden.MOD_ID, items, blocks);

        PlantBehaviors behaviors = ExoticContent.register(api, bridge);

        assertTrue(api.items().contains(Plants.GRAPE));
        assertTrue(api.items().contains(Plants.RASPBERRY));
        assertTrue(api.items().contains(Plants.CABBAGE));
        assertTrue(api.items().contains(Plants.PINEAPPLE));
        assertTrue(api.items().contains(Plants.RASPBERRY_BUSH));
        assertTrue(api.items().contains(Plants.ELDERBERRY_BUSH));
        assertTrue(api.items().contains(Foods.RASPBERRY_JUICE));
        assertTrue(api.items().contains(Foods.ICED_TEA));
        assertTrue(api.items().contains(Foods.JELLY_SANDWICH));
        assertTrue(api.items().contains(Foods.PINEAPPLE_JUICE));
        // 14 plants/berries + 6 bushes + 14 foods/drinks/misc
        assertEquals(34, api.items().size());
        assertEquals(34, bridge.size());
        assertTrue(api.recipes().getType(Foods.HARVEST_BUSH.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.BREAKING_GRASS.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.JUICER.id()).isPresent());
        assertTrue(api.recipes().size() >= 25);
        assertEquals(3, api.ticker().size());
        assertEquals(3, behaviors.bushes().size());
    }

    @Test
    void bushGrowthAdvancesToHarvestReady() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExoticGarden.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExoticGarden.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExoticGarden.MOD_ID, items, blocks);

        PlantBehaviors behaviors = ExoticContent.register(api, bridge);
        BushGrowthLogic grape = behaviors.grapeBush();
        BushGrowthLogic blueberry = behaviors.blueberryBush();

        assertEquals(0, grape.harvestReady());
        assertEquals(0, blueberry.progress());

        for (int i = 0; i < BushGrowthLogic.TICKS_PER_HARVEST; i++) {
            assertTrue(api.ticker().runTick() >= 1);
        }

        assertEquals(1, grape.harvestReady());
        assertEquals(1, blueberry.harvestReady());
        assertEquals(1, behaviors.strawberryBush().harvestReady());
        assertEquals(0, grape.progress());
    }
}
