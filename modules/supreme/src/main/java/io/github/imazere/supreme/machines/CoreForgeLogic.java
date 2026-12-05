package io.github.imazere.supreme.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Core Forge: drains SF energy each tick and refines cores on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class CoreForgeLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 128L;
    public static final int TICKS_PER_CORE = 20;

    private final EnergyNode energy;
    private int progress;
    private int coresRefined;

    public CoreForgeLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int coresRefined() {
        return coresRefined;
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
        if (progress >= TICKS_PER_CORE) {
            progress = 0;
            coresRefined++;
        }
        return 1;
    }
}
