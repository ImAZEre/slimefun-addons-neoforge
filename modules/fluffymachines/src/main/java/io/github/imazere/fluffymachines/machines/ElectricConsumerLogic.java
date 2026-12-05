package io.github.imazere.fluffymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Generic logical electric consumer: drains {@code energyPerTick} each tick and counts completed
 * cycles every {@code ticksPerCycle} successful drains.
 *
 * <p>World BlockEntity / inventory wiring is TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs for the full FM catalog.
 */
public final class ElectricConsumerLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final String name;
    private int progress;
    private int cycles;

    public ElectricConsumerLogic(String name, EnergyNode energy, long energyPerTick, int ticksPerCycle) {
        this.name = name;
        this.energy = energy;
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
    }

    public String name() {
        return name;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public int cycles() {
        return cycles;
    }

    public int progress() {
        return progress;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress >= ticksPerCycle) {
            progress = 0;
            cycles++;
        }
        return 1;
    }
}
