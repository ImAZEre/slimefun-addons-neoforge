package io.github.imazere.galactifun.atmosphere;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import net.minecraft.core.BlockPos;

import org.junit.jupiter.api.Test;

class GalRoomFloodFillTest {
    @Test
    void emptyMaxReturnsEmpty() {
        assertTrue(GalRoomFloodFill.floodFill(null, BlockPos.ZERO, 0).isEmpty());
    }

    @Test
    void glassWallsBoundASealedRoom() {
        Set<BlockPos> glass = new HashSet<>();
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }
                    if (Math.abs(x) == 1 || Math.abs(y) == 1 || Math.abs(z) == 1) {
                        glass.add(new BlockPos(x, y, z));
                    }
                }
            }
        }
        var filled = GalRoomFloodFill.floodFill(BlockPos.ZERO, 8, glass::contains);
        assertTrue(filled.isPresent());
        assertEquals(1, filled.get().size());
        assertTrue(filled.get().contains(BlockPos.ZERO));
    }
}
