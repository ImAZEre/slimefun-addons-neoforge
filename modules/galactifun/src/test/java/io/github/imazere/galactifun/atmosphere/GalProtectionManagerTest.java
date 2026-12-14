package io.github.imazere.galactifun.atmosphere;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import net.minecraft.core.BlockPos;

import org.junit.jupiter.api.Test;

import io.github.imazere.galactifun.universe.GalAtmosphericEffect;

class GalProtectionManagerTest {
    @Test
    void appliesOxygenSealInsideRadius() {
        GalProtectionManager mgr = new GalProtectionManager();
        BlockPos center = new BlockPos(0, 64, 0);
        mgr.apply(
                "overworld",
                center,
                4,
                Map.of(GalAtmosphericEffect.HEAT, 3),
                true);

        assertTrue(mgr.isOxygenBlock("overworld", center));
        assertEquals(3, mgr.protectionAt("overworld", center.above(), GalAtmosphericEffect.HEAT));
        assertFalse(mgr.isOxygenBlock("overworld", center.offset(10, 0, 0)));
    }
}