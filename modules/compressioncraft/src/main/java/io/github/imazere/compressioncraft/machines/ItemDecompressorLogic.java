package io.github.imazere.compressioncraft.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Upstream {@code CcItemDecompressor}: consumes energy and expands 1 compressed → 8 previous.
 */
public final class ItemDecompressorLogic implements TickingMachine {
    private final String name;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int cycles;
    private int crafts;
    private LogicalItemStack lastOutput;

    public ItemDecompressorLogic(
            String name,
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            Supplier<Optional<BlockMenu>> menu) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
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

    public int crafts() {
        return crafts;
    }

    public Optional<LogicalItemStack> lastOutput() {
        return Optional.ofNullable(lastOutput);
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        if (progress < ticksPerCycle) {
            return 1;
        }
        progress = 0;
        cycles++;
        Optional<BlockMenu> live = menu.get();
        if (live.isPresent() && decompressMenu(live.get())) {
            crafts++;
        }
        return 1;
    }

    private boolean decompressMenu(BlockMenu blockMenu) {
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            MenuSlotRole role = blockMenu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = blockMenu.get(slot);
            Optional<CompressionChains.DecompressStep> step = CompressionChains.findDecompress(stack);
            if (step.isEmpty()) {
                continue;
            }
            LogicalItemStack output = step.get().output();
            if (MenuProcessing.insertOutput(blockMenu, output) != 0) {
                return false;
            }
            int left = stack.count() - 1;
            blockMenu.set(slot, left <= 0 ? LogicalItemStack.EMPTY : stack.withCount(left));
            lastOutput = output;
            return true;
        }
        return false;
    }

    public Optional<SlimefunItemId> lastSlimefunOutput() {
        if (lastOutput == null) {
            return Optional.empty();
        }
        return lastOutput.slimefunId();
    }
}
