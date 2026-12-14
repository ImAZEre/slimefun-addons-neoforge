package io.github.imazere.galactifun.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Protecting blocks: enable toggle + energy per Slimefun tick. Flood application lives in
 * {@code GalGameplayGameEvents}.
 */
public final class GalAreaProtectionLogic implements TickingMachine {
    public static final int ENERGY_INTERVAL = 10;

    private final String key;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final int energyInterval;
    private int cadence;
    private int progress;
    private int cycles;
    private boolean powered;
    private boolean enabled = true;

    public GalAreaProtectionLogic(String key, EnergyNode energy, long energyPerTick, int ticksPerCycle) {
        this(key, energy, energyPerTick, ticksPerCycle, 1);
    }

    public GalAreaProtectionLogic(
            String key, EnergyNode energy, long energyPerTick, int ticksPerCycle, int energyInterval) {
        this.key = Objects.requireNonNull(key, "key");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.energyInterval = Math.max(1, energyInterval);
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

    public boolean powered() {
        return powered;
    }

    public boolean enabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if (!enabled) {
            powered = false;
        }
    }

    public boolean toggleEnabled() {
        setEnabled(!enabled);
        return enabled;
    }

    @Override
    public int tick() {
        if (!enabled) {
            powered = false;
            progress = 0;
            return 0;
        }
        cadence++;
        if (cadence < energyInterval) {
            return powered ? 1 : 0;
        }
        cadence = 0;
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
