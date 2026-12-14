package io.github.imazere.gastronomicon.food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.neoforged.neoforge.registries.DeferredRegister;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.content.GastroContent;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.machines.GastroRecipeMeta;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodEffect;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Probe: upstream GastroFood hunger/saturation/effects and container return metadata. */
class GastroFoodParityTest {
    @Test
    void registersAllUpstreamGastroFoods() {
        SlimefunApi api = registered();
        assertEquals(136, GastroFoodEdibles.IDS.size());
        for (var id : GastroFoodEdibles.IDS) {
            assertTrue(api.foods().get(id).isPresent(), "missing food component: " + id);
        }
        assertFalse(api.foods().get(Foods.TOAST).isPresent());
        assertFalse(api.foods().get(RemainingDishes.RICE).isPresent());
        assertFalse(api.foods().get(RemainingDishes.COOKED_RICE).isPresent());
    }

    @Test
    void remainingDishEdiblesUseUpstreamHungerAndSaturation() {
        FoodComponent curry = food(RemainingDishes.CURRY_RICE);
        assertEquals(10, curry.nutrition());
        assertEquals(10.0f, curry.saturation());
        assertTrue(curry.effects().stream().anyMatch(e -> e.potionId().equals("minecraft:strength")));

        FoodComponent salad = food(Foods.GREEK_SALAD);
        assertEquals(7, salad.nutrition());
        assertEquals(7.0f, salad.saturation());
        assertTrue(salad.effects().stream().anyMatch(e -> e.potionId().equals("minecraft:absorption")));
    }

    @Test
    void dropsInventedHeuristicEffects() {
        FoodComponent chickenSoup = food(Foods.CHICKEN_SOUP);
        assertTrue(chickenSoup.effects().isEmpty());
        FoodComponent chorus = food(RemainingDishes.CHORUS_ICE_CREAM);
        assertTrue(chorus.effects().isEmpty());
        FoodComponent wine = food(RemainingDishes.RED_WINE);
        assertTrue(
                wine.effects().stream()
                        .anyMatch(e -> e.potionId().equals("minecraft:nausea") && e.amplifier() == 2));
        FoodComponent carrot = food(RemainingDishes.ENCHANTED_GOLDEN_CARROT);
        assertEquals(1, carrot.effects().size());
        FoodEffect nightVision = carrot.effects().get(0);
        assertEquals("minecraft:night_vision", nightVision.potionId());
        assertEquals(18000, nightVision.durationTicks());
    }

    @Test
    void soupAndDrinksKeepContainerMetadata() {
        assertTrue(GastroRecipeMeta.container(Foods.CHICKEN_SOUP).isPresent());
        assertEquals(
                "minecraft:bowl",
                GastroRecipeMeta.container(Foods.GREEK_SALAD).orElseThrow().vanillaItemId().orElse(null));
        assertEquals(
                "minecraft:glass_bottle",
                GastroRecipeMeta.container(RemainingDishes.RED_WINE).orElseThrow().vanillaItemId().orElse(null));
    }

    private static FoodComponent food(io.github.imazere.slimefun.api.item.SlimefunItemId id) {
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
