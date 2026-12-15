package io.github.imazere.supreme.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Tech robotic / mutation — consumes a mobtech tier and grants the next tier in the same family. */
public final class SupremeMobTechMachineLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final Supplier<Optional<BlockMenu>> menu;
    private final Function<SlimefunItemId, Optional<SlimefunItemId>> upgrade;
    private int produced;

    public SupremeMobTechMachineLogic(
            EnergyNode energy,
            long energyPerTick,
            Supplier<Optional<BlockMenu>> menu,
            Function<SlimefunItemId, Optional<SlimefunItemId>> upgrade) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.menu = Objects.requireNonNull(menu, "menu");
        this.upgrade = Objects.requireNonNull(upgrade, "upgrade");
    }

    public int produced() {
        return produced;
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        BlockMenu blockMenu = live.get();
        Optional<SlimefunItemId> input = findMobTechInput(blockMenu);
        if (input.isEmpty()) {
            return 0;
        }
        Optional<SlimefunItemId> output = upgrade.apply(input.get());
        if (output.isEmpty()) {
            return 0;
        }
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        if (!consumeOne(blockMenu, input.get())) {
            return 0;
        }
        if (MenuProcessing.insertOutput(blockMenu, LogicalItemStack.ofSlimefun(output.get(), 1)) == 0) {
            produced++;
            return 1;
        }
        return 0;
    }

    private static Optional<SlimefunItemId> findMobTechInput(BlockMenu menu) {
        for (int slot = 0; slot < menu.size(); slot++) {
            Optional<SlimefunItemId> id = menu.get(slot).slimefunId();
            if (id.isPresent()) {
                return id;
            }
        }
        return Optional.empty();
    }

    private static boolean consumeOne(BlockMenu menu, SlimefunItemId id) {
        for (int slot = 0; slot < menu.size(); slot++) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.slimefunId().filter(id::equals).isEmpty()) {
                continue;
            }
            if (stack.count() <= 1) {
                menu.set(slot, LogicalItemStack.EMPTY);
            } else {
                menu.set(slot, stack.withCount(stack.count() - 1));
            }
            return true;
        }
        return false;
    }
}