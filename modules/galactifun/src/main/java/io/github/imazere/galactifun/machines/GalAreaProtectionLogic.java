package io.github.imazere.galactifun.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Environmental protection blocks (cooling units, heaters, ion dispersers, oxygen sealer, super fan,
 * forcefield): drain energy and count active cycles; oxygen sealer bubbles are applied in {@code GalAtmosphereGameEvents}.
 */
public final class GalAreaProtectionLogic implements TickingMachine {
    private final String key;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private int progress;
    private int cycles;
    private boolean powered;

    public GalAreaProtectionLogic(String key, EnergyNode energy, long energyPerTick, int ticksPerCycle) {
        this.key = Objects.requireNonNull(key, "key");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
    }

    public String key() {
        return key;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int cycles() {
        return cycles;
    }

    /** True only while the last tick drew full power (upstream stops when energy runs out). */
    public boolean powered() {
        return powered;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            powered = false;
            progress = 0;
            return 0;
        }
        powered = true;
        progress++;
        if (progress >= ticksPerCycle) {
            progress = 0;
            cycles++;
        }
        return 1;
    }
}