package io.github.imazere.gastronomicon.food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.GastroPerfectFoods;

class GastroPerfectCraftParityTest {
    private static final UUID PLAYER = UUID.fromString("00000000-0000-0000-0000-000000000001");

    @BeforeEach
    void resetScores() {
        GastroProficiency.resetForTests();
        GastroPerfectCrafts.resetRollForTests();
    }

    @Test
    void withoutPerfectTierCraftsBaseFood() {
        assertEquals(
                Foods.CHICKEN_SOUP,
                GastroPerfectCrafts.resolveCraftResult(Foods.CHICKEN_SOUP, Optional.of(PLAYER)));
    }

    @Test
    void trainedTierRollsPerfectWhenChanceSucceeds() {
        for (int i = 0; i < GastroProficiency.TRAIN_THRESHOLD; i++) {
            GastroProficiency.recordCraft(PLAYER, Foods.CHICKEN_SOUP);
        }
        GastroPerfectCrafts.setRollSupplierForTests(() -> 0.0);
        assertEquals(
                Foods.CHICKEN_SOUP,
                GastroPerfectCrafts.resolveCraftResult(Foods.CHICKEN_SOUP, Optional.of(PLAYER)));

        for (int i = 0; i < 5; i++) {
            GastroProficiency.recordCraft(PLAYER, Foods.CHICKEN_SOUP);
        }
        GastroPerfectCrafts.setRollSupplierForTests(() -> 0.49);
        assertEquals(
                GastroPerfectFoods.perfectId(Foods.CHICKEN_SOUP),
                GastroPerfectCrafts.resolveCraftResult(Foods.CHICKEN_SOUP, Optional.of(PLAYER)));
    }

    @Test
    void perfectTierSwapsToPerfectStack() {
        for (int i = 0; i < GastroProficiency.TRAIN_THRESHOLD; i++) {
            GastroProficiency.recordCraft(PLAYER, Foods.CHICKEN_SOUP);
        }
        for (int i = 0; i < GastroProficiency.TRAIN_THRESHOLD; i++) {
            GastroProficiency.recordCraft(PLAYER, Foods.CHICKEN_SOUP);
        }
        assertEquals(
                GastroPerfectFoods.perfectId(Foods.CHICKEN_SOUP),
                GastroPerfectCrafts.resolveCraftResult(Foods.CHICKEN_SOUP, Optional.of(PLAYER)));
    }

    @Test
    void nonEdibleRecipesUnchanged() {
        assertFalse(GastroFoodEdibles.isEdible(Foods.BARLEY_FLOUR));
        assertEquals(
                Foods.BARLEY_FLOUR,
                GastroPerfectCrafts.resolveCraftResult(Foods.BARLEY_FLOUR, Optional.of(PLAYER)));
    }
}