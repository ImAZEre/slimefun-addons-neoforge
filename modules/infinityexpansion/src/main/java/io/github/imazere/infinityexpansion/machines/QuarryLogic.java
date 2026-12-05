package io.github.imazere.infinityexpansion.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Quarry: drains energy and counts ore-extraction cycles.
 */
public final class QuarryLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 300L;
    public static final int TICKS_PER_CYCLE = 40;

    private final EnergyNode energy;
    private int progress;
    private int cycles;

    public QuarryLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int cycles() {
        return cycles;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress >= TICKS_PER_CYCLE) {
            progress = 0;
            cycles++;
        }
        return 1;
    }
}
