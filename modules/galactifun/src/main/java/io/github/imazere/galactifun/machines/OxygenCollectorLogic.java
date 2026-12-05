package io.github.imazere.galactifun.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Oxygen Collector: drains SF energy each tick and fills oxygen canisters on a cadence.
 *
 * <p>World atmosphere / BlockEntity wiring is still TODO.
 */
public final class OxygenCollectorLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 48L;
    public static final int TICKS_PER_CANISTER = 40;

    private final EnergyNode energy;
    private int progress;
    private int canistersFilled;

    public OxygenCollectorLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int canistersFilled() {
        return canistersFilled;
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
        if (progress >= TICKS_PER_CANISTER) {
            progress = 0;
            canistersFilled++;
        }
        return 1;
    }
}
