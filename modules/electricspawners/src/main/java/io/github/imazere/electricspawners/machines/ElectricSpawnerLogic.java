package io.github.imazere.electricspawners.machines;

import java.util.Objects;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.EntityAssemblerLogic;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Upstream {@code ElectricSpawner} mechanics: 2048 J buffer, 240 J per mob, enable gate, max-6 cap,
 * spawn attempt every 3 global ticks.
 */
public final class ElectricSpawnerLogic implements TickingMachine {
    public static final long ENERGY_CAPACITY = 2048L;
    public static final long ENERGY_PER_SPAWN = 240L;
    public static final int MAX_ENTITY_CAP = 6;
    public static final int TICK_INTERVAL = 3;

    private final String name;
    private final EnergyNode energy;
    private final String entityId;
    private final Supplier<MachineLocation> location;
    private final EntityAssemblerLogic.SpawnActor spawnActor;
    private boolean enabled;
    private int spawns;

    public ElectricSpawnerLogic(
            String name,
            EnergyNode energy,
            String entityId,
            Supplier<MachineLocation> location,
            EntityAssemblerLogic.SpawnActor spawnActor) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.entityId = Objects.requireNonNull(entityId, "entityId");
        this.location = Objects.requireNonNull(location, "location");
        this.spawnActor = Objects.requireNonNull(spawnActor, "spawnActor");
    }

    public String name() {
        return name;
    }

    public EnergyNode energy() {
        return energy;
    }

    public String entityId() {
        return entityId;
    }

    public boolean enabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int spawns() {
        return spawns;
    }

    @Override
    public int tick() {
        if (ElectricSpawnerGlobalClock.lifetime() % TICK_INTERVAL != 0) {
            return 0;
        }
        if (!enabled) {
            return 0;
        }
        if (energy.stored() < ENERGY_PER_SPAWN) {
            return 0;
        }
        MachineLocation origin = location.get();
        if (ElectricSpawnerWorld.nearbyCount(origin, entityId) > MAX_ENTITY_CAP) {
            return 0;
        }
        if (energy.extract(ENERGY_PER_SPAWN) < ENERGY_PER_SPAWN) {
            return 0;
        }
        if (spawnActor.spawn(origin, entityId)) {
            spawns++;
        }
        return 1;
    }
}