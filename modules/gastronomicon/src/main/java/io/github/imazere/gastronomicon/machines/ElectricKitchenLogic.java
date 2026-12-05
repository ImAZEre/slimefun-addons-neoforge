package io.github.imazere.gastronomicon.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Logical Electric Kitchen consumer (craft cycles on energy cadence). */
public final class ElectricKitchenLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 32L;
    public static final int TICKS_PER_CRAFT = 16;

    private final EnergyNode energy;
    private int progress;
    private int craftCycles;

    public ElectricKitchenLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int craftCycles() {
        return craftCycles;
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
        if (progress >= TICKS_PER_CRAFT) {
            progress = 0;
            craftCycles++;
        }
        return 1;
    }
}
