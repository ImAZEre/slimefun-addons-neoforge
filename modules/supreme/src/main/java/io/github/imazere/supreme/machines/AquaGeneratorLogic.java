package io.github.imazere.supreme.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.FluidKind;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Place→BE aqua generator gated by adjacent / waterlogged water via {@link WorldEnvironmentView}. */
public final class AquaGeneratorLogic implements TickingMachine {
    private final EnergyNode energy;
    private final WorldEnvironmentView world;
    private final int x;
    private final int y;
    private final int z;
    private final long energyPerTick;
    private long generated;

    public AquaGeneratorLogic(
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

    public EnergyNode energy() {
        return energy;
    }

    @Override
    public int tick() {
        boolean wet =
                world.countAdjacentFluid(x, y, z, FluidKind.WATER) > 0 || world.isWaterlogged(x, y, z);
        if (!wet) {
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
