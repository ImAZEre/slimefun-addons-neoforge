package io.github.imazere.fluffymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Charging Bench: drains SF energy each tick and counts charge cycles on a cadence.
 *
 * <p>Item-charging inventory bridging is TODO; this tracks completed cycles for tests/API use.
 */
public final class ChargingBenchLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 80L;
    public static final int TICKS_PER_CHARGE = 5;

    private final EnergyNode energy;
    private int progress;
    private int chargeCycles;

    public ChargingBenchLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int chargeCycles() {
        return chargeCycles;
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
        if (progress >= TICKS_PER_CHARGE) {
            progress = 0;
            chargeCycles++;
        }
        return 1;
    }
}
