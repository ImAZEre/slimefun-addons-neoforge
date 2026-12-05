package io.github.imazere.fluffymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Generator Core: inserts SF energy each tick into its generator node.
 *
 * <p>World BlockEntity / fuel wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class GeneratorCoreLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 32L;

    private final EnergyNode energy;
    private int ticksGenerated;
    private long generated;

    public GeneratorCoreLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int ticksGenerated() {
        return ticksGenerated;
    }

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        long inserted = energy.insert(ENERGY_PER_TICK);
        if (inserted <= 0) {
            return 0;
        }
        ticksGenerated++;
        generated += inserted;
        return 1;
    }
}
