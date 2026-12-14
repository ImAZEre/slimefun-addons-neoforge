package io.github.imazere.dynatech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Material hive: 64-stack key duplicates with bee-accelerated cycles. */
public final class MaterialHiveLogic implements TickingMachine {
    private static final int BASE_TICKS = 1800;
    private static final int BEE_SECONDS = 12;
    private static final int ROBOTIC_SECONDS = 20;
    private static final int ADVANCED_SECONDS = 40;

    private final EnergyNode energy;
    private final long energyPerTick;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int cycles;
    private int crafts;
    private SlimefunItemId lastKey;

    public MaterialHiveLogic(
            EnergyNode energy, long energyPerTick, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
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

    public Optional<SlimefunItemId> lastKey() {
        return Optional.ofNullable(lastKey);
    }

    @Override
    public int tick() {
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        BlockMenu blockMenu = live.get();
        Optional<LogicalItemStack> key = keyStack(blockMenu);
        if (key.isEmpty() || key.get().count() < 64) {
            progress = 0;
            return 0;
        }
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        progress++;
        int needed = Math.max(40, BASE_TICKS - beeReduction(blockMenu));
        if (progress < needed) {
            return 1;
        }
        progress = 0;
        cycles++;
        LogicalItemStack template = key.get();
        SlimefunItemId id = template.slimefunId().orElse(null);
        if (id == null) {
            return 1;
        }
        if (MenuProcessing.insertOutput(blockMenu, LogicalItemStack.ofSlimefun(id, 1)) == 0) {
            crafts++;
            lastKey = id;
        }
        return 1;
    }

    private static Optional<LogicalItemStack> keyStack(BlockMenu menu) {
        for (int slot = 0; slot < menu.size(); slot++) {
            MenuSlotRole role = menu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = menu.get(slot);
            if (!stack.isEmpty() && stack.slimefunId().isPresent()) {
                return Optional.of(stack);
            }
        }
        return Optional.empty();
    }

    private static int beeReduction(BlockMenu menu) {
        int seconds = 0;
        for (int slot = 0; slot < menu.size(); slot++) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.isEmpty()) {
                continue;
            }
            Optional<SlimefunItemId> id = stack.slimefunId();
            if (id.isEmpty()) {
                continue;
            }
            if (Materials.BEE.equals(id.get())) {
                seconds += BEE_SECONDS * stack.count();
            } else if (Materials.ROBOTIC_BEE.equals(id.get())) {
                seconds += ROBOTIC_SECONDS * stack.count();
            } else if (Materials.ADVANCED_ROBOTIC_BEE.equals(id.get())) {
                seconds += ADVANCED_SECONDS * stack.count();
            }
        }
        return seconds;
    }
}