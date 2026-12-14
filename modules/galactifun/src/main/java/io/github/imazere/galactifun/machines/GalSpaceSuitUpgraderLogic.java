package io.github.imazere.galactifun.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.registry.GalModDataComponents;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.inventory.MenuSlotSpec;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Applies heat/cold/radiation upgrades to space suit chestplates (upstream SpaceSuitUpgrader). */
public final class GalSpaceSuitUpgraderLogic implements TickingMachine {
    private static final long ENERGY_PER_TICK = 128L;
    private static final int TICKS_PER_UPGRADE = 5;

    private final EnergyNode energy;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int upgrades;

    public GalSpaceSuitUpgraderLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        this.energy = energy;
        this.menu = menu;
    }

    public int upgrades() {
        return upgrades;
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
        if (progress < TICKS_PER_UPGRADE) {
            return 1;
        }
        progress = 0;
        if (!tryUpgrade(blockMenu.get())) {
            return 1;
        }
        upgrades++;
        return 1;
    }

    private boolean tryUpgrade(BlockMenu menu) {
        Optional<LogicalItemStack> chest = input(menu, RocketsAndSuits.SPACE_SUIT_CHEST);
        Optional<Upgrade> upgrade = findUpgrade(menu);
        if (chest.isEmpty() || upgrade.isEmpty()) {
            return false;
        }
        var stack = LogicalItemStackBridge.toItemStack(chest.get());
        int current = readUpgrade(stack, upgrade.get().type());
        int max = maxFor(upgrade.get().type());
        if (current >= max) {
            return false;
        }
        if (!takeOne(menu, upgrade.get().id())) {
            return false;
        }
        writeUpgrade(stack, upgrade.get().type(), current + 1);
        writeInput(menu, RocketsAndSuits.SPACE_SUIT_CHEST, LogicalItemStackBridge.fromItemStack(stack));
        return true;
    }

    private static int maxFor(UpgradeType type) {
        return switch (type) {
            case HEAT -> 3;
            case COLD -> 3;
            case RADIATION -> 2;
        };
    }

    private static Optional<LogicalItemStack> input(BlockMenu menu, SlimefunItemId id) {
        for (int slot : new int[] {10, 11}) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.slimefunId().map(sid -> sid.equals(id)).orElse(false)) {
                return Optional.of(stack);
            }
        }
        return Optional.empty();
    }

    private static Optional<Upgrade> findUpgrade(BlockMenu menu) {
        for (int slot : new int[] {10, 11}) {
            LogicalItemStack stack = menu.get(slot);
            Optional<SlimefunItemId> id = stack.slimefunId();
            if (id.isEmpty()) {
                continue;
            }
            if (id.get().equals(RocketsAndSuits.HEAT_RESISTANCE_UPGRADE)) {
                return Optional.of(new Upgrade(id.get(), UpgradeType.HEAT));
            }
            if (id.get().equals(RocketsAndSuits.COLD_RESISTANCE_UPGRADE)) {
                return Optional.of(new Upgrade(id.get(), UpgradeType.COLD));
            }
            if (id.get().equals(RocketsAndSuits.RADIATION_RESISTANCE_UPGRADE)) {
                return Optional.of(new Upgrade(id.get(), UpgradeType.RADIATION));
            }
        }
        return Optional.empty();
    }

    private static boolean takeOne(BlockMenu menu, SlimefunItemId id) {
        for (int i = 0; i < menu.size(); i++) {
            MenuSlotSpec spec = menu.preset().slot(i).orElseThrow();
            if (spec.role() == MenuSlotRole.OUTPUT || spec.role() == MenuSlotRole.DECORATION) {
                continue;
            }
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

    private static void writeInput(BlockMenu menu, SlimefunItemId id, LogicalItemStack value) {
        for (int slot : new int[] {10, 11}) {
            LogicalItemStack stack = menu.get(slot);
            if (stack.slimefunId().map(sid -> sid.equals(id)).orElse(false)) {
                menu.set(slot, value);
                return;
            }
        }
    }

    private static int readUpgrade(net.minecraft.world.item.ItemStack stack, UpgradeType type) {
        return switch (type) {
            case HEAT -> stack.getOrDefault(GalModDataComponents.HEAT_UPGRADES.get(), 0);
            case COLD -> stack.getOrDefault(GalModDataComponents.COLD_UPGRADES.get(), 0);
            case RADIATION -> stack.getOrDefault(GalModDataComponents.RADIATION_UPGRADES.get(), 0);
        };
    }

    private static void writeUpgrade(net.minecraft.world.item.ItemStack stack, UpgradeType type, int value) {
        switch (type) {
            case HEAT -> stack.set(GalModDataComponents.HEAT_UPGRADES.get(), value);
            case COLD -> stack.set(GalModDataComponents.COLD_UPGRADES.get(), value);
            case RADIATION -> stack.set(GalModDataComponents.RADIATION_UPGRADES.get(), value);
        }
    }

    private enum UpgradeType {
        HEAT,
        COLD,
        RADIATION
    }

    private record Upgrade(SlimefunItemId id, UpgradeType type) {}
}