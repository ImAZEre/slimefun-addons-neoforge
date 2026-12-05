package io.github.imazere.gastronomicon.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Fermenter: drains SF energy each tick and produces fermented mash on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class FermenterLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 16L;
    public static final int TICKS_PER_BATCH = 30;

    private final EnergyNode energy;
    private int progress;
    private int batchesProduced;

    public FermenterLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int batchesProduced() {
        return batchesProduced;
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
            batchesProduced++;
        }
        return 1;
    }
}
