package io.github.imazere.dynatech.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.FluidKind;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Hydro / weather-sensitive generator that consults {@link WorldEnvironmentView} before inserting
 * energy (water adjacency for hydro, sky access for wind, rain bonus for weather mills).
 */
public final class EnvironmentAwareMillLogic implements TickingMachine {
    public enum Mode {
        WATER,
        HYDRO,
        WIND,
        WEATHER,
        /** Sky-access solar / panel generators (daylight when light level is known). */
        SOLAR
    }

    private final EnergyNode energy;
    private final WorldEnvironmentView world;
    private final int x;
    private final int y;
    private final int z;
    private final Mode mode;
    private final long baseEnergy;
    private long generated;

    public EnvironmentAwareMillLogic(
            EnergyNode energy,
            WorldEnvironmentView world,
            int x,
            int y,
            int z,
            Mode mode,
            long baseEnergy) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.world = Objects.requireNonNull(world, "world");
        this.x = x;
        this.y = y;
        this.z = z;
        this.mode = Objects.requireNonNull(mode, "mode");
        if (baseEnergy < 0) {
            throw new IllegalArgumentException("baseEnergy must be >= 0");
        }
        this.baseEnergy = baseEnergy;
    }

    public EnergyNode energy() {
        return energy;
    }

    public WorldEnvironmentView world() {
        return world;
    }

    public Mode mode() {
        return mode;
    }

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        long amount = switch (mode) {
            case WATER ->
                    world.countAdjacentFluid(x, y, z, FluidKind.WATER) > 0
                                    || world.isWaterlogged(x, y, z)
                            ? baseEnergy
                            : 0L;
            case HYDRO ->
                    world.countAdjacentFluid(x, y, z, FluidKind.WATER) >= 2 ? baseEnergy : 0L;
            case WIND -> world.canSeeSky(x, y, z) ? baseEnergy : 0L;
            case WEATHER -> {
                if (!world.canSeeSky(x, y, z)) {
                    yield 0L;
                }
                long bonus = world.isThundering() ? baseEnergy : world.isRaining() ? baseEnergy / 2 : 0L;
                yield bonus;
            }
            case SOLAR -> {
                if (!world.canSeeSky(x, y, z)) {
                    yield 0L;
                }
                int light = world.lightLevel(x, y, z).orElse(15);
                yield light >= 8 ? baseEnergy : 0L;
            }
        };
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
