package io.github.imazere.galactifun.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import org.junit.jupiter.api.Test;

class GalForcefieldLineTest {
    @Test
    void stopsAtSolidAndCapsAtSixtyFour() {
        BlockPos origin = new BlockPos(0, 64, 0);
        var open = GalForcefieldLine.lights(origin, Direction.EAST, pos -> pos.getX() >= 10);
        assertEquals(9, open.size());
        assertEquals(new BlockPos(1, 64, 0), open.getFirst());

        var longLine = GalForcefieldLine.lights(origin, Direction.NORTH, pos -> false);
        assertEquals(GalForcefieldLine.MAX_LENGTH, longLine.size());
        assertTrue(longLine.getLast().getZ() < origin.getZ());
    }
}
