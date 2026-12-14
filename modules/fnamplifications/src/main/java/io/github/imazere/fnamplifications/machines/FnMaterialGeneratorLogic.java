package io.github.imazere.fnamplifications.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Electric material generator — pushes a fixed logical output when energy is available. */
public final class FnMaterialGeneratorLogic implements TickingMachine {
    private final String name;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final boolean upstreamStyle;
    private final int baseTicksPerCycle;
    private int ticksPerCycle;
    private final LogicalItemStack output;
    private boolean broken;
    private final Supplier<Optional<BlockMenu>> menu;
    private MachineLocation location;
    private int progress;
    private int cycles;
    private int produced;

    public FnMaterialGeneratorLogic(
            String name,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            LogicalItemStack output,
            boolean broken,
            Supplier<Optional<BlockMenu>> menu) {
        this(name, energy, energyPerTick, ticksPerCycle, output, broken, menu, false);
    }

    public FnMaterialGeneratorLogic(
            String name,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            LogicalItemStack output,
            boolean broken,
            Supplier<Optional<BlockMenu>> menu,
            boolean upstreamStyle) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.upstreamStyle = upstreamStyle;
        this.baseTicksPerCycle = Math.max(1, ticksPerCycle);
        this.ticksPerCycle = this.baseTicksPerCycle;
        this.output = Objects.requireNonNull(output, "output");
        this.broken = broken;
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public String name() {
        return name;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int cycles() {
        return cycles;
    }

    public int produced() {
        return produced;
    }

    public void applyFastProduce() {
        ticksPerCycle = Math.max(1, ticksPerCycle / 2);
    }

    public void repair() {
        broken = false;
    }

    public void bind(MachineLocation location) {
        this.location = location;
    }

    public boolean upstreamStyle() {
        return upstreamStyle;
    }

    public boolean isBrokenVariant() {
        return broken;
    }

    @Override
    public int tick() {
        if (location != null) {
            if (FnMatGenPlacedUpgrades.repaired(location)) {
                broken = false;
            }
            int divisor = FnMatGenPlacedUpgrades.fastProduce(location) ? 2 : 1;
            ticksPerCycle = Math.max(1, baseTicksPerCycle / divisor);
        }
        if (broken) {
            return 0;
        }
        if (!upstreamStyle && energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        cycles++;
        menu.get().ifPresent(blockMenu -> {
            if (MenuProcessing.insertOutput(blockMenu, output) == 0) {
                produced++;
            }
        });
        return 1;
    }
}