package io.github.imazere.galactifun.machines;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

class GalAreaProtectionLogicTest {
    @Test
    void losesPoweredWhenEnergyRunsOut() {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, 48L);
        GalAreaProtectionLogic logic = new GalAreaProtectionLogic("oxygen_sealer", node, 24L, 5);

        node.insert(24L);
        logic.tick();
        assertTrue(logic.powered());

        logic.tick();
        assertFalse(logic.powered());
        logic.tick();
        assertFalse(logic.powered());
    }

    @Test
    void disabledStopsDrawingPower() {
        EnergyNode node = EnergyNode.create(EnergyNodeType.CONSUMER, 48L);
        GalAreaProtectionLogic logic = new GalAreaProtectionLogic("cooling_unit_1", node, 24L, 1);
        node.insert(48L);
        logic.setEnabled(false);
        logic.tick();
        assertFalse(logic.powered());
        assertTrue(node.stored() >= 48L);
    }
}
