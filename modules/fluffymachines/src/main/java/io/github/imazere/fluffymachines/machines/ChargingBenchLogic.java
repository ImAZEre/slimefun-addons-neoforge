package io.github.imazere.fluffymachines.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.item.RechargeableItems;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Charging Bench: drains SF energy each tick and charges {@link RechargeableItems} in the
 * machine menu (core charging-bench parity). Without a live menu it still counts charge cycles so
 * pack smoke tests can exercise the energy path.
 */
public final class ChargingBenchLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 80L;
    public static final int TICKS_PER_CHARGE = 5;

    private final EnergyNode energy;
    private final Supplier<Optional<BlockMenu>> menu;
    private int progress;
    private int chargeCycles;
    private int chargedTicks;
    private int ejected;

    public ChargingBenchLogic(EnergyNode energy) {
        this(energy, Optional::empty);
    }

    public ChargingBenchLogic(EnergyNode energy, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public EnergyNode energy() {
        return energy;
    }

    public int chargeCycles() {
        return chargeCycles;
    }

    public int chargedTicks() {
        return chargedTicks;
    }

    public int ejected() {
        return ejected;
    }

    public int progress() {
        return progress;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        Optional<BlockMenu> live = menu.get();
        if (live.isPresent() && chargeMenu(live.get())) {
            return 1;
        }
        progress++;
        if (progress >= TICKS_PER_CHARGE) {
            progress = 0;
            chargeCycles++;
        }
        return 1;
    }

    private boolean chargeMenu(BlockMenu blockMenu) {
        float chargePerTick = ENERGY_PER_TICK / 2f;
        for (int slot = 0; slot < blockMenu.size(); slot++) {
            MenuSlotRole role = blockMenu.preset().slot(slot).orElseThrow().role();
            if (role != MenuSlotRole.INPUT && role != MenuSlotRole.BOTH) {
                continue;
            }
            LogicalItemStack stack = blockMenu.get(slot);
            if (stack.isEmpty() || stack.count() != 1) {
                continue;
            }
            Optional<SlimefunItemId> id = stack.slimefunId();
            if (id.isEmpty() || !RechargeableItems.isRechargeable(id.get())) {
                if (ejectToOutput(blockMenu, slot, stack)) {
                    ejected++;
                    return true;
                }
                continue;
            }
            float capacity = (float) RechargeableItems.capacity(id.get()).orElseThrow();
            float stored = stack.itemCharge().isPresent()
                    ? (float) stack.itemCharge().getAsDouble()
                    : 0f;
            ItemCharge charge = new ItemCharge(capacity, Math.min(capacity, Math.max(0f, stored)));
            float inserted = charge.insert(chargePerTick);
            if (inserted > 0f) {
                blockMenu.set(slot, stack.withCharge(charge.stored()));
                chargedTicks++;
                chargeCycles++;
                return true;
            }
            if (ejectToOutput(blockMenu, slot, stack.withCharge(charge.stored()))) {
                ejected++;
            }
            return true;
        }
        return false;
    }

    private static boolean ejectToOutput(BlockMenu menu, int slot, LogicalItemStack stack) {
        if (MenuProcessing.insertOutput(menu, stack) != 0) {
            return false;
        }
        menu.clear(slot);
        return true;
    }
}
