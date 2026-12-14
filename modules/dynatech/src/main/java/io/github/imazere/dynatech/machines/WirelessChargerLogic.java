package io.github.imazere.dynatech.machines;

import java.util.Objects;

import io.github.imazere.dynatech.network.DynaWirelessWiring;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Drains stored SF energy and deposits into the wireless charger channel buffer. */
public final class WirelessChargerLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final DynaWirelessWiring wiring;
    private int progress;
    private int cycles;
    private long deposited;

    public WirelessChargerLogic(
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            DynaWirelessWiring wiring) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.wiring = Objects.requireNonNull(wiring, "wiring");
    }

    public EnergyNode energy() {
        return energy;
    }

    public int cycles() {
        return cycles;
    }

    public long deposited() {
        return deposited;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        cycles++;
        long batch = energyPerTick * ticksPerCycle;
        wiring.depositCharger(batch);
        deposited += batch;
        return 1;
    }
}