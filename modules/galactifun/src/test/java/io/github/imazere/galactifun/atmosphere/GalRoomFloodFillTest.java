package io.github.imazere.galactifun.atmosphere;

import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.core.BlockPos;

import org.junit.jupiter.api.Test;

class GalRoomFloodFillTest {
    @Test
    void emptyMaxReturnsEmpty() {
        assertTrue(GalRoomFloodFill.floodFill(null, BlockPos.ZERO, 0).isEmpty());
    }
}