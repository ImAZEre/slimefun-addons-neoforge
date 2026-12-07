package io.github.imazere.betternucleargenerator.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Upstream Super Freezer: water / ice / heated coolant → reactor coolant cells at 50 J when charged.
 *
 * <p>Capacity 300 J (upstream {@code getCapacity()}). Requires {@code getCharge() >= 50} before any
 * conversion; heated-coolant path matches upstream (no charge remove after convert).
 */
public final class SuperFreezerLogic implements TickingMachine {
    public static final long ENERGY_PER_CONVERT = 50L;
    public static final long CAPACITY = 300L;

    public static final SlimefunItemId COOLANT_CELL =
            SlimefunItemId.parse("slimefun:reactor_collant_cell");

    private final String name;
    private final EnergyNode energy;
    private final Supplier<Optional<BlockMenu>> menu;
    private int conversions;
    private int ticks;

    public SuperFreezerLogic(String name, EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public String name() {
        return name;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int conversions() {
        return conversions;
    }

    public int ticks() {
        return ticks;
    }

    @Override
    public int tick() {
        ticks++;
        if (energy.stored() < ENERGY_PER_CONVERT) {
            return 0;
        }
        Optional<BlockMenu> open = menu.get();
        if (open.isEmpty()) {
            return 0;
        }
        BlockMenu blockMenu = open.get();
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            if (!blockMenu.preset().slot(slot).orElseThrow().allowsInsert()) {
                continue;
            }
            LogicalItemStack stack = blockMenu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (tryConvert(blockMenu, slot, stack)) {
                return 1;
            }
        }
        return 0;
    }

    private boolean tryConvert(BlockMenu menu, int slot, LogicalItemStack stack) {
        if (stack.slimefunId().filter(UpstreamReactor.HEATED_COOLANT::equals).isPresent()) {
            if (menu.pushOutput(LogicalItemStack.ofSlimefun(COOLANT_CELL, 1)) == 0) {
                consumeOne(menu, slot, stack);
                conversions++;
                return true;
            }
            return false;
        }
        Optional<String> vanilla = stack.vanillaItemId();
        if (vanilla.isEmpty()) {
            return false;
        }
        String id = vanilla.get();
        if ("minecraft:water_bucket".equals(id)) {
            // Upstream: bucket → outputs[0], coolant → outputs[1], then consume + removeCharge.
            if (menu.pushOutput(LogicalItemStack.ofVanilla("minecraft:bucket", 1)) != 0) {
                return false;
            }
            if (menu.pushOutput(LogicalItemStack.ofSlimefun(COOLANT_CELL, 1)) != 0) {
                // Roll back bucket if coolant did not fit (approximate upstream consume of bucket push).
                menu.extract(LogicalItemStack.ofVanilla("minecraft:bucket", 1), 1);
                return false;
            }
            consumeOne(menu, slot, stack);
            energy.extract(ENERGY_PER_CONVERT);
            conversions++;
            return true;
        }
        if ("minecraft:ice".equals(id)
                || "minecraft:packed_ice".equals(id)
                || "minecraft:blue_ice".equals(id)) {
            if (menu.pushOutput(LogicalItemStack.ofSlimefun(COOLANT_CELL, 1)) == 0) {
                consumeOne(menu, slot, stack);
                energy.extract(ENERGY_PER_CONVERT);
                conversions++;
                return true;
            }
        }
        return false;
    }

    private static void consumeOne(BlockMenu menu, int slot, LogicalItemStack stack) {
        int left = stack.count() - 1;
        menu.set(slot, left <= 0 ? LogicalItemStack.EMPTY : stack.withCount(left));
    }
}
