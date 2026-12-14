package io.github.imazere.gastronomicon.machines;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.machine.MachineLocation;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Periodic producer that inserts loot into menu outputs (fishing nets, hunting traps). */
public final class GastroPassiveProducerLogic implements TickingMachine {
    private final String name;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final int outputCount;
    private final List<LogicalItemStack> loot;
    private final Supplier<Optional<BlockMenu>> menu;
    private final Supplier<MachineLocation> location;
    private final Predicate<MachineLocation> canProduce;
    private int progress;
    private int cycles;
    private int produced;

    public GastroPassiveProducerLogic(
            String name,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            int outputCount,
            List<LogicalItemStack> loot,
            Supplier<Optional<BlockMenu>> menu,
            Supplier<MachineLocation> location,
            Predicate<MachineLocation> canProduce) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.outputCount = Math.max(1, outputCount);
        this.loot = List.copyOf(Objects.requireNonNull(loot, "loot"));
        this.menu = Objects.requireNonNull(menu, "menu");
        this.location = Objects.requireNonNull(location, "location");
        this.canProduce = Objects.requireNonNull(canProduce, "canProduce");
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
        if (!canProduce.test(location.get())) {
            return 1;
        }
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty() || loot.isEmpty()) {
            return 1;
        }
        LogicalItemStack template = loot.get(ThreadLocalRandom.current().nextInt(loot.size()));
        LogicalItemStack roll =
                template.slimefunId()
                        .map(id -> LogicalItemStack.ofSlimefun(id, outputCount))
                        .orElseGet(() -> LogicalItemStack.ofVanilla(template.vanillaItemId().orElseThrow(), outputCount));
        if (canFit(live.get(), roll) && MenuProcessing.insertOutput(live.get(), roll) == 0) {
            produced++;
        }
        return 1;
    }

    private static boolean canFit(BlockMenu menu, LogicalItemStack output) {
        if (output.isEmpty()) {
            return false;
        }
        int remaining = output.count();
        for (int slot = 0; slot < menu.size(); slot++) {
            if (!isOutputSlot(menu, slot)) {
                continue;
            }
            LogicalItemStack current = menu.get(slot);
            if (current.isEmpty()) {
                return true;
            }
            if (current.sameItem(output)) {
                remaining -= Math.min(remaining, 64 - current.count());
                if (remaining <= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isOutputSlot(BlockMenu menu, int slot) {
        MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
        return role == MenuSlotRole.OUTPUT || role == MenuSlotRole.BOTH;
    }
}