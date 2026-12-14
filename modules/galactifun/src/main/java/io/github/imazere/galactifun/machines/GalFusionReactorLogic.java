package io.github.imazere.galactifun.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Upstream {@code FusionReactor}: one fusion pellet burns for 3 hours at 32,768 J/tick.
 */
public final class GalFusionReactorLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 32_768L;
    /** Matches upstream {@code MachineFuel} duration (60 * 60 * 3). */
    public static final int TICKS_PER_PELLET = 60 * 60 * 3;

    private final EnergyNode energy;
    private int burnTicksLeft;
    private long generated;

    public GalFusionReactorLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long generated() {
        return generated;
    }

    public int burnTicksRemaining() {
        return burnTicksLeft;
    }

    public void chargeFromPellet() {
        burnTicksLeft += TICKS_PER_PELLET;
    }

    @Override
    public int tick() {
        if (burnTicksLeft <= 0) {
            return 0;
        }
        burnTicksLeft--;
        long inserted = energy.insert(ENERGY_PER_TICK);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        return 1;
    }
}