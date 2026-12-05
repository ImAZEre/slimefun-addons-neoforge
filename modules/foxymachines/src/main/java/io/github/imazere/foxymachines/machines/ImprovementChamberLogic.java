package io.github.imazere.foxymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Improvement Chamber: drains SF energy each tick and counts upgrade cycles on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class ImprovementChamberLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 96L;
    public static final int TICKS_PER_UPGRADE = 25;

    private final EnergyNode energy;
    private int progress;
    private int upgradeCycles;

    public ImprovementChamberLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int upgradeCycles() {
        return upgradeCycles;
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
        if (progress >= TICKS_PER_UPGRADE) {
            progress = 0;
            upgradeCycles++;
        }
        return 1;
    }
}
