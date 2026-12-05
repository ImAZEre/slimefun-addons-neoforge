package io.github.imazere.infinityexpansion.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Cobble Press: consumes energy and advances compression stages (cobble_n → cobble_n+1).
 *
 * <p>Inventory bridging is TODO; this tracks how many compressions completed for tests/API use.
 */
public final class CobblePressLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 60L;
    public static final int TICKS_PER_COMPRESS = 10;

    private final EnergyNode energy;
    private int progress;
    private int compressions;

    public CobblePressLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int compressions() {
        return compressions;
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
        if (progress >= TICKS_PER_COMPRESS) {
            progress = 0;
            compressions++;
        }
        return 1;
    }
}
