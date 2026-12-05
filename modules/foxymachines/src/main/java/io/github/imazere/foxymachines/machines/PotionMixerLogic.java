package io.github.imazere.foxymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

public final class PotionMixerLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 28L;
    public static final int TICKS_PER_MIX = 12;

    private final EnergyNode energy;
    private int progress;
    private int mixCycles;

    public PotionMixerLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int mixCycles() {
        return mixCycles;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress >= TICKS_PER_MIX) {
            progress = 0;
            mixCycles++;
        }
        return 1;
    }
}
