package io.github.imazere.soundmuffler.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachineContext;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Upstream {@code SoundMufflerMachine}: 352 J buffer, 8 J/tick while enabled and charged, volume +
 * enable state for muffling.
 */
public final class SoundMufflerLogic implements TickingMachine {
    public static final int DISTANCE = 8;
    public static final long ENERGY_CAPACITY = 352L;
    public static final long ENERGY_PER_TICK = 8L;
    public static final int DEFAULT_VOLUME = 10;
    public static final int MIN_VOLUME = 0;
    public static final int MAX_VOLUME = 100;

    private final EnergyNode energy;
    private final MachineLocation location;
    private boolean enabled;
    private int volume;

    public SoundMufflerLogic(PlacedMachineContext context) {
        this.energy = Objects.requireNonNull(context.requireEnergy(), "energy");
        this.location = Objects.requireNonNull(context.location(), "location");
        this.enabled = false;
        this.volume = DEFAULT_VOLUME;
    }

    /** Test / reload constructor with explicit place defaults. */
    public SoundMufflerLogic(EnergyNode energy, MachineLocation location) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.location = Objects.requireNonNull(location, "location");
        this.enabled = false;
        this.volume = DEFAULT_VOLUME;
    }

    public MachineLocation location() {
        return location;
    }

    public EnergyNode energy() {
        return energy;
    }

    public boolean enabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int volume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = Math.max(MIN_VOLUME, Math.min(MAX_VOLUME, volume));
    }

    public boolean hasOperatingCharge() {
        return energy.stored() > ENERGY_PER_TICK;
    }

    public boolean isMufflingActive() {
        return enabled && hasOperatingCharge();
    }

    @Override
    public int tick() {
        if (!enabled) {
            return 0;
        }
        if (energy.stored() <= ENERGY_PER_TICK) {
            return 0;
        }
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        return 1;
    }
}