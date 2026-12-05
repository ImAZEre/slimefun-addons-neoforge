package io.github.imazere.infinityexpansion.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical energy consumer with a configurable cadence / cycle counter.
 *
 * <p>Used for farms, constructors, geo quarry, simulation chamber, etc. where inventory I/O is still
 * a core gap.
 */
public final class EnergyConsumerLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private int progress;
    private int cycles;

    public EnergyConsumerLogic(EnergyNode energy, long energyPerTick, int ticksPerCycle) {
        this.energy = energy;
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = ticksPerCycle;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int cycles() {
        return cycles;
    }

    public int progress() {
        return progress;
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
