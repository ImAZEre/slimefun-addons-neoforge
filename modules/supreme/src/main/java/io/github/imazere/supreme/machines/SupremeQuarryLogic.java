package io.github.imazere.supreme.machines;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Quarry consumer that grants weighted {@link SupremeQuarryOutputs} into its output menu. */
public final class SupremeQuarryLogic implements TickingMachine {
    private final SlimefunItemId quarryId;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final Supplier<Optional<BlockMenu>> menu;
    private final BooleanSupplier multiblockFormed;
    private int progress;
    private int produced;

    public SupremeQuarryLogic(
            SlimefunItemId quarryId,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            Supplier<Optional<BlockMenu>> menu) {
        this(quarryId, energy, energyPerTick, ticksPerCycle, menu, () -> true);
    }

    public SupremeQuarryLogic(
            SlimefunItemId quarryId,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            Supplier<Optional<BlockMenu>> menu,
            BooleanSupplier multiblockFormed) {
        this.quarryId = Objects.requireNonNull(quarryId, "quarryId");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.menu = Objects.requireNonNull(menu, "menu");
        this.multiblockFormed = Objects.requireNonNull(multiblockFormed, "multiblockFormed");
    }

    public SupremeQuarryLogic(SlimefunItemId quarryId, EnergyNode energy, long energyPerTick, int ticksPerCycle) {
        this(quarryId, energy, energyPerTick, ticksPerCycle, Optional::empty);
    }

    public SlimefunItemId quarryId() {
        return quarryId;
    }

    public int produced() {
        return produced;
    }

    public int productionTicks() {
        return produced;
    }

    public EnergyNode energy() {
        return energy;
    }

    @Override
    public int tick() {
        if (!multiblockFormed.getAsBoolean()) {
            return 0;
        }
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        List<SupremeQuarryOutputs.Drop> drops = SupremeQuarryOutputs.dropsFor(quarryId).orElse(List.of());
        if (drops.isEmpty()) {
            return 1;
        }
        SupremeQuarryOutputs.Drop drop = pick(drops);
        LogicalItemStack stack = toStack(drop);
        if (stack != null && MenuProcessing.insertOutput(live.get(), stack) == 0) {
            produced++;
        }
        return 1;
    }

    private static SupremeQuarryOutputs.Drop pick(List<SupremeQuarryOutputs.Drop> drops) {
        int total = drops.stream().mapToInt(SupremeQuarryOutputs.Drop::weight).sum();
        int roll = ThreadLocalRandom.current().nextInt(Math.max(1, total));
        int acc = 0;
        for (SupremeQuarryOutputs.Drop d : drops) {
            acc += d.weight();
            if (roll < acc) {
                return d;
            }
        }
        return drops.get(drops.size() - 1);
    }

    private static LogicalItemStack toStack(SupremeQuarryOutputs.Drop drop) {
        String id = drop.vanillaId();
        if (id.contains(":")) {
            String ns = id.substring(0, id.indexOf(':'));
            String path = id.substring(id.indexOf(':') + 1);
            if ("minecraft".equals(ns)) {
                return LogicalItemStack.ofVanilla(path, 1);
            }
            return LogicalItemStack.ofSlimefun(new SlimefunItemId(ns, path), 1);
        }
        return LogicalItemStack.ofVanilla(id, 1);
    }
}