package io.github.imazere.slimefunwarfare.machines;

import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Elemental reactor: consumes {@link PowerSuits#UNPATENTABLIUM} + {@link Components#SEGGANESSON},
 * stores energy on the machine node (upstream process loop).
 */
public final class ElementalReactorLogic implements TickingMachine {
    public static final long ENERGY_PER_CYCLE = 8_192L;

    private final EnergyNode energy;
    private int cycles;
    private volatile boolean menuHookRegistered;
    private volatile boolean processTickerRegistered;

    public ElementalReactorLogic(EnergyNode energy) {
        this.energy = energy;
        processTickerRegistered = true;
    }

    public EnergyNode energy() {
        return energy;
    }

    public void markMenuHook() {
        menuHookRegistered = true;
    }

    public boolean menuHookRegistered() {
        return menuHookRegistered;
    }

    public int cycles() {
        return cycles;
    }

    public boolean tryProcessMenu(BlockMenu menu) {
        if (menu == null) {
            return false;
        }
        if (!consumeOne(menu, PowerSuits.UNPATENTABLIUM) || !consumeOne(menu, Components.SEGGANESSON)) {
            return false;
        }
        energy.insert(ENERGY_PER_CYCLE);
        cycles++;
        return true;
    }

    @Override
    public int tick() {
        return 0;
    }

    public boolean productionWiredInstance() {
        return menuHookRegistered && processTickerRegistered;
    }

    private static boolean consumeOne(BlockMenu menu, SlimefunItemId id) {
        for (int slot : WarfareMachineCraftLogic.INPUT_SLOTS) {
            LogicalItemStack stack = menu.get(slot);
            if (stack != null && !stack.isEmpty() && id.equals(stack.slimefunId().orElse(null))) {
                int amount = stack.count();
                if (amount <= 1) {
                    menu.set(slot, LogicalItemStack.EMPTY);
                } else {
                    menu.set(slot, LogicalItemStack.ofSlimefun(id, amount - 1));
                }
                return true;
            }
        }
        return false;
    }
}