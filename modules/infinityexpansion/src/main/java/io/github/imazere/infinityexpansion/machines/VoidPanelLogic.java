package io.github.imazere.infinityexpansion.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Place→BE void panel: generates when sky is blocked or light is low (inverse of solar panels).
 */
public final class VoidPanelLogic implements TickingMachine {
    private final EnergyNode energy;
    private final WorldEnvironmentView world;
    private final int x;
    private final int y;
    private final int z;
    private final long energyPerTick;
    private long generated;

    public VoidPanelLogic(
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
        boolean dark = !world.canSeeSky(x, y, z) || world.lightLevel(x, y, z).orElse(15) < 8;
        if (!dark) {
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
