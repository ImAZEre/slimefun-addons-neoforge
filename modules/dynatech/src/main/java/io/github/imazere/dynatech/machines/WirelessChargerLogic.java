package io.github.imazere.dynatech.machines;

import java.util.Objects;

import io.github.imazere.dynatech.network.DynaWirelessWiring;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Drains stored energy to charge nearby player items and backfill the wireless charger channel. */
public final class WirelessChargerLogic implements TickingMachine {
    private static final int CHARGE_RADIUS = 8;

    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final DynaWirelessWiring wiring;
    private final java.util.function.Supplier<MachineLocation> location;
    private int progress;
    private int cycles;
    private long deposited;
    private long playerCharges;

    public WirelessChargerLogic(
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            DynaWirelessWiring wiring,
            java.util.function.Supplier<MachineLocation> location) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.wiring = Objects.requireNonNull(wiring, "wiring");
        this.location = Objects.requireNonNull(location, "location");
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

    public long playerCharges() {
        return playerCharges;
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
        long toPlayers =
                DynaPlayerChargeHooks.chargeNearby(location.get(), CHARGE_RADIUS, energyPerTick);
        playerCharges += toPlayers;
        long remainder = Math.max(0L, batch - toPlayers);
        if (remainder > 0) {
            wiring.depositCharger(remainder);
            deposited += remainder;
        }
        return 1;
    }
}