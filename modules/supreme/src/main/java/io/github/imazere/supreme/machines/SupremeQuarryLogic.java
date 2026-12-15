package io.github.imazere.supreme.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Quarry consumer with configured drop table (upstream {@code getOutputQuarry}). */
public final class SupremeQuarryLogic implements TickingMachine {
    private final SlimefunItemId quarryId;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private int progress;
    private int productionTicks;

    public SupremeQuarryLogic(
            SlimefunItemId quarryId, EnergyNode energy, long energyPerTick, int ticksPerCycle) {
        this.quarryId = quarryId;
        this.energy = energy;
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
    }

    public SlimefunItemId quarryId() {
        return quarryId;
    }

    public int productionTicks() {
        return productionTicks;
    }

    public EnergyNode energy() {
        return energy;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress >= ticksPerCycle) {
            progress = 0;
            productionTicks++;
        }
        return 1;
    }
}