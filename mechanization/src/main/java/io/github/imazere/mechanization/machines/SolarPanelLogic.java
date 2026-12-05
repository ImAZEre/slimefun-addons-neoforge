package io.github.imazere.mechanization.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Place→BE solar generator gated by {@link WorldEnvironmentView} sky access + light.
 */
public final class SolarPanelLogic implements TickingMachine {
    private final EnergyNode energy;
    private final WorldEnvironmentView world;
    private final int x;
    private final int y;
    private final int z;
    private final long energyPerTick;
    private long generated;

    public SolarPanelLogic(
            EnergyNode energy,
            WorldEnvironmentView world,
            int x,
            int y,
            int z,
            long energyPerTick) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.world = Objects.requireNonNull(world, "world");
        this.x = x;
        this.y = y;
        this.z = z;
        if (energyPerTick < 0) {
            throw new IllegalArgumentException("energyPerTick must be >= 0");
        }
        this.energyPerTick = energyPerTick;
    }

    public EnergyNode energy() {
        return energy;
    }

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        if (!world.canSeeSky(x, y, z)) {
            return 0;
        }
        int light = world.lightLevel(x, y, z).orElse(15);
        if (light < 8) {
            return 0;
        }
        long inserted = energy.insert(energyPerTick);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        return 1;
    }
}
