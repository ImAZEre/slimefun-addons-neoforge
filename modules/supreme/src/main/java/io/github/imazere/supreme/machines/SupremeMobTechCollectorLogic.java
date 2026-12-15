package io.github.imazere.supreme.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.supreme.gameplay.SupremeMobCollectionRuntime;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Mob tech collector machine — drains pending mob samples into mobtech stacks. */
public final class SupremeMobTechCollectorLogic implements TickingMachine {
    private final EnergyNode energy;
    private final long energyPerTick;
    private final Supplier<Optional<BlockMenu>> menu;
    private final boolean clearPendingOnGrant;
    private int produced;

    public SupremeMobTechCollectorLogic(
            EnergyNode energy,
            long energyPerTick,
            Supplier<Optional<BlockMenu>> menu) {
        this(energy, energyPerTick, menu, true);
    }

    SupremeMobTechCollectorLogic(
            EnergyNode energy,
            long energyPerTick,
            Supplier<Optional<BlockMenu>> menu,
            boolean clearPendingOnGrant) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.menu = Objects.requireNonNull(menu, "menu");
        this.clearPendingOnGrant = clearPendingOnGrant;
    }

    public int produced() {
        return produced;
    }

    @Override
    public int tick() {
        Optional<SlimefunItemId> next = SupremeMobCollectionRuntime.peekPendingMobTech();
        Optional<BlockMenu> live = menu.get();
        if (next.isEmpty() || live.isEmpty()) {
            return 0;
        }
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        LogicalItemStack stack = LogicalItemStack.ofSlimefun(next.get(), 1);
        if (MenuProcessing.insertOutput(live.get(), stack) == 0) {
            if (clearPendingOnGrant) {
                SupremeMobCollectionRuntime.clearPendingMobTech();
            }
            produced++;
            return 1;
        }
        return 0;
    }
}