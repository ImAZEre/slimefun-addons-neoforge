package io.github.imazere.infinityexpansion.machines;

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

/** Charges {@link RechargeableItems} in a machine menu (advanced / infinity charger). */
public final class IeChargerLogic implements TickingMachine {
    private final long energyPerTick;
    private final float chargePerTick;
    private final EnergyNode energy;
    private final Supplier<Optional<BlockMenu>> menu;
    private int chargeCycles;

    public IeChargerLogic(
            EnergyNode energy, long energyPerTick, float chargePerTick, Supplier<Optional<BlockMenu>> menu) {
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.chargePerTick = chargePerTick;
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public int chargeCycles() {
        return chargeCycles;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 1;
        }
        return chargeMenu(live.get()) ? 1 : 1;
    }

    private boolean chargeMenu(BlockMenu blockMenu) {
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
                continue;
            }
            float capacity = (float) RechargeableItems.capacity(id.get()).orElseThrow();
            float stored =
                    stack.itemCharge().isPresent() ? (float) stack.itemCharge().getAsDouble() : 0f;
            ItemCharge charge = new ItemCharge(capacity, Math.min(capacity, Math.max(0f, stored)));
            float inserted = charge.insert(chargePerTick);
            if (inserted > 0f) {
                blockMenu.set(slot, stack.withCharge(charge.stored()));
                chargeCycles++;
                return true;
            }
            if (MenuProcessing.insertOutput(blockMenu, stack.withCharge(charge.stored())) == 0) {
                blockMenu.clear(slot);
                chargeCycles++;
                return true;
            }
        }
        return false;
    }
}