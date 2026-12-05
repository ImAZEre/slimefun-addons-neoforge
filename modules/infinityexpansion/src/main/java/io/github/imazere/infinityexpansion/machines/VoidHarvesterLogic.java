package io.github.imazere.infinityexpansion.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Void Harvester: drains SF energy each tick and produces void bits on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class VoidHarvesterLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 120L;
    public static final int TICKS_PER_BIT = 20;

    private final EnergyNode energy;
    private int progress;
    private int bitsProduced;

    public VoidHarvesterLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int bitsProduced() {
        return bitsProduced;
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
        if (progress >= TICKS_PER_BIT) {
            progress = 0;
            bitsProduced++;
        }
        return 1;
    }
}
