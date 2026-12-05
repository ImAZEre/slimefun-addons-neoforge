package io.github.imazere.dynatech.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Growth Chamber: drains SF energy each tick and increments growth cycles on a cadence.
 *
 * <p>MK1 and MK2 share this class with different energy / cadence constants. World inventory /
 * plant wiring is still TODO.
 */
public final class GrowthChamberLogic implements TickingMachine {
    public static final long MK1_ENERGY_PER_TICK = 32L;
    public static final int MK1_TICKS_PER_CYCLE = 20;
    public static final long MK2_ENERGY_PER_TICK = 48L;
    public static final int MK2_TICKS_PER_CYCLE = 10;

    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private int progress;
    private int growthCycles;

    public GrowthChamberLogic(EnergyNode energy, long energyPerTick, int ticksPerCycle) {
        this.energy = energy;
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = ticksPerCycle;
    }

    public static GrowthChamberLogic mk1(EnergyNode energy) {
        return new GrowthChamberLogic(energy, MK1_ENERGY_PER_TICK, MK1_TICKS_PER_CYCLE);
    }

    public static GrowthChamberLogic mk2(EnergyNode energy) {
        return new GrowthChamberLogic(energy, MK2_ENERGY_PER_TICK, MK2_TICKS_PER_CYCLE);
    }

    public EnergyNode energy() {
        return energy;
    }

    public long energyPerTick() {
        return energyPerTick;
    }

    public int ticksPerCycle() {
        return ticksPerCycle;
    }

    public int progress() {
        return progress;
    }

    public int growthCycles() {
        return growthCycles;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress >= ticksPerCycle) {
            progress = 0;
            growthCycles++;
        }
        return 1;
    }
}
