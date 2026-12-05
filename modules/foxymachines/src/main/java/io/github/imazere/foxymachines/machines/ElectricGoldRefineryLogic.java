package io.github.imazere.foxymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

public final class ElectricGoldRefineryLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 36L;
    public static final int TICKS_PER_REFINE = 10;

    private final EnergyNode energy;
    private int progress;
    private int refineCycles;

    public ElectricGoldRefineryLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int refineCycles() {
        return refineCycles;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress >= TICKS_PER_REFINE) {
            progress = 0;
            refineCycles++;
        }
        return 1;
    }
}
