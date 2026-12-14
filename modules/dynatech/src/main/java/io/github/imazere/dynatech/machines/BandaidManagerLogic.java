package io.github.imazere.dynatech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Applies haste / health bands onto target items from menu inputs. */
public final class BandaidManagerLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final int ticksPerCycle;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int cycles;
    private int crafts;

    public BandaidManagerLogic(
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
        if (live.isPresent() && tryCraft(live.get())) {
            crafts++;
        }
        return 1;
    }

    private boolean tryCraft(BlockMenu blockMenu) {
        LogicalItemStack target = firstInput(blockMenu, 0);
        LogicalItemStack band = firstInput(blockMenu, 1);
        if (target.isEmpty() || band.isEmpty()) {
            return false;
        }
        Optional<SlimefunItemId> bandId = band.slimefunId();
        if (bandId.isEmpty()) {
            return false;
        }
        if (!Tools.ITEM_BAND_HASTE.equals(bandId.get())
                && !Tools.ITEM_BAND_HEALTH.equals(bandId.get())) {
            return false;
        }
        LogicalItemStack output = target.withCount(1).withCharge(1.0f);
        if (MenuProcessing.insertOutput(blockMenu, output) != 0) {
            return false;
        }
        consumeOne(blockMenu, target);
        consumeOne(blockMenu, band);
        return true;
    }

    private static LogicalItemStack firstInput(BlockMenu menu, int index) {
        int seen = 0;
        for (int slot = 0; slot < menu.size(); slot++) {
            MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            if (seen == index) {
                return menu.get(slot);
            }
            seen++;
        }
        return LogicalItemStack.EMPTY;
    }

    private static void consumeOne(BlockMenu menu, LogicalItemStack template) {
        for (int slot = 0; slot < menu.size(); slot++) {
            MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty() || !stack.sameItem(template)) {
                continue;
            }
            if (stack.count() <= 1) {
                menu.clear(slot);
            } else {
                menu.set(slot, stack.withCount(stack.count() - 1));
            }
            return;
        }
    }
}