package io.github.imazere.galactifun.machines;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

class GalFusionReactorLogicTest {
    @Test
    void generatesOnlyWhilePelletBurns() {
        EnergyNode node = EnergyNode.create(EnergyNodeType.GENERATOR, GalFusionReactorLogic.ENERGY_PER_TICK * 4);
        GalFusionReactorLogic reactor = new GalFusionReactorLogic(node);

        assertEquals(0, reactor.tick());
        reactor.chargeFromPellet();
        assertEquals(1, reactor.tick());
        assertEquals(GalFusionReactorLogic.ENERGY_PER_TICK, reactor.generated());
    }
}