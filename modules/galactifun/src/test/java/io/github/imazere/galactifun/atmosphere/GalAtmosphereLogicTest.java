package io.github.imazere.galactifun.atmosphere;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.github.imazere.galactifun.atmosphere.GalProtectionManager;
import io.github.imazere.galactifun.universe.GalUniverse;

class GalAtmosphereLogicTest {
    @Test
    void moonWithoutOxygenDealsDamage() {
        GalSpaceSuitState suits = new GalSpaceSuitState();
        UUID player = UUID.randomUUID();
        suits.setOxygen(player, 0);

        var result =
                GalAtmosphereLogic.tickPlanet(
                        GalUniverse.byId("moon").orElseThrow(),
                        suits,
                        new GalProtectionManager(),
                        "galactifun:moon",
                        net.minecraft.core.BlockPos.ZERO,
                        player,
                        false,
                        20);
        assertTrue(result.suffocating());
        assertTrue(result.damage() >= 2);
    }

    @Test
    void sealedAreaSkipsOxygenDrain() {
        GalSpaceSuitState suits = new GalSpaceSuitState();
        UUID player = UUID.randomUUID();
        suits.setOxygen(player, 0);

        var result =
                GalAtmosphereLogic.tickPlanet(
                        GalUniverse.byId("moon").orElseThrow(),
                        suits,
                        new GalProtectionManager(),
                        "galactifun:moon",
                        net.minecraft.core.BlockPos.ZERO,
                        player,
                        true,
                        20);
        assertFalse(result.suffocating());
    }

    @Test
    void canisterRefillRestoresBreath() {
        GalSpaceSuitState suits = new GalSpaceSuitState();
        UUID player = UUID.randomUUID();
        suits.setOxygen(player, 0);
        suits.addOxygen(player, 400);
        assertTrue(suits.consumeOxygen(player, 20));
        assertEquals(399, suits.oxygen(player));
    }
}