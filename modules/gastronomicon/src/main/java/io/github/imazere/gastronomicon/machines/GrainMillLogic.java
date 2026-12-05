package io.github.imazere.gastronomicon.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Logical Grain Mill consumer (milling cycles on energy cadence). */
public final class GrainMillLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 16L;
    public static final int TICKS_PER_BATCH = 10;

    private final EnergyNode energy;
    private int progress;
    private int batchesMilled;

    public GrainMillLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int batchesMilled() {
        return batchesMilled;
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
        if (progress >= TICKS_PER_BATCH) {
            progress = 0;
            batchesMilled++;
        }
        return 1;
    }
}
