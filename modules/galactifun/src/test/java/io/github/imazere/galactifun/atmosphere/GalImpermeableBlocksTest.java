package io.github.imazere.galactifun.atmosphere;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GalImpermeableBlocksTest {
    @Test
    void glassAndConcreteSealRooms() {
        assertTrue(GalImpermeableBlocks.isImpermeable("minecraft:glass"));
        assertTrue(GalImpermeableBlocks.isImpermeable("minecraft:white_stained_glass"));
        assertTrue(GalImpermeableBlocks.isImpermeable("minecraft:white_concrete"));
        assertTrue(GalImpermeableBlocks.isImpermeable("minecraft:iron_door"));
        assertTrue(GalImpermeableBlocks.isImpermeable("minecraft:light"));
        assertFalse(GalImpermeableBlocks.isImpermeable("minecraft:stone"));
        assertFalse(GalImpermeableBlocks.isImpermeable("minecraft:white_concrete_powder"));
    }
}
