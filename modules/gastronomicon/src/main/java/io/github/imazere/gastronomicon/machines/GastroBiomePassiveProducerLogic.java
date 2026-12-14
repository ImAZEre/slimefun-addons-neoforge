package io.github.imazere.gastronomicon.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Passive producer with per-tick loot rolled from world environment (traps). */
public final class GastroBiomePassiveProducerLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final int outputCount;
    private final BiFunction<MachineLocation, Optional<WorldEnvironmentView>, LogicalItemStack> roll;
    private final Optional<WorldEnvironmentView> environment;
    private final Supplier<Optional<BlockMenu>> menu;
    private final Supplier<MachineLocation> location;
    private final Predicate<MachineLocation> canProduce;
    private int progress;
    private int cycles;
    private int produced;

    public GastroBiomePassiveProducerLogic(
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            int outputCount,
            BiFunction<MachineLocation, Optional<WorldEnvironmentView>, LogicalItemStack> roll,
            Optional<WorldEnvironmentView> environment,
            Supplier<Optional<BlockMenu>> menu,
            Supplier<MachineLocation> location,
            Predicate<MachineLocation> canProduce) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.outputCount = Math.max(1, outputCount);
        this.roll = Objects.requireNonNull(roll, "roll");
        this.environment = Objects.requireNonNull(environment, "environment");
        this.menu = Objects.requireNonNull(menu, "menu");
        this.location = Objects.requireNonNull(location, "location");
        this.canProduce = Objects.requireNonNull(canProduce, "canProduce");
    }

    public int produced() {
        return produced;
    }

    public int cycles() {
        return cycles;
    }

    @Override
    public int tick() {
        if (energyPerTick > 0 && energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        cycles++;
        MachineLocation loc = location.get();
        if (!canProduce.test(loc)) {
            return 1;
        }
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        LogicalItemStack template = roll.apply(loc, environment);
        if (template.isEmpty()) {
            return 1;
        }
        LogicalItemStack stack =
                template.slimefunId()
                        .map(id -> LogicalItemStack.ofSlimefun(id, outputCount))
                        .orElseGet(() -> LogicalItemStack.ofVanilla(template.vanillaItemId().orElseThrow(), outputCount));
        if (canFit(live.get(), stack) && MenuProcessing.insertOutput(live.get(), stack) == 0) {
            produced++;
        }
        return 1;
    }

    private static boolean canFit(BlockMenu menu, LogicalItemStack output) {
        for (int slot = 0; slot < menu.size(); slot++) {
            if (!isOutputSlot(menu, slot)) {
                continue;
            }
            LogicalItemStack current = menu.get(slot);
            if (current.isEmpty()) {
                return true;
            }
            if (current.sameItem(output)) {
                return current.count() < 64;
            }
        }
        return false;
    }

    private static boolean isOutputSlot(BlockMenu menu, int slot) {
        MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
        return role == MenuSlotRole.OUTPUT || role == MenuSlotRole.BOTH;
    }
}