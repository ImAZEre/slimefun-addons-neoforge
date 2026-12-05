package io.github.imazere.fluffymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Dust Fabricator: drains SF energy each tick and counts fabrications on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class DustFabricatorLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 40L;
    public static final int TICKS_PER_FABRICATION = 10;

    private final EnergyNode energy;
    private int progress;
    private int fabrications;

    public DustFabricatorLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int fabrications() {
        return fabrications;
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
        if (progress >= TICKS_PER_FABRICATION) {
            progress = 0;
            fabrications++;
        }
        return 1;
    }
}
