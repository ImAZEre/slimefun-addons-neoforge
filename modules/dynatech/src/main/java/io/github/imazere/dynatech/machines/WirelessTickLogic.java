package io.github.imazere.dynatech.machines;

import java.util.Objects;

import io.github.imazere.dynatech.network.DynaWirelessWiring;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Distributes energy across the DynaTech wireless energy channel each tick. */
public final class WirelessTickLogic implements TickingMachine {
    private final DynaWirelessWiring wiring;
    private final long pullAmount;
    private long transferred;

    public WirelessTickLogic(DynaWirelessWiring wiring, long pullAmount) {
        this.wiring = Objects.requireNonNull(wiring, "wiring");
        this.pullAmount = Math.max(1L, pullAmount);
    }

    public long transferred() {
        return transferred;
    }

    public DynaWirelessWiring wiring() {
        return wiring;
    }

    @Override
    public int tick() {
        long moved = wiring.distributeEnergyTick(pullAmount);
        if (moved > 0) {
            transferred += moved;
        }
        return 1;
    }
}