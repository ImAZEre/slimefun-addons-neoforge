package io.github.imazere.mechanization.machines;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.mechanization.gadgets.MechDrillLogic;
import io.github.imazere.mechanization.gadgets.MechEpacLogic;
import io.github.imazere.mechanization.gadgets.MechJetpackLogic;
import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.slimefun.api.catalog.gameplay.MenuProcessing;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.inventory.MenuSlotRole;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Charges Mechanization modular gadgets in INPUT slots (jetpack / drill / EPAC).
 *
 * <p>Mirrors core {@code ChargingBenchLogic} without requiring a public
 * {@code RechargeableItems.register} API — capacities live in the Mech gadget logics.
 */
public final class MechChargingStationLogic implements TickingMachine {
    private static final Map<SlimefunItemId, Float> CAPACITIES = new LinkedHashMap<>();

    static {
        CAPACITIES.put(Gadgets.JETPACK, MechJetpackLogic.CAPACITY);
        CAPACITIES.put(Gadgets.DRILL, MechDrillLogic.CAPACITY);
        CAPACITIES.put(Gadgets.EPAC, MechEpacLogic.CAPACITY);
    }

    private final String name;
    private final EnergyNode energy;
    private final long energyPerTick;
    private final Supplier<Optional<BlockMenu>> menu;
    private int chargedTicks;
    private int ejected;

    public MechChargingStationLogic(
            String name, EnergyNode energy, long energyPerTick, Supplier<Optional<BlockMenu>> menu) {
        this.name = Objects.requireNonNull(name, "name");
        this.energy = Objects.requireNonNull(energy, "energy");
        this.energyPerTick = energyPerTick;
        this.menu = Objects.requireNonNull(menu, "menu");
    }

    public static boolean isChargeable(SlimefunItemId id) {
        return CAPACITIES.containsKey(Objects.requireNonNull(id, "id"));
    }

    public static Optional<Float> capacity(SlimefunItemId id) {
        Float value = CAPACITIES.get(Objects.requireNonNull(id, "id"));
        return value == null ? Optional.empty() : Optional.of(value);
    }

    public String name() {
        return name;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int chargedTicks() {
        return chargedTicks;
    }

    public int ejected() {
        return ejected;
    }

    @Override
    public int tick() {
        if (energy.extract(energyPerTick) < energyPerTick) {
            return 0;
        }
        Optional<BlockMenu> live = menu.get();
        if (live.isEmpty()) {
            return 0;
        }
        BlockMenu blockMenu = live.get();
        float chargePerTick = energyPerTick / 2f;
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
            if (id.isEmpty() || !isChargeable(id.get())) {
                if (ejectToOutput(blockMenu, slot, stack)) {
                    ejected++;
                    return 1;
                }
                continue;
            }
            float capacity = capacity(id.get()).orElseThrow();
            float stored = stack.itemCharge().isPresent()
                    ? (float) stack.itemCharge().getAsDouble()
                    : 0f;
            ItemCharge charge = new ItemCharge(capacity, Math.min(capacity, Math.max(0f, stored)));
            float inserted = charge.insert(chargePerTick);
            if (inserted > 0f) {
                blockMenu.set(slot, stack.withCharge(charge.stored()));
                chargedTicks++;
                return 1;
            }
            if (ejectToOutput(blockMenu, slot, stack.withCharge(charge.stored()))) {
                ejected++;
            }
            return 1;
        }
        return 0;
    }

    private static boolean ejectToOutput(BlockMenu menu, int slot, LogicalItemStack stack) {
        if (MenuProcessing.insertOutput(menu, stack) != 0) {
            return false;
        }
        menu.clear(slot);
        return true;
    }
}
