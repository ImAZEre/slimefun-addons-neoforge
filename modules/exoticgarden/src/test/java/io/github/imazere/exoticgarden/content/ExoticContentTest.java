package io.github.imazere.exoticgarden.content;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Registers the first-slice content pack against an in-memory {@link SlimefunApi} and deferred
 * registers (no game bootstrap required for the logical registries).
 */
class ExoticContentTest {
    @Test
    void registersPlantsFoodsAndRecipes() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(ExoticGarden.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(ExoticGarden.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(ExoticGarden.MOD_ID, items, blocks);

        ExoticContent.register(api, bridge);

        assertTrue(api.items().contains(Plants.GRAPE));
        assertTrue(api.items().contains(Plants.TOMATO));
        assertTrue(api.items().contains(Plants.GRAPE_BUSH));
        assertTrue(api.items().contains(Foods.GRAPE_JUICE));
        assertTrue(api.items().contains(Foods.STRAWBERRY_SALAD));
        // 6 plants/berries + 3 bushes + 7 foods/drinks/misc
        assertEquals(16, api.items().size());
        assertEquals(16, bridge.size());
        assertTrue(api.recipes().getType(Foods.HARVEST_BUSH.id()).isPresent());
        assertTrue(api.recipes().getType(Foods.JUICER.id()).isPresent());
        assertTrue(api.recipes().size() >= 10);
    }
}
