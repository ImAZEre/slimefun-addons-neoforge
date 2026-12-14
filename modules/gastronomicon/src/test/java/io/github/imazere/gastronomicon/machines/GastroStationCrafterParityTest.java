package io.github.imazere.gastronomicon.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.gastronomicon.food.GastroPerfectCrafts;
import io.github.imazere.gastronomicon.food.GastroProficiency;
import io.github.imazere.slimefun.api.machine.MachineLocation;

class GastroStationCrafterParityTest {
    private static final UUID PLAYER = UUID.fromString("00000000-0000-0000-0000-0000000000ab");
    private static final MachineLocation LOC = MachineLocation.of("overworld", 1, 64, 2);

    @AfterEach
    void reset() {
        GastroStationCrafterStore.clearForTests();
        GastroProficiency.resetForTests();
    }

    @Test
    void storeAttributesPlayerToWorkstationLocation() {
        GastroStationCrafterStore.touch(LOC, PLAYER);
        assertEquals(PLAYER, GastroStationCrafterStore.playerAt(LOC).orElseThrow());
    }

    @Test
    void attributedPlayerEnablesPerfectCraftResolve() {
        GastroStationCrafterStore.touch(LOC, PLAYER);
        for (int i = 0; i < GastroProficiency.TRAIN_THRESHOLD * 2; i++) {
            GastroProficiency.recordCraft(PLAYER, Foods.CHICKEN_SOUP);
        }
        assertEquals(
                GastroPerfectFoods.perfectId(Foods.CHICKEN_SOUP),
                GastroPerfectCrafts.resolveCraftResult(
                        Foods.CHICKEN_SOUP,
                        GastroStationCrafterStore.playerAt(LOC)));
    }
}