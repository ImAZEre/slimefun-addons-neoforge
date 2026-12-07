package io.github.imazere.galactifun.machines;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.fluid.FluidStack;
import io.github.imazere.slimefun.api.fluid.FluidTank;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Oxygen Collector: drains SF energy each tick and fills an oxygen fluid tank (and canister
 * counter) on a cadence.
 */
public final class OxygenCollectorLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 48L;
    public static final int TICKS_PER_CANISTER = 40;
    public static final String OXYGEN_FLUID_ID = "galactifun:oxygen";
    public static final long OXYGEN_PER_CANISTER_MB = 1_000L;
    public static final long TANK_CAPACITY_MB = 8_000L;

    private final EnergyNode energy;
    private final FluidTank oxygenTank;
    private int progress;
    private int canistersFilled;
    private long oxygenProducedMb;

    public OxygenCollectorLogic(EnergyNode energy) {
        this(energy, FluidTank.create(TANK_CAPACITY_MB, OXYGEN_FLUID_ID));
    }

    public OxygenCollectorLogic(EnergyNode energy, FluidTank oxygenTank) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.oxygenTank = Objects.requireNonNull(oxygenTank, "oxygenTank");
    }

    public EnergyNode energy() {
        return energy;
    }

    public FluidTank oxygenTank() {
        return oxygenTank;
    }

    public int canistersFilled() {
        return canistersFilled;
    }

    public long oxygenProducedMb() {
        return oxygenProducedMb;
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
        if (progress < TICKS_PER_CANISTER) {
            return 1;
        }
        progress = 0;
        long free = oxygenTank.freeCapacityMb();
        if (free <= 0) {
            return 0;
        }
        long fill = Math.min(OXYGEN_PER_CANISTER_MB, free);
        long inserted = oxygenTank.insert(FluidStack.of(OXYGEN_FLUID_ID, fill));
        if (inserted <= 0) {
            return 0;
        }
        oxygenProducedMb += inserted;
        canistersFilled++;
        return 1;
    }

    public Optional<String> acceptedFluidId() {
        return Optional.of(OXYGEN_FLUID_ID);
    }
}
