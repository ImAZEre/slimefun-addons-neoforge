package io.github.imazere.foxymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Improvement Forge: drains SF energy each tick and counts forge cycles on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs for place→BE {@code MachineDefinition}.
 */
public final class ImprovementForgeLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 64L;
    public static final int TICKS_PER_FORGE = 20;

    private final EnergyNode energy;
    private int progress;
    private int forgeCycles;

    public ImprovementForgeLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int forgeCycles() {
        return forgeCycles;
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
        if (progress >= TICKS_PER_FORGE) {
            progress = 0;
            forgeCycles++;
        }
        return 1;
    }
}
