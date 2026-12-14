package io.github.imazere.galactifun.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import net.minecraft.core.BlockPos;

class GalForcefieldStateTest {
    @Test
    void tracksActiveLights() {
        GalForcefieldState state = new GalForcefieldState();
        BlockPos origin = new BlockPos(1, 2, 3);
        List<BlockPos> lights = List.of(new BlockPos(2, 2, 3), new BlockPos(3, 2, 3));
        state.setActive(origin, true, lights);
        assertTrue(state.isActive(origin));
        assertEquals(2, state.lights(origin).size());
        state.clear(origin);
        assertFalse(state.isActive(origin));
    }
}