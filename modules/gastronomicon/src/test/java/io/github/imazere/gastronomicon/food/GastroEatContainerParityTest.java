package io.github.imazere.gastronomicon.food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.RemainingDishes;

class GastroEatContainerParityTest {
    @Test
    void soupsReturnBowl() {
        var bowl = GastroEatContainers.container(Foods.CHICKEN_SOUP).orElseThrow();
        assertTrue(bowl.vanillaItemId().orElseThrow().endsWith("bowl"));
    }

    @Test
    void drinksReturnBottle() {
        var bottle = GastroEatContainers.container(RemainingDishes.APPLE_CIDER).orElseThrow();
        assertTrue(bottle.vanillaItemId().orElseThrow().contains("glass_bottle"));
    }

    @Test
    void toastHasNoContainer() {
        assertTrue(GastroEatContainers.container(Foods.TOAST).isEmpty());
    }
}