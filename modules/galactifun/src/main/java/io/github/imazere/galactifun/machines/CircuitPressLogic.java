package io.github.imazere.galactifun.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Circuit Press: drains SF energy each tick and produces circuits on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class CircuitPressLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 64L;
    public static final int TICKS_PER_CIRCUIT = 20;

    private final EnergyNode energy;
    private int progress;
    private int circuitsProduced;

    public CircuitPressLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int circuitsProduced() {
        return circuitsProduced;
    }

    public int progress() {
        return progress;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress >= TICKS_PER_CIRCUIT) {
            progress = 0;
            circuitsProduced++;
        }
        return 1;
    }
}
