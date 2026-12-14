package io.github.imazere.galactifun.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.galactifun.atmosphere.GalSuitOxygen;
import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.registry.GalModDataComponents;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.inventory.MenuSlotSpec;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Fills space suit chestplates from oxygen gas canisters (upstream Oxygen Filler). */
public final class GalOxygenFillerLogic implements TickingMachine {
    private static final long ENERGY_PER_TICK = 48L;
    private static final int TICKS_PER_FILL = 20;
    private static final int OXYGEN_PER_FILL = 200;

    private final EnergyNode energy;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int fills;

    public GalOxygenFillerLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        this.energy = energy;
        this.menu = menu;
    }

    public int fills() {
        return fills;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> blockMenu = menu.get();
        if (blockMenu.isEmpty()) {
            return 0;
        }
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress < TICKS_PER_FILL) {
            return 1;
        }
        progress = 0;
        if (!tryFill(blockMenu.get())) {
            return 1;
        }
        fills++;
        return 1;
    }

    private boolean tryFill(BlockMenu menu) {
        Optional<LogicalItemStack> chest = find(menu, RocketsAndSuits.SPACE_SUIT_CHEST);
        Optional<LogicalItemStack> oxygen = find(menu, Gases.OXYGEN);
        if (chest.isEmpty() || oxygen.isEmpty()) {
            return false;
        }
        var stack = LogicalItemStackBridge.toItemStack(chest.get());
        GalSuitOxygen.ensureComponents(stack);
        int current = stack.getOrDefault(GalModDataComponents.SUIT_OXYGEN.get(), 0);
        if (current >= GalModDataComponents.SUIT_OXYGEN_MAX) {
            return false;
        }
        if (!takeOne(menu, Gases.OXYGEN)) {
            return false;
        }
        stack.set(
                GalModDataComponents.SUIT_OXYGEN.get(),
                Math.min(GalModDataComponents.SUIT_OXYGEN_MAX, current + OXYGEN_PER_FILL));
        placeChest(menu, LogicalItemStackBridge.fromItemStack(stack));
        return true;
    }

    private static Optional<LogicalItemStack> find(BlockMenu menu, io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        for (int i = 0; i < menu.size(); i++) {
            MenuSlotSpec spec = menu.preset().slot(i).orElseThrow();
            if (spec.role() == MenuSlotRole.OUTPUT || spec.role() == MenuSlotRole.DECORATION) {
                continue;
            }
            LogicalItemStack stack = menu.get(i);
            if (stack.slimefunId().map(sid -> sid.equals(id)).orElse(false)) {
                return Optional.of(stack);
            }
        }
        return Optional.empty();
    }

    private static boolean takeOne(BlockMenu menu, io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        for (int i = 0; i < menu.size(); i++) {
            LogicalItemStack stack = menu.get(i);
            if (!stack.slimefunId().map(sid -> sid.equals(id)).orElse(false)) {
                continue;
            }
            int left = stack.count() - 1;
            menu.set(i, left <= 0 ? LogicalItemStack.EMPTY : stack.withCount(left));
            return true;
        }
        return false;
    }

    private static void placeChest(BlockMenu menu, LogicalItemStack filled) {
        for (int i = 0; i < menu.size(); i++) {
            LogicalItemStack stack = menu.get(i);
            if (stack.slimefunId()
                    .map(id -> id.equals(RocketsAndSuits.SPACE_SUIT_CHEST))
                    .orElse(false)) {
                menu.set(i, filled);
                return;
            }
        }
    }
}