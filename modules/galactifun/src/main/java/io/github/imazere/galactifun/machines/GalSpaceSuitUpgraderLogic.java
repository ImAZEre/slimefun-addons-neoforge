package io.github.imazere.galactifun.machines;

import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.galactifun.GalactifunRuntime;
import io.github.imazere.galactifun.atmosphere.GalSuitUpgradePersist;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.registry.GalModDataComponents;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.inventory.MenuSlotSpec;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.bridge.inventory.LogicalItemStackBridge;

/** Applies heat/cold/radiation upgrades to any space-suit piece (upstream SpaceSuitUpgrader). */
public final class GalSpaceSuitUpgraderLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 200L;
    public static final long CAPACITY = 400L;
    public static final int TICKS_PER_UPGRADE = 5;
    public static final int ENERGY_INTERVAL = 10;

    private final EnergyNode energy;
    private final Supplier<Optional<BlockMenu>> menu;
    private final MachineLocation location;
    private final int energyInterval;
    private int cadence;
    private int progress;
    private int upgrades;

    public GalSpaceSuitUpgraderLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        this(energy, menu, null, 1);
    }

    public GalSpaceSuitUpgraderLogic(
            EnergyNode energy,
            Supplier<Optional<BlockMenu>> menu,
            MachineLocation location,
            int energyInterval) {
        this.energy = energy;
        this.menu = menu;
        this.location = location;
        this.energyInterval = Math.max(1, energyInterval);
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
        cadence++;
        if (cadence < energyInterval) {
            return 1;
        }
        cadence = 0;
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
        Optional<SuitSlot> suit = findSuit(menu);
        Optional<Upgrade> upgrade = findUpgrade(menu);
        if (suit.isEmpty() || upgrade.isEmpty()) {
            return false;
        }
        var stack = LogicalItemStackBridge.toItemStack(suit.get().stack());
        int heat = readUpgrade(stack, UpgradeType.HEAT);
        int cold = readUpgrade(stack, UpgradeType.COLD);
        int rad = readUpgrade(stack, UpgradeType.RADIATION);
        int total = heat + cold + rad;
        if (total >= maxUpgrades(suit.get().id())) {
            return false;
        }
        if (!takeOne(menu, upgrade.get().id())) {
            return false;
        }
        int next = readUpgrade(stack, upgrade.get().type()) + 1;
        writeUpgrade(stack, upgrade.get().type(), next);
        GalSuitUpgradePersist.Stats stats =
                new GalSuitUpgradePersist.Stats(
                        readUpgrade(stack, UpgradeType.HEAT),
                        readUpgrade(stack, UpgradeType.COLD),
                        readUpgrade(stack, UpgradeType.RADIATION));
        menu.set(suit.get().slot(), LogicalItemStackBridge.fromItemStack(stack));
        GalactifunRuntime runtime = GalactifunRuntime.getOrNull();
        if (runtime != null && location != null) {
            runtime.suitUpgrades().remember(location, suit.get().slot(), stats);
        }
        return true;
    }

    private static int maxUpgrades(SlimefunItemId id) {
        if (id.equals(RocketsAndSuits.SPACE_SUIT_PANTS) || id.equals(RocketsAndSuits.SPACE_SUIT_BOOTS)) {
            return 2;
        }
        return 3;
    }

    private static Optional<SuitSlot> findSuit(BlockMenu menu) {
        for (int slot : new int[] {10, 11}) {
            LogicalItemStack stack = menu.get(slot);
            Optional<SlimefunItemId> id = stack.slimefunId();
            if (id.isEmpty()) {
                continue;
            }
            if (isSuit(id.get())) {
                return Optional.of(new SuitSlot(slot, id.get(), stack));
            }
        }
        return Optional.empty();
    }

    private static boolean isSuit(SlimefunItemId id) {
        return id.equals(RocketsAndSuits.SPACE_SUIT_HELMET)
                || id.equals(RocketsAndSuits.SPACE_SUIT_CHEST)
                || id.equals(RocketsAndSuits.SPACE_SUIT_PANTS)
                || id.equals(RocketsAndSuits.SPACE_SUIT_BOOTS);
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

    private record SuitSlot(int slot, SlimefunItemId id, LogicalItemStack stack) {}
}
