package io.github.imazere.galactifun.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Shared logical consumer machine: drains energy each tick and counts completed cycles.
 *
 * <p>World inventory / recipe / atmosphere wiring remains TODO.
 */
public final class ConsumerLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private int progress;
    private int cycles;

    public ConsumerLogic(EnergyNode energy, long energyPerTick, int ticksPerCycle) {
        this.energy = energy;
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = ticksPerCycle;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public int ticksPerCycle() {
        return ticksPerCycle;
    }

    public int progress() {
        return progress;
    }

    public int cycles() {
        return cycles;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress >= ticksPerCycle) {
            progress = 0;
            cycles++;
        }
        return 1;
    }
}
