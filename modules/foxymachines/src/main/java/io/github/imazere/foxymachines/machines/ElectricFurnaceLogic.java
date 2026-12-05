package io.github.imazere.foxymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Electric Furnace: drains SF energy each tick and counts smelt cycles on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class ElectricFurnaceLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 32L;
    public static final int TICKS_PER_SMELT = 8;

    private final EnergyNode energy;
    private int progress;
    private int smeltCycles;

    public ElectricFurnaceLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int smeltCycles() {
        return smeltCycles;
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
        if (progress >= TICKS_PER_SMELT) {
            progress = 0;
            smeltCycles++;
        }
        return 1;
    }
}
