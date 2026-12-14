package io.github.imazere.galactifun.travel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import net.minecraft.core.BlockPos;

import org.junit.jupiter.api.Test;

class GalStargateNetworkTest {
    @Test
    void pairsTwoActiveEndpointsUnderSameAddress() {
        GalStargateNetwork net = new GalStargateNetwork();
        net.register("alpha", "overworld", new BlockPos(1, 64, 1), true);
        net.register("alpha", "galactifun:moon", new BlockPos(5, 70, 5), true);

        var target = net.travelTarget("alpha", "overworld", new BlockPos(1, 64, 1));
        assertTrue(target.isPresent());
        assertEquals("galactifun:moon", target.get().dimensionId());
        assertEquals(new BlockPos(5, 70, 5), target.get().controllerPos());
    }

    @Test
    void cyclesDialAddressesWhenNoGatesRegistered() {
        GalStargateNetwork net = new GalStargateNetwork();
        UUID player = UUID.randomUUID();
        net.cycleAddress(player);
        assertEquals("1", net.selectedAddress(player));
        net.cycleAddress(player);
        assertEquals("2", net.selectedAddress(player));
    }
}