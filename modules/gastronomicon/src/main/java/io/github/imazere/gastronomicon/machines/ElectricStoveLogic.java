package io.github.imazere.gastronomicon.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Electric Stove: drains SF energy each tick and counts cook cycles on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class ElectricStoveLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 24L;
    public static final int TICKS_PER_COOK = 12;

    private final EnergyNode energy;
    private int progress;
    private int cookCycles;

    public ElectricStoveLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int cookCycles() {
        return cookCycles;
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
        if (progress >= TICKS_PER_COOK) {
            progress = 0;
            cookCycles++;
        }
        return 1;
    }
}
