package io.github.imazere.gastronomicon.food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Upstream GastroFoodBuilder hunger/saturation and effect probe gate. */
class GastroFoodStatsParityTest {
    @Test
    void gastroFoodEdiblesHaveRegisteredComponents() {
        SlimefunApi api = registered();
        assertEquals(136, GastroFoodEdibles.IDS.size());
        for (SlimefunItemId id : GastroFoodEdibles.IDS) {
            assertTrue(api.foods().get(id).isPresent(), "missing food component: " + id);
        }
        assertFalse(api.foods().get(Foods.TOAST).isPresent());
        assertFalse(api.foods().get(RemainingDishes.RICE).isPresent());
    }

    @Test
    void upstreamHungerAndSaturationOnSampleDishes() {
        FoodComponent curry = food(RemainingDishes.CURRY_RICE);
        assertEquals(10, curry.nutrition());
        assertEquals(10.0f, curry.saturation());

        FoodComponent salad = food(Foods.GREEK_SALAD);
        assertEquals(7, salad.nutrition());
        assertEquals(7.0f, salad.saturation());
    }

    @Test
    void dropsInventedPathHeuristicEffects() {
        FoodComponent chickenSoup = food(Foods.CHICKEN_SOUP);
        assertTrue(chickenSoup.effects().isEmpty());
        FoodComponent wine = food(RemainingDishes.RED_WINE);
        assertTrue(
                wine.effects().stream()
                        .anyMatch(e -> e.potionId().equals("minecraft:nausea") && e.amplifier() == 2));
    }

    @Test
    void everyGastroFoodEdibleHasUpstreamStats() {
        List<SlimefunItemId> missing = new ArrayList<>();
        for (SlimefunItemId id : GastroFoodEdibles.IDS) {
            if (GastroUpstreamFoodStats.get(id).isEmpty()) {
                missing.add(id);
            }
        }
        assertEquals(List.of(), missing);
    }

    private static FoodComponent food(SlimefunItemId id) {
        return registered().foods().get(id).orElseThrow();
    }

    private static SlimefunApi registered() {
        SlimefunApi api = SlimefunApi.createDefault();
        DeferredRegister.Items items = DeferredRegister.createItems(Gastronomicon.MOD_ID);
        DeferredRegister.Blocks blocks = DeferredRegister.createBlocks(Gastronomicon.MOD_ID);
        MinecraftItemBridge bridge = new MinecraftItemBridge(Gastronomicon.MOD_ID, items, blocks);
        GastroContent.register(api, bridge);
        return api;
    }
}