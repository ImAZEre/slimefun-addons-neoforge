package io.github.imazere.fluffymachines.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Water Sprinkler: light consumer that drains a small amount of SF energy each tick.
 *
 * <p>Crop hydration / BlockEntity wiring is TODO; this tracks spray ticks for API smoke tests.
 */
public final class WaterSprinklerLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 8L;

    private final EnergyNode energy;
    private int sprays;

    public WaterSprinklerLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int sprays() {
        return sprays;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        sprays++;
        return 1;
    }
}
