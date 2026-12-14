package io.github.imazere.extratools.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Upstream CobblestoneGenerator: outputs cobble when energized on global cadence. */
public final class CobblestoneGeneratorLogic implements TickingMachine {
    public static final long ENERGY_CAPACITY = 512L;
    public static final long ENERGY_PER_GENERATION = 32L;

    private final EnergyNode energy;
    private final Supplier<Optional<BlockMenu>> menu;
    private int produced;

    public CobblestoneGeneratorLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public EnergyNode energy() {
        return energy;
    }

    public int produced() {
        return produced;
    }

    @Override
    public int tick() {
        if (!CobblestoneGeneratorClock.ready()) {
            return 0;
        }
        if (energy.stored() < ENERGY_PER_GENERATION) {
            return 0;
        }
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        LogicalItemStack cobble = LogicalItemStack.ofVanilla("minecraft:cobblestone", 1);
        if (live.get().pushOutput(cobble) != 0) {
            return 0;
        }
        energy.extract(ENERGY_PER_GENERATION);
        produced++;
        return 1;
    }
}