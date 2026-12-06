package io.github.imazere.mechanization.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Place→BE lightning generator gated by sky access + rain/thunder from {@link WorldEnvironmentView}.
 */
public final class LightningGeneratorLogic implements TickingMachine {
    private final EnergyNode energy;
    private final WorldEnvironmentView world;
    private final int x;
    private final int y;
    private final int z;
    private final long energyPerTick;
    private long generated;

    public LightningGeneratorLogic(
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

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        if (!world.canSeeSky(x, y, z)) {
            return 0;
        }
        long amount =
                world.isThundering()
                        ? energyPerTick
                        : world.isRaining() ? energyPerTick / 2 : 0L;
        if (amount <= 0) {
            return 0;
        }
        long inserted = energy.insert(amount);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        return 1;
    }
}
