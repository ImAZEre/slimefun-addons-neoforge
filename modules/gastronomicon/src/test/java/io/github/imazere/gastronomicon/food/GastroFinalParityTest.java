package io.github.imazere.gastronomicon.food;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.Foods;

class GastroFinalParityTest {
    @Test
    void proficiencyUnlocksTrainerAfterTenEats() {
        UUID player = UUID.randomUUID();
        assertFalse(GastroProficiency.canTrain(player, Foods.TOAST));
        for (int i = 0; i < GastroProficiency.TRAIN_THRESHOLD; i++) {
            GastroProficiency.recordEat(player, Foods.TOAST);
        }
        assertTrue(GastroProficiency.canTrain(player, Foods.TOAST));
        assertFalse(GastroProficiency.isPerfectTier(player, Foods.TOAST));
        for (int i = 0; i < GastroProficiency.TRAIN_THRESHOLD; i++) {
            GastroProficiency.recordEat(player, Foods.TOAST);
        }
        assertTrue(GastroProficiency.isPerfectTier(player, Foods.TOAST));
    }
}