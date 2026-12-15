package io.github.imazere.supreme.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Generator that only inserts energy when {@link SupremeGenerationType} world checks pass. */
public final class ElementalGeneratorLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final SupremeGenerationType type;
    private final WorldEnvironmentView world;
    private final int x;
    private final int y;
    private final int z;
    private long generated;

    public ElementalGeneratorLogic(
            EnergyNode energy,
            long energyPerTick,
            SupremeGenerationType type,
            WorldEnvironmentView world,
            int x,
            int y,
            int z) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.type = Objects.requireNonNull(type, "type");
        this.world = Objects.requireNonNull(world, "world");
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public SupremeGenerationType generationType() {
        return type;
    }

    public long generated() {
        return generated;
    }

    public EnergyNode energy() {
        return energy;
    }

    @Override
    public int tick() {
        if (!type.allowsGeneration(world, x, y, z)) {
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