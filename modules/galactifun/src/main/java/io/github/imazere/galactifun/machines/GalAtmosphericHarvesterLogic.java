package io.github.imazere.galactifun.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.galactifun.universe.GalPlanet;
import io.github.imazere.galactifun.universe.GalPlanetGases;
import io.github.imazere.galactifun.universe.GalUniverse;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Harvests weighted atmospheric gases (upstream {@code AtmosphericHarvester}). */
public final class GalAtmosphericHarvesterLogic implements TickingMachine {
    private static final long ENERGY_PER_TICK = 32L;
    private static final int TICKS_PER_OUTPUT = 25;

    private final EnergyNode energy;
    private final MachineLocation location;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int harvested;

    public GalAtmosphericHarvesterLogic(
            EnergyNode energy, MachineLocation location, Supplier<Optional<BlockMenu>> menu) {
        this.energy = energy;
        this.location = location;
        this.menu = menu;
    }

    public EnergyNode energy() {
        return energy;
    }

    public MachineLocation location() {
        return location;
    }

    public int harvested() {
        return harvested;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress < TICKS_PER_OUTPUT) {
            return 1;
        }
        progress = 0;
        Optional<GalPlanet> planet =
                location.dimension().flatMap(GalUniverse::byDimension);
        if (planet.isEmpty()) {
            return 1;
        }
        Optional<SlimefunItemId> gas = GalPlanetGases.randomHarvest(planet.get());
        if (gas.isEmpty()) {
            return 1;
        }
        menu.get()
                .ifPresent(
                        blockMenu ->
                                blockMenu.pushOutput(
                                        LogicalItemStack.of(gas.get(), gas.get().toString(), 1)));
        harvested++;
        return 1;
    }
}