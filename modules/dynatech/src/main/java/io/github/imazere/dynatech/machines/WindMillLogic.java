package io.github.imazere.dynatech.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Wind Mill: inserts SF energy each tick into its generator node (higher rate than water).
 */
public final class WindMillLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 24L;

    private final EnergyNode energy;
    private long generated;

    public WindMillLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        long inserted = energy.insert(ENERGY_PER_TICK);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        return 1;
    }
}
