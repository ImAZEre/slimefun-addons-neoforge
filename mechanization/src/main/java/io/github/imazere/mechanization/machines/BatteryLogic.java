package io.github.imazere.mechanization.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Capacitor / battery node. Idle ticker keeps the energy node in the network; world FE bridging
 * remains a core gap.
 */
public final class BatteryLogic implements TickingMachine {
    private final EnergyNode energy;

    public BatteryLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    @Override
    public int tick() {
        return 0;
    }
}
