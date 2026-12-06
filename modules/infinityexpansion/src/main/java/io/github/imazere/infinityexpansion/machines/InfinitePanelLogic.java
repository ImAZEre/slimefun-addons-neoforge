package io.github.imazere.infinityexpansion.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Place→BE infinity panel: always-on generation once placed with an environment binding
 * (no daylight gate — unlike solar panels).
 */
public final class InfinitePanelLogic implements TickingMachine {
    private final EnergyNode energy;
    private final WorldEnvironmentView world;
    private final long energyPerTick;
    private long generated;

    public InfinitePanelLogic(EnergyNode energy, WorldEnvironmentView world, long energyPerTick) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.world = Objects.requireNonNull(world, "world");
        if (energyPerTick < 0) {
            throw new IllegalArgumentException("energyPerTick must be >= 0");
        }
        this.energyPerTick = energyPerTick;
    }

    public WorldEnvironmentView world() {
        return world;
    }

    public long generated() {
        return generated;
    }

    @Override
    public int tick() {
        long inserted = energy.insert(energyPerTick);
        if (inserted <= 0) {
            return 0;
        }
        generated += inserted;
        return 1;
    }
}
