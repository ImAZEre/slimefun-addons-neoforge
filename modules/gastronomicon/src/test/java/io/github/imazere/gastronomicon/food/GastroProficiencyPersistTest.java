package io.github.imazere.gastronomicon.food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.Foods;

class GastroProficiencyPersistTest {
    private static final UUID PLAYER = UUID.fromString("00000000-0000-0000-0000-0000000000f1");

    @AfterEach
    void reset() {
        GastroProficiency.resetForTests();
    }

    @Test
    void savedDataRoundTripsScores() {
        GastroProficiency.setPersistHook(() -> {});
        for (int i = 0; i < GastroProficiency.TRAIN_THRESHOLD + 3; i++) {
            GastroProficiency.recordEat(PLAYER, Foods.TOAST);
        }
        GastroProficiencySavedData data = new GastroProficiencySavedData();
        data.pullFromRuntime();

        GastroProficiency.resetForTests();
        assertEquals(0, GastroProficiency.score(PLAYER, Foods.TOAST));
        data.pushToRuntime();
        assertEquals(GastroProficiency.TRAIN_THRESHOLD + 3, GastroProficiency.score(PLAYER, Foods.TOAST));
        assertTrue(GastroProficiency.canTrain(PLAYER, Foods.TOAST));
    }
}