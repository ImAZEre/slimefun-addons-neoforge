package io.github.imazere.infinityexpansion.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical generator: inserts a fixed amount of SF energy each tick.
 *
 * <p>World conditions (sun/water/heat) are not simulated yet — always-on for API coverage.
 */
public final class EnergyGeneratorLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private long generated;

    public EnergyGeneratorLogic(EnergyNode energy, long energyPerTick) {
        this.energy = energy;
        this.energyPerTick = energyPerTick;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        long inserted = energy.insert(energyPerTick);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        return 1;
    }
}
