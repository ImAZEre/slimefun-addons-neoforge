package io.github.imazere.supreme.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Supreme Smeltery: drains SF energy each tick and smelts alloys on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class SupremeSmelteryLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 160L;
    public static final int TICKS_PER_ALLOY = 15;

    private final EnergyNode energy;
    private int progress;
    private int alloysSmelted;

    public SupremeSmelteryLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int alloysSmelted() {
        return alloysSmelted;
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
        if (progress >= TICKS_PER_ALLOY) {
            progress = 0;
            alloysSmelted++;
        }
        return 1;
    }
}
