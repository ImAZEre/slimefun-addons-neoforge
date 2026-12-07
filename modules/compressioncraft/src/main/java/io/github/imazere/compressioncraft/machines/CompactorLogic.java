package io.github.imazere.compressioncraft.machines;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.compressioncraft.items.Materials;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Compactor tick: compresses menu inputs along the CompressionCraft dense-matter chain when energy
 * is available. Falls back to cycle counting when the menu is empty (smoke path).
 */
public final class CompactorLogic implements TickingMachine {
    private static final Map<SlimefunItemId, SlimefunItemId> CHAIN = new LinkedHashMap<>();

    static {
        CHAIN.put(Materials.COMPRESSED_COBBLESTONE, Materials.DOUBLE_COMPRESSED_COBBLESTONE);
        CHAIN.put(Materials.DOUBLE_COMPRESSED_COBBLESTONE, Materials.COMPRESSED_DIRT);
        CHAIN.put(Materials.COMPRESSED_DIRT, Materials.COMPRESSION_PLATE);
        CHAIN.put(Materials.COMPRESSION_PLATE, Materials.DENSE_MATTER);
    }

    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int cycles;
    private int crafts;
    private SlimefunItemId lastOutput;

    public CompactorLogic(
            EnergyNode energy,
            long energyPerTick,
            int ticksPerCycle,
            Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.ticksPerCycle = Math.max(1, ticksPerCycle);
        this.menu = Objects.requireNonNull(menu, "menu");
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

    public Optional<SlimefunItemId> lastOutput() {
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
        if (live.isPresent() && compressMenu(live.get())) {
            crafts++;
        }
        return 1;
    }

    private boolean compressMenu(BlockMenu blockMenu) {
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            MenuSlotRole role = blockMenu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = blockMenu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            Optional<SlimefunItemId> id = stack.slimefunId();
            if (id.isEmpty() || !CHAIN.containsKey(id.get())) {
                continue;
            }
            SlimefunItemId outputId = CHAIN.get(id.get());
            if (MenuProcessing.insertOutput(blockMenu, LogicalItemStack.ofSlimefun(outputId, 1)) != 0) {
                return false;
            }
            if (stack.count() <= 1) {
                blockMenu.clear(slot);
            } else {
                blockMenu.set(slot, stack.withCount(stack.count() - 1));
            }
            lastOutput = outputId;
            return true;
        }
        return false;
    }
}
