package io.github.imazere.galactifun.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Upstream forcefield: 64 J per Slimefun tick while active. */
public final class GalForcefieldLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 64L;
    public static final long CAPACITY = 256L;
    public static final int ENERGY_INTERVAL = 10;

    private final EnergyNode energy;
    private final int energyInterval;
    private int cadence;
    private boolean active;
    private boolean needsDeactivate;

    public GalForcefieldLogic(EnergyNode energy) {
        this(energy, ENERGY_INTERVAL);
    }

    public GalForcefieldLogic(EnergyNode energy, int energyInterval) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyInterval = Math.max(1, energyInterval);
    }

    public boolean active() {
        return active;
    }

    public boolean consumeDeactivateRequest() {
        boolean request = needsDeactivate;
        needsDeactivate = false;
        return request;
    }

    public void setActive(boolean active) {
        this.active = active;
        if (!active) {
            needsDeactivate = false;
        }
    }

    public boolean toggle() {
        setActive(!active);
        return active;
    }

    @Override
    public int tick() {
        if (!active) {
            return 0;
        }
        cadence++;
        if (cadence < energyInterval) {
            return 1;
        }
        cadence = 0;
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            active = false;
            needsDeactivate = true;
            return 0;
        }
        return 1;
    }
}
