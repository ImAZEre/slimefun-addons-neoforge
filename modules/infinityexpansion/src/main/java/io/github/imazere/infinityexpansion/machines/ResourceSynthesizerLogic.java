package io.github.imazere.infinityexpansion.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Resource Synthesizer: consumes energy and counts synthesis cycles.
 */
public final class ResourceSynthesizerLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 180L;
    public static final int TICKS_PER_CYCLE = 30;

    private final EnergyNode energy;
    private int progress;
    private int cycles;

    public ResourceSynthesizerLogic(EnergyNode energy) {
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
